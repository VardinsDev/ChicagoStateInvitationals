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

    private  final float LARGE_STEP;
    private  final float SMALL_STEP;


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

    // === Resuable Objets To Cut Down on GC
    ControllerSnapshot snapshot = new ControllerSnapshot();
    Inputs.ShooterInput shooterInput = new Inputs.ShooterInput(0f, false, 0, false);
    Inputs.movementInput movementInput = new Inputs.movementInput(0f, 0f, 0f);
    Inputs.IntakeInput intakeInput = new Inputs.IntakeInput(0f, false, 0);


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

        LARGE_STEP = profile.config().get().largeStep;
        SMALL_STEP = profile.config().get().smallStep;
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
       movementInput.set(
                movementX.get(),
                movementY.get(),
                rotation.get()
        );

       return movementInput;
    }

    public boolean getSlowMode() {
        return slowModeToggle.get();
    }

    // ====== SHOOTER ======

    /***
     * Returns a reusable object, do not expect separate object instances***/
    public Inputs.ShooterInput getShootCommand() {
        //calculate delta based off of large and small adjustment assuming they are zero when inactive
        float delta = (shootPowerLargeAdjustment.get() * LARGE_STEP) + (shootPowerSmallAdjustment.get() * SMALL_STEP);

        shooterInput.set(delta, shooterActive.get(), 1, fire.get());
        return shooterInput;
    }

    // ====== INTAKE ======
    /***
     * Returns a reusable object, do not expect separate object instances***/
    public Inputs.IntakeInput getIntakeCommand() {
        //ditto from shooter
        float delta = (intakePowerLargeAdjustment.get() * LARGE_STEP) + (intakePowerSmallAdjustment.get() * SMALL_STEP);

       intakeInput.set(delta, intakeActive.get(), intakeDirection.get());
       return intakeInput;
    }
}