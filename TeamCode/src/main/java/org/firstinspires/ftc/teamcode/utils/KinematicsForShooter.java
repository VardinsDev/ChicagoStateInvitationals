package org.firstinspires.ftc.teamcode.utils;

public class KinematicsForShooter {
    double calculateTargetVelocity(double horizontalDistance, double launchAngle, double verticalOffset) {
        double numerator = horizontalDistance * 3.1315;
        double denominator = Math.sqrt(2*(Math.cos(launchAngle)*Math.cos(launchAngle))*(horizontalDistance*Math.tan(launchAngle)) + verticalOffset);
        double velocity = numerator / denominator;
        return velocity;
    }
    double calculateBallRPM(double targetVelocity) {
        double numerator = targetVelocity * 60;
        double denominator = 2 * 3.14159265358 * 0.0635;
        double ballRPM = numerator / denominator;
        return ballRPM;
    }
    double calculateTargetRPM(double ballRPM, double radius) {
        double numerator = ballRPM * 60;
        double denominator = 2 * 3.14159265358 * radius;
        double targetRPM = numerator / denominator;
        return targetRPM;
    }

    double calculateTargetRPM(double horizontalDistance, double launchAngle, double verticalOffset, double ballRadius) {
        double targetV = calculateTargetVelocity(horizontalDistance, launchAngle, verticalOffset);
         double ballRPM = calculateBallRPM(targetV);
         return calculateTargetRPM(ballRPM, ballRadius);
    }
}
