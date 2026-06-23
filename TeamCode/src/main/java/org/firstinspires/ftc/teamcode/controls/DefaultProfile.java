package org.firstinspires.ftc.teamcode.controls;

import com.qualcomm.robotcore.hardware.Gamepad;

import java.util.function.Supplier;

public class DefaultProfile implements ControlProfile {

    // ===== MOVEMENT =====

    @Override
    public Supplier<Float> movementX(Gamepad driverOne, Gamepad driverTwo) {
        return () -> driverOne.right_stick_x;
    }

    @Override
    public Supplier<Float> movementY(Gamepad driverOne, Gamepad driverTwo) {
        return () -> driverOne.right_stick_y;
    }

    @Override
    public Supplier<Float> rotation(Gamepad driverOne, Gamepad driverTwo) {
        return () -> driverOne.left_stick_x;
    }

    // ===== TOGGLES =====

    @Override
    public Supplier<Boolean> slowModeToggle(Gamepad driverOne, Gamepad driverTwo) {
        return () -> driverOne.right_stick_button;
    }

    @Override
    public Supplier<Boolean> intakeActiveToggle(Gamepad driverOne, Gamepad driverTwo) {
        return () -> driverTwo.triangle;
    }

    // ===== INTAKE =====

    @Override
    public Supplier<Integer> intakePowerLargeAdjustment(Gamepad driverOne, Gamepad driverTwo) {
        return () -> {
            if (driverOne.dpad_left) return -1;
            if (driverOne.dpad_right) return 1;
            return 0;
        };
    }

    @Override
    public Supplier<Integer> intakePowerSmallAdjustment(Gamepad driverOne, Gamepad driverTwo) {
        return () -> {
            if (driverOne.dpad_down) return -1;
            if (driverOne.dpad_up) return 1;
            return 0;
        };
    }

    @Override
    public Supplier<Integer> intakeDirection(Gamepad driverOne, Gamepad driverTwo) {
        // Not defined in your current Controller → default fallback
        return () -> 1;
    }

    // ===== SHOOTER =====

    @Override
    public Supplier<Integer> shootPowerLargeAdjustment(Gamepad driverOne, Gamepad driverTwo) {
        return () -> {
            if (driverOne.dpad_left) return -1;
            if (driverOne.dpad_right) return 1;
            return 0;
        };
    }

    @Override
    public Supplier<Integer> shootPowerSmallAdjustment(Gamepad driverOne, Gamepad driverTwo) {
        return () -> {
            if (driverOne.dpad_down) return -1;
            if (driverOne.dpad_up) return 1;
            return 0;
        };
    }

    @Override
    public Supplier<Boolean> shooterActive(Gamepad driverOne, Gamepad driverTwo) {
        // Not currently wired in your Controller → safe default
        return () -> false;
    }

    @Override
    public Supplier<Boolean> fire(Gamepad driverOne, Gamepad driverTwo) {
        return () -> driverOne.right_trigger_pressed;
    }
}