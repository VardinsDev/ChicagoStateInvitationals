package org.firstinspires.ftc.teamcode.systemsControls.visionSystem;

import com.pedropathing.geometry.Pose;


public class AprilTagDetection {
    public  int id;
    public  int detectionHeight;
    public  int detectionLength;

    public float centerLocationX;

    public float centerLocationY;

    public  String name;

    public AprilTagDetection(int id, int detectionHeight, int detectionLength, float centerLocationX, float centerLocationY) {
        this.id = id;
        this.detectionHeight = detectionHeight;
        this.detectionLength = detectionLength;
        this.centerLocationX = centerLocationX;
        this.centerLocationY = centerLocationY;

        String resolvedName = "UNKNOWN";

        this.name = resolveName(id);
    }

    public AprilTagDetection() {
        this.id = 0;
        this.detectionHeight = 0;
        this.detectionLength = 0;
        this.centerLocationX = 0;
        this.centerLocationY = 0;

        this.name = "UNKNOWN";
    }

    public Pose getCenterPose() {
        return  new Pose(centerLocationX, centerLocationY);
    }
    public static String resolveName(int id) {
        for (AprilTags tag : AprilTags.values()) {
            if (tag.id == id) return tag.name();
        }
        return "UNKNOWN";
    }

    public static int resolveID(AprilTags tag) {
        return  tag.id;
    }

    public static int resolveID(String name){
        for (AprilTags tag : AprilTags.values()) {
            if (tag.name().equalsIgnoreCase(name)) return tag.id;
        }
        return -1;
    }
}
