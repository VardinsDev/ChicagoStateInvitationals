package org.firstinspires.ftc.teamcode.controls;
public class Inputs {

    public static class ShooterInput {
        public final Float delta;
        public final boolean active;
        public final int direction;

        public final boolean fire;

        public ShooterInput(Float delta, boolean enabled, int direction, boolean fire) {
            this.delta = delta;
            this.active = enabled;
            this.direction = direction;
            this.fire = fire;
        }
    }

    public static class IntakeInput {
        public final Float delta;
        public final boolean active;
        public final int direction;

        public IntakeInput(Float delta, boolean active, int direction) {
            this.delta = delta;
            this.active = active;
            this.direction = direction;
        }
    }

    public static class movementInput {
        public final Float Y;
        public final Float X;
        public final Float rotation;

        public movementInput(Float Y, Float X, Float rotation) {
            this.Y = Y;
            this.X = X;
            this.rotation = rotation;
        }
    }
}