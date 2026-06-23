package org.firstinspires.ftc.teamcode.controls;
public class Inputs {

    public static class ShooterInput {
        public final double delta;
        public final boolean active;
        public final int direction;

        public final boolean fire;

        public ShooterInput(double delta, boolean enabled, int direction, boolean fire) {
            this.delta = delta;
            this.active = enabled;
            this.direction = direction;
            this.fire = fire;
        }
    }

    public static class IntakeInput {
        public final double delta;
        public final boolean active;
        public final int direction;

        public IntakeInput(double delta, boolean active, int direction) {
            this.delta = delta;
            this.active = active;
            this.direction = direction;
        }
    }

    public static class movementInput {
        public final double forward;
        public final boolean strafe;
        public final int rotation;

        public movementInput(double forward, boolean strafe, int rotation) {
            this.forward = forward;
            this.strafe = strafe;
            this.rotation = rotation;
        }
    }
}