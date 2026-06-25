package org.firstinspires.ftc.teamcode.utils;

public class KinematicsForShooter {

    private static final double BALL_RADIUS_METERS = 0.0635;

    /**
     * values to be edited later, distance unit needs to confirmed on setup of husky lens with calibration.
     */
    private static final double[][] rpmLookupTable = {
            {0.5, 1200},
            {1.0, 1850},
            {1.5, 2400},
            {2.0, 2900},
            {2.5, 3350},
            {3.0, 3800}
    };

    public double lookupRPM(double distance) {
        // clamp low
        if (distance <= rpmLookupTable[0][0]) {
            return rpmLookupTable[0][1];
        }

        // clamp high
        if (distance >= rpmLookupTable[rpmLookupTable.length - 1][0]) {
            return rpmLookupTable[rpmLookupTable.length - 1][1];
        }

        //interpolation
        for (int i = 0; i < rpmLookupTable.length - 1; i++) {

            double d1 = rpmLookupTable[i][0];
            double d2 = rpmLookupTable[i + 1][0];

            if (distance >= d1 && distance <= d2) {

                double rpm1 = rpmLookupTable[i][1];
                double rpm2 = rpmLookupTable[i + 1][1];

                double t = (distance - d1) / (d2 - d1);

                return rpm1 + t * (rpm2 - rpm1);
            }
        }

        return rpmLookupTable[rpmLookupTable.length - 1][1];
    }


    /**
     * @param horizontalDistance - distance from the target
     * @param launchAngle - angle ball flys at RADIANS NOT DEGREES
     * @param verticalOffset - height off the ground that the goal is
     * @return RPM to set the shot wheel at
     *
     * @implNote Trig math should be treated as a fallback, use lookup table for better accuracy
     */

    public double calculateTargetVelocity(
            double horizontalDistance,
            double launchAngle,
            double verticalOffset) {

        double cos = Math.cos(launchAngle);
        double tan = Math.tan(launchAngle);

        double term =
                2 * Math.pow(cos, 2) *
                        (horizontalDistance * tan + verticalOffset);

        // safety check to avoid NaN
        if (term <= 0) {
            return -1;
        }

        return (horizontalDistance * 3.1315) / Math.sqrt(term);
    }

    public double calculateBallRPM(double targetVelocity) {
        return (targetVelocity * 60) /
                (2 * Math.PI * BALL_RADIUS_METERS);
    }

    public double calculateWheelRPMFromBall(
            double ballRPM,
            double wheelRadius) {

        return ballRPM * (BALL_RADIUS_METERS / wheelRadius);
    }

    public double calculateTargetRPM(
            double horizontalDistance,
            double launchAngle,
            double verticalOffset,
            double wheelRadius) {

        double targetV = calculateTargetVelocity(
                horizontalDistance,
                launchAngle,
                verticalOffset);

        if (targetV < 0) {
            return rpmLookupTable[0][1];
        }

        double ballRPM = calculateBallRPM(targetV);

        return calculateWheelRPMFromBall(
                ballRPM,
                wheelRadius);
    }

    public double getTargetRPM(
            double distance,
            double launchAngle,
            double verticalOffset,
            double wheelRadius) {

        // use lookup if in range
        if (distance >= rpmLookupTable[0][0]
                && distance <= rpmLookupTable[rpmLookupTable.length - 1][0]) {

            return lookupRPM(distance);
        }

        // fallback physics
        return calculateTargetRPM(
                distance,
                launchAngle,
                verticalOffset,
                wheelRadius);
    }
}
