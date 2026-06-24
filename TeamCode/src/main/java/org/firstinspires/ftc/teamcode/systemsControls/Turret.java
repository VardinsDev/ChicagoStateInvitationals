package org.firstinspires.ftc.teamcode.systemsControls;

import com.qualcomm.hardware.dfrobot.HuskyLens;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.systemsControls.visionSystem.AprilTags;
import org.firstinspires.ftc.teamcode.systemsControls.visionSystem.VisionSystem;

public class Turret {
    public final int IDLE = 0;
    public final int SEARCHING = 1;
    public final int ACQUIRING = 2; // While searching is snapping based off of mathamatical inference, ACQUIRING is using a small sweep to visually find the april tag in the lens.
    public final int LOCKED = 3; // Uses a PID controller to keep the april tag at the center of the lens
    private AprilTags targetTag;
    private VisionSystem VSystem;
    private  boolean currentlyTracking;

    /***
     *
     * @param camera - A reference to the camera on the bot
     * @param cameraUpdatePeriod - how often to read the cameras data, in milliseconds
     * @param tele - a reference to the telemetry used on the DS
     */
    public  Turret(HuskyLens camera, int cameraUpdatePeriod, Telemetry tele) {
       VSystem = new VisionSystem(cameraUpdatePeriod, camera, tele, HuskyLens.Algorithm.TAG_RECOGNITION);
       currentlyTracking = false;
    }

    public void startTracking(AprilTags targetTag) {
        this.targetTag = targetTag;
        currentlyTracking = true;
    }

    public void stopTracking() {
        currentlyTracking = false;
    }

    public void update() {

    }

    public void setTurretAngle() {

    }

    private void setPower() {

    }
}
