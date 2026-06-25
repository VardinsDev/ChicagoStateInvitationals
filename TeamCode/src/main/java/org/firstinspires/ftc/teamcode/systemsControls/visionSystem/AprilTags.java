package org.firstinspires.ftc.teamcode.systemsControls.visionSystem;

import com.pedropathing.geometry.Pose;

public enum AprilTags {
    BLUE_GOAL (20, new Pose(14.877, 171.954)),
    BLUE_PRISM (10, new Pose(0, 0)),
    RED_GOAL (24, new Pose(175, 172)),
    RED_PRISM (14, new Pose(0, 0));

    public final int id;
    public final Pose fieldPose;
    AprilTags(int id, Pose fieldPose) {
        this.id = id;
        this.fieldPose = fieldPose;
    }
}