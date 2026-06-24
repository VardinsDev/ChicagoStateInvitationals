package org.firstinspires.ftc.teamcode.controls;

import com.bylazar.gamepad.Gamepad;

import java.util.function.Supplier;

public interface ControlProfile {

    // ===== MOVEMENT =====
    Supplier<Float> movementX();
    Supplier<Float> movementY();
    Supplier<Float> rotation();

    // ===== TOGGLES =====
    Supplier<Boolean> slowModeToggle();

    Supplier<Boolean> intakeActiveToggle();

    // ===== INTAKE =====
    Supplier<Integer> intakePowerLargeAdjustment();
    Supplier<Integer> intakePowerSmallAdjustment();
    Supplier<Integer> intakeDirection();

    // ===== SHOOTER =====
    Supplier<Integer> shootPowerLargeAdjustment();
    Supplier<Integer> shootPowerSmallAdjustment();

    Supplier<Boolean> shooterActive();
    Supplier<Boolean> fire();
    Supplier<ControlConfig> config();
}