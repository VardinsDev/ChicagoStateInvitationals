package org.firstinspires.ftc.teamcode.controls;


import com.qualcomm.robotcore.hardware.Gamepad;
import java.util.function.Supplier;

public interface ControlProfile {

    // ===== MOVEMENT =====
    Supplier<Float> movementX(Gamepad driverOne, Gamepad driverTwo);
    Supplier<Float> movementY(Gamepad driverOne, Gamepad driverTwo);
    Supplier<Float> rotation(Gamepad driverOne, Gamepad driverTwo);

    // ===== TOGGLES =====
    Supplier<Boolean> slowModeToggle(Gamepad driverOne, Gamepad driverTwo);

    Supplier<Boolean> intakeActiveToggle(Gamepad driverOne, Gamepad driverTwo);

    // ===== INTAKE =====
    Supplier<Integer> intakePowerLargeAdjustment(Gamepad driverOne, Gamepad driverTwo);
    Supplier<Integer> intakePowerSmallAdjustment(Gamepad driverOne, Gamepad driverTwo);
    Supplier<Integer> intakeDirection(Gamepad driverOne, Gamepad driverTwo);

    // ===== SHOOTER =====
    Supplier<Integer> shootPowerLargeAdjustment(Gamepad driverOne, Gamepad driverTwo);
    Supplier<Integer> shootPowerSmallAdjustment(Gamepad driverOne, Gamepad driverTwo);

    Supplier<Boolean> shooterActive(Gamepad driverOne, Gamepad driverTwo);
    Supplier<Boolean> fire(Gamepad driverOne, Gamepad driverTwo);
}