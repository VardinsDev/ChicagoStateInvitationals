package org.firstinspires.ftc.teamcode.controls;

import android.service.controls.Control;

import com.qualcomm.robotcore.hardware.Gamepad;
import java.util.function.Supplier;

public class DefaultProfile implements ControlProfile {

    private final Gamepad driverOne;
    private final Gamepad driverTwo;

    private  final ControlConfig config;
    // Pass the gamepads into the constructor once
    public DefaultProfile(Gamepad driverOne, Gamepad driverTwo) {
        this.driverOne = driverOne;
        this.driverTwo = driverTwo;

        config = new ControlConfig(); //use defaults in default profile
    }

    // ===== MOVEMENT =====

    @Override
    public Supplier<Float> movementX() {
        return () -> driverOne.right_stick_x;
    }

    @Override
    public Supplier<Float> movementY() {
        return () -> driverOne.right_stick_y;
    }

    @Override
    public Supplier<Float> rotation() {
        return () -> driverOne.left_stick_x;
    }

    // ===== TOGGLES =====

    @Override
    public Supplier<Boolean> slowModeToggle() {
        return () -> driverOne.right_stick_button;
    }

    @Override
    public Supplier<Boolean> intakeActiveToggle() {
        return () -> driverTwo.triangle;
    }

    // ===== INTAKE =====

    @Override
    public Supplier<Integer> intakePowerLargeAdjustment() {
        return () -> {
            if (driverOne.dpad_left) return -1;
            if (driverOne.dpad_right) return 1;
            return 0;
        };
    }

    @Override
    public Supplier<Integer> intakePowerSmallAdjustment() {
        return () -> {
            if (driverOne.dpad_down) return -1;
            if (driverOne.dpad_up) return 1;
            return 0;
        };
    }

    @Override
    public Supplier<Integer> intakeDirection() {
        return () -> 1;
    }

    // ===== SHOOTER (Moved to driverTwo to fix the conflict) =====

    @Override
    public Supplier<Integer> shootPowerLargeAdjustment() {
        return () -> {
            if (driverTwo.dpad_left) return -1;
            if (driverTwo.dpad_right) return 1;
            return 0;
        };
    }

    @Override
    public Supplier<Integer> shootPowerSmallAdjustment() {
        return () -> {
            if (driverTwo.dpad_down) return -1;
            if (driverTwo.dpad_up) return 1;
            return 0;
        };
    }

    @Override
    public Supplier<Boolean> shooterActive() {
        return () -> false;
    }

    @Override
    public Supplier<Boolean> fire() {
        // Fixed the .right_trigger_pressed compilation error
        return () -> driverOne.right_trigger > 0.5f;
    }

    @Override
    public Supplier<ControlConfig> config() {
        return () -> config;
    }
}