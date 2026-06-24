package org.firstinspires.ftc.teamcode.systemsControls.visionSystem;

public enum AprilTags {
    BLUE_GOAL (20),
    BLUE_PRISM (10),
    RED_GOAL (24),
    RED_PRISM (14);

    public final int id;

    AprilTags(int id) {
        this.id = id;
    }
}