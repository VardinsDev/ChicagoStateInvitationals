//TO-DO
// Remove the re instantiation of snapshots and stuff everytime to cut down on garbage creation

package org.firstinspires.ftc.teamcode.controls;


import com.qualcomm.robotcore.hardware.Gamepad;
import org.firstinspires.ftc.teamcode.utils.ToggleButton;

import java.util.function.Supplier;

/**
 * This Is An Abstraction Build Upon Controller Meant To Be Used Instead Of Directly Looking at Game Pads
 * To use first insantiate a profile and then instantiate controller with the seleceted profile.
 * From that point you can monitor the poll function and snapshot in order to activate any given motors.
 * **/
public class Controller {

    private static final float LARGE_STEP = 0.1f;
    private static final float SMALL_STEP = 0.01f;


    // ======= SUPPLIERS ======

    // === MOVEMENT ===
    private final Supplier<Float> movementX;
    private final Supplier<Float> movementY;
    private final Supplier<Float> rotation;

    private final ToggleButton slowModeToggle;
    Supplier<Boolean> slowModeToggleInput;

    // === INTAKE ===

    private final Supplier<Integer> intakePowerLargeAdjustment;
    private final Supplier<Integer> intakePowerSmallAdjustment;
    private final Supplier<Integer> intakeDirection;
    Supplier<Boolean> intakeToggleInput;
    private final ToggleButton intakeActive;

    // === Shooter ===

    private final Supplier<Integer> shootPowerLargeAdjustment;
    private final Supplier<Integer> shootPowerSmallAdjustment;
    private final Supplier<Boolean> shooterActive;
    private final Supplier<Boolean> fire; // FIRE IN THE HOLEEEEEEEEE


    public Controller(Gamepad gamepad1, Gamepad gamepad2, ControlProfile profile) {
        movementX = profile.movementX();
        movementY = profile.movementY();
        rotation = profile.rotation();

        intakePowerLargeAdjustment = profile.intakePowerLargeAdjustment();
        intakePowerSmallAdjustment = profile.intakePowerSmallAdjustment();
        intakeDirection = profile.intakeDirection();

        shootPowerLargeAdjustment = profile.shootPowerLargeAdjustment();
        shootPowerSmallAdjustment = profile.shootPowerSmallAdjustment();

        shooterActive = profile.shooterActive();
        fire = profile.fire();

        intakeToggleInput = profile.intakeActiveToggle();
        intakeActive = new ToggleButton(false);

        slowModeToggleInput = profile.slowModeToggle();
        slowModeToggle = new ToggleButton(false);
    }


    //updates all special controls such as toggle buttons and the such
    public void updateAllControls() {
        slowModeToggle.update(slowModeToggleInput.get());
        intakeActive.update(intakeToggleInput.get());
    }

    // ====== CONTROL POLLING ======


    //master poll method to get everything
    public ControllerSnapshot poll() {

        updateAllControls();

        ControllerSnapshot snapshot = new ControllerSnapshot();

        Inputs.movementInput move = getMovementCommand();
        snapshot.movementX = move.X;
        snapshot.movementY = move.Y;
        snapshot.rotation = move.rotation;

        snapshot.slowMode = slowModeToggle.get();

        Inputs.IntakeInput intake = getIntakeCommand();
        snapshot.intakeDelta = intake.delta;
        snapshot.intakeActive = intake.active;
        snapshot.intakeDirection = intake.direction;

        Inputs.ShooterInput shooter = getShootCommand();
        snapshot.shootDelta = shooter.delta;
        snapshot.shooterActive = shooter.active;
        snapshot.fire = shooter.fire;

        return snapshot;
    }




    // ====== SPECIFICS =======
    // === MOVEMENT ===

    public Inputs.movementInput getMovementCommand() {
        return new Inputs.movementInput(
                movementY.get(),
                movementX.get(),
                rotation.get()
        );
    }

    public boolean getSlowMode() {
        return slowModeToggle.get();
    }

    // ====== SHOOTER ======

    public Inputs.ShooterInput getShootCommand() {

        float delta = 0f;

        //calculate delta based off of large and small adjustment assuming they are zero when inactive
        delta += (shootPowerLargeAdjustment.get() * LARGE_STEP) + (shootPowerSmallAdjustment.get() * SMALL_STEP);

        return new Inputs.ShooterInput(
                delta,
                shooterActive.get(),
                1, //hardcoded for now
                fire.get()
        );
    }

    // ====== INTAKE ======

    public Inputs.IntakeInput getIntakeCommand() {
        float delta = 0f;

        delta += (intakePowerLargeAdjustment.get() * LARGE_STEP) + (intakePowerSmallAdjustment.get() * SMALL_STEP);
        return new Inputs.IntakeInput(delta, intakeActive.get(), intakeDirection.get());
    }
}