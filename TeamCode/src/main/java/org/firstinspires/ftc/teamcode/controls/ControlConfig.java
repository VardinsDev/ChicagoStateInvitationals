package org.firstinspires.ftc.teamcode.controls;

public class ControlConfig {
    float deadzone; //joystick deadzone

    float speedMultiplier; // base speed multiplier
    float rotationMultiplier;

    float driveSlowModeMultiplier; // multiplier to use during slow mode
    float rotationSlowModeMultiplier;

    float driveResponseCurve; // how to scale during NLC Mode (Non Linear Control)
    float rotationResponseCurve;

    float accelerationLimit; // slewRate (for the nerds)
    float largeStep; // large step for intake and shooter adjustments. Ditto for small
    float smallStep;

    boolean useDevMode;
    public ControlConfig() {
        deadzone = 0.05f;

        speedMultiplier = 1;
        rotationMultiplier = 1;

        driveSlowModeMultiplier = 0.4f;
        rotationSlowModeMultiplier = 0.3f;

        driveResponseCurve = 1;
        rotationResponseCurve = 1;

        accelerationLimit = Float.POSITIVE_INFINITY;

        largeStep = 0.1f;
        smallStep = 0.01f;

        useDevMode = false;
    }
    public ControlConfig setDeadzone(float v) {
        deadzone = v;
        return this;
    }

    public ControlConfig setSpeedMultiplier(float v) {
        speedMultiplier = v;
        return this;
    }

    public ControlConfig setRotationMultiplier(float v) {
        rotationMultiplier = v;
        return this;
    }

    public ControlConfig setRotationSlowModeMultiplier(float v) {
        rotationSlowModeMultiplier = v;
        return  this;
    }

    public ControlConfig setDriveResponseCurve(float v) {
        driveResponseCurve = v;
        return  this;
    }

    public ControlConfig setRotationResponseCurve(float v) {
        rotationResponseCurve = v;
        return  this;
    }

    public ControlConfig setAccelerationLimit(float v) {
        accelerationLimit = v;
        return  this;
    }

    public ControlConfig setLargeStep(float v) {
        largeStep = v;
        return  this;
    }

    public ControlConfig setSmallStep(float v) {
        smallStep = v;
        return  this;
    }

    public ControlConfig setDriveSlowModeMultiplier(float v) {
        driveSlowModeMultiplier = v;
        return  this;
    }

    public ControlConfig setUseDevMode(boolean v) {
        useDevMode = v;
        return this;
    }
}
