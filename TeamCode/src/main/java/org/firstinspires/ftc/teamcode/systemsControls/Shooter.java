package org.firstinspires.ftc.teamcode.systemsControls;

import static org.firstinspires.ftc.teamcode.utils.RobotConstants.*;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.utils.KinematicsForShooter;

public class Shooter {

    public enum ShooterState {
        IDLE,
        SPINNING_UP,
        READY
    }

    private ShooterState state;

    private float currentTargetRPM;

    DcMotorEx rightShootDrive;
    DcMotorEx leftShootDrive;

    VoltageSensor voltSensor;
    public Shooter(DcMotorEx rightShootDrive, DcMotorEx leftShootDrive, VoltageSensor voltSensor) {
        this.rightShootDrive = rightShootDrive;
        this.leftShootDrive = leftShootDrive;
        this.voltSensor = voltSensor;
        this.currentTargetRPM = 0;
        this.state = ShooterState.IDLE;
    }

    public void update() {
        if (state == ShooterState.IDLE) {
            return;
        }

        double rawVelocityDPS = leftShootDrive.getVelocity(AngleUnit.DEGREES);
        double currentRealRPM = (rawVelocityDPS * 537.7) / 168.0; // Your inverse math!

        if (Math.abs(currentRealRPM - currentTargetRPM) < RPM_TOLERANCE) {
            state = ShooterState.READY;
        } else {
            state = ShooterState.SPINNING_UP;
        }
    }

    public ShooterState getState() {
        return state;
    }

   public void spinUp(int RPM) {
        setMotorSpeed(RPM);
       state = ShooterState.SPINNING_UP;
   }

   public void spinUp(float distance) {
       //TO-DO wait for LUT to be added and kinematics to be updated to add this
       throw new UnsupportedOperationException("not implemented yet");
   }
    public void spinDown() {
        setMotorSpeed(0);
        state = ShooterState.IDLE;
    }

   public void fire() {
        //TO-DO implement firing logic
       throw new UnsupportedOperationException("not implemented yet");
   }


    public void setMotorSpeed(float targetRPM) {
        if (targetRPM > MAX_MOTOR_RPM) {
            targetRPM = MAX_MOTOR_RPM;
        }

        currentTargetRPM = (float) targetRPM;
        double targetVelocityDPS = getBareMotorDPS(targetRPM);

        rightShootDrive.setVelocity(targetVelocityDPS, AngleUnit.DEGREES);
        leftShootDrive.setVelocity(targetVelocityDPS, AngleUnit.DEGREES);
    }


    public ShooterState getShooterState() {
        return state;
    }

    /**
     * Calculates the spoofed velocity in degrees per second required to spin the bare
     * motor at a true target RPM.
     * * Why
     * 1. Physical Reality: The gearbox was removed. The motor now has a base resolution
     * of 28 ticks per revolution (TPR) instead of the configured 537.7 TPR.
     * 2. Target Ticks/Sec: To hit the target RPM, the motor needs to pulse at:
     * (targetRPM * 28 ticks) / 60 seconds
     * 3. SDK Scaling: The FTC SDK thinks the motor still has its 19.2:1 gearbox, so it
     * calculates degrees/sec by multiplying the incoming ticks/sec by (360 / 537.7).
     * 4. Combination & Simplification:
     * Velocity = [(targetRPM * 28) / 60] * [360 / 537.7]
     * Velocity = (targetRPM * (28 * 360 / 60)) / 537.7
     * Velocity = (targetRPM * 168) / 537.7
     * * @param targetRPM The desired real-world RPM of the bare motor shaft.
     * @return The spoofed velocity in degrees per second to feed into setVelocity().
     */
   public static float getBareMotorDPS(float targetRpm) {
        return (float) ((targetRpm * 168) / 537.7);
   }

}
