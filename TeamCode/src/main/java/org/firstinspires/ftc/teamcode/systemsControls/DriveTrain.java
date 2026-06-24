package org.firstinspires.ftc.teamcode.systemsControls;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.utils.mathUtils;

import java.util.HashMap;
import java.util.Map;
import java.lang.Math;
public class DriveTrain {

    DcMotorEx FL;
    DcMotorEx BL;
    DcMotorEx FR;
    DcMotorEx BR;

    VoltageSensor voltSensor;
    float maxMotorPower;

    float[] intent = new float[3];
    public DriveTrain(String flName, String frName, String blName, String brName,  Map<String, DcMotorSimple.Direction> motorDirections, float maxMotorPower, HardwareMap hardwareMap) {

        this.FL = hardwareMap.get(DcMotorEx.class, flName);
        this.FR = hardwareMap.get(DcMotorEx.class, frName);
        this.BL = hardwareMap.get(DcMotorEx.class, blName);
        this.BR = hardwareMap.get(DcMotorEx.class, brName);

        Map<String, DcMotorEx> motorRegistry = new HashMap<>();
        motorRegistry.put(flName, this.FL);
        motorRegistry.put(frName, this.FR);
        motorRegistry.put(blName, this.BL);
        motorRegistry.put(brName, this.BR);


        if (motorDirections != null) {
            for (Map.Entry<String, DcMotorSimple.Direction> entry : motorDirections.entrySet()) {
                DcMotorEx motor = motorRegistry.get(entry.getKey());
                if (motor != null) {
                    motor.setDirection(entry.getValue());
                }
            }
        }

        this.maxMotorPower = maxMotorPower;

        this.voltSensor = hardwareMap.get(VoltageSensor.class, "Control Hub");
    }

    public void move(float x, float y, float rotation) {
        float currentVoltage = (float) voltSensor.getVoltage();
        if (currentVoltage < 6.0f) currentVoltage = 12.0f; // Protection if sensor glitches or just has a heart attack

        float voltageCompFactor = 12.0f / currentVoltage;

        float dynamicMaxPower = Math.min(maxMotorPower, maxMotorPower * voltageCompFactor);

        float flPower = y + x + rotation;
        float frPower = y - x - rotation;
        float blPower = y - x + rotation;
        float brPower = y + x - rotation;

        float maxRequested = Math.abs(flPower);
        maxRequested = Math.max(maxRequested, Math.abs(frPower));
        maxRequested = Math.max(maxRequested, Math.abs(blPower));
        maxRequested = Math.max(maxRequested, Math.abs(brPower));

        if (maxRequested > dynamicMaxPower) {
            flPower = (flPower / maxRequested) * dynamicMaxPower;
            frPower = (frPower / maxRequested) * dynamicMaxPower;
            blPower = (blPower / maxRequested) * dynamicMaxPower;
            brPower = (brPower / maxRequested) * dynamicMaxPower;
        }

        FL.setPower(flPower);
        FR.setPower(frPower);
        BL.setPower(blPower);
        BR.setPower(brPower);
    }


    public void setMotorPowerRaw(float fl, float fr, float bl, float br) {
        // Hard clip just in case, so the FTC SDK doesn't throw a runtime exception
        FR.setPower(mathUtils.clamp(-1, 1, fr));
        FL.setPower(mathUtils.clamp(-1, 1, fl));
        BL.setPower(mathUtils.clamp(-1, 1, bl));
        BR.setPower(mathUtils.clamp(-1, 1, br));
    }

    public void brake() {
        setMotorPowerRaw(0, 0, 0, 0);
    }

    public void resetEncoders() {
        // Create an array of your motors to loop through
        DcMotorEx[] motors = {FL, FR, BL, BR};

        for (DcMotorEx motor : motors) {
            DcMotor.RunMode mode = motor.getMode();
            motor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
            motor.setMode(mode);
        }
    }

    public static void resetSingleMotorEncoder(DcMotorEx motor) {
        if (motor == null) return;

        DcMotorEx.RunMode mode = motor.getMode();
        motor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        motor.setMode(mode);
    }

    public void devTelemetry(Telemetry tele, boolean verbose){
        // === MOTOR POWERS ===
        tele.addData("FL", FL.getPower());
        tele.addData("FR", FR.getPower());
        tele.addData("BL", BL.getPower());
        tele.addData("BR", BR.getPower());

        if (verbose) {
            float currentVoltage = (float) voltSensor.getVoltage();
            if (currentVoltage < 6.0f) currentVoltage = 12.0f; // Protection if sensor glitches or just has a heart attack

            float voltageCompFactor = 12.0f / currentVoltage;

            tele.addData("FL-Draw", FL.getCurrent(CurrentUnit.AMPS) + " Amps");
            tele.addData("FR-Draw", FR.getCurrent(CurrentUnit.AMPS) + "Amps");
            tele.addData("BL-Draw", BL.getCurrent(CurrentUnit.AMPS) + "Amps");
            tele.addData("BR-Draw", BR.getCurrent(CurrentUnit.AMPS) + "Amps");

            tele.addData("Voltage Comp Factor", voltageCompFactor);
        }
    }

    public void devTelemetry(Telemetry tele, boolean verbose, float X, float Y, float rotation) {
        devTelemetry(tele, verbose);

        tele.addData("X", X);
        tele.addData("Y", Y);
        tele.addData("Rotation", rotation);
    }

}
