package org.firstinspires.ftc.teamcode.systemsControls.visionSystem;

import com.pedropathing.geometry.Pose;
import com.qualcomm.hardware.dfrobot.HuskyLens;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.internal.system.Deadline;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class VisionSystem {

    private final int MAX_DETECTIONS = 10;
    private final HuskyLens camera;

    private final ArrayList<AprilTagDetection> detectionsPool;

    private int lastDetectionCount = 0;

    public boolean targetFound;

    Deadline rateLimit;

    Telemetry tele;
    public VisionSystem(int READ_PERIOD, HuskyLens camera, Telemetry tele, HuskyLens.Algorithm alg) {
        this.camera = camera;
        this.tele = tele;

        rateLimit  = new Deadline(READ_PERIOD, TimeUnit.MILLISECONDS);

        rateLimit.expire(); // Expire it so we dont skip first iteration

        // Confirm Communication
        if (!ping()) {
            tele.addLine("Husky Lens Could Not Communicate");
        }

        camera.selectAlgorithm(alg);

        detectionsPool = new ArrayList<AprilTagDetection>(MAX_DETECTIONS);

        for (int i = 0; i < MAX_DETECTIONS; i++) {
            detectionsPool.add(new AprilTagDetection());
        }
    }

    public List<AprilTagDetection> getAllDetections(){
        if (!rateLimit.hasExpired()) return detectionsPool.subList(0, lastDetectionCount);
        HuskyLens.Block[] blocks = camera.blocks();

        if (blocks == null) {
            return detectionsPool.subList(0, 0);
        }

        int detectionCount = Math.min(blocks.length, MAX_DETECTIONS);

        for (int i = 0; i < detectionCount; i++) {
            AprilTagDetection det = detectionsPool.get(i);

            det.detectionHeight = blocks[i].height;
            det.detectionLength = blocks[i].width;
            det.id = blocks[i].id;
            det.centerLocationX = blocks[i].x;
            det.centerLocationY = blocks[i].y;
        }

        rateLimit.reset();
        lastDetectionCount = detectionCount;

        return detectionsPool.subList(0, detectionCount);
    }

    public AprilTagDetection getDetection(int targetId) {
        List<AprilTagDetection> dets = getAllDetections();

        for (AprilTagDetection det : dets) {
            if (det.id == targetId) {
                return det;
            }
        }

        return  null;
    }

    public AprilTagDetection getDetection(AprilTags tag) {
        return getDetection(AprilTagDetection.resolveID(tag));
    }

    public AprilTagDetection getDetection(String name) {
        return getDetection(AprilTagDetection.resolveID(name));
    }

    /***
     *
     * @return returns whether or not the ping was sucessful
     */
    public boolean ping() {
        return camera.knock();
    }
}
