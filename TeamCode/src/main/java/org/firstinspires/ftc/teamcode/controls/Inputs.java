package org.firstinspires.ftc.teamcode.controls;
public class Inputs {

    public static class ShooterInput {
        public  float delta;
        public  boolean active;
        public  int direction;

        public  boolean fire;

        public ShooterInput(Float delta, boolean enabled, int direction, boolean fire) {
            this.delta = delta;
            this.active = enabled;
            this.direction = direction;
            this.fire = fire;
        }

        public void set(float delta, boolean active, int direction, boolean fire) {
                this.delta = delta;
                this.active = active;
                this.direction = direction;
                this.fire = fire;
        }
    }

    public static class IntakeInput {
        public  float delta;
        public  boolean active;
        public  int direction;

        public IntakeInput(Float delta, boolean active, int direction) {
            this.delta = delta;
            this.active = active;
            this.direction = direction;
        }

        public void set(float delta, boolean active, int direction) {
            this.delta = delta;
            this.active = active;
            this.direction = direction;
        }
    }

    public static class movementInput {
        public  float X;
        public  float Y;
        public  float rotation;

        public movementInput(float X, float Y, float rotation) {
            this.Y = Y;
            this.X = X;
            this.rotation = rotation;
        }

        public void set(float X, float Y, float rotation) {
            this.X = X;
            this.Y = Y;
            this.rotation = rotation;
        }
    }
}