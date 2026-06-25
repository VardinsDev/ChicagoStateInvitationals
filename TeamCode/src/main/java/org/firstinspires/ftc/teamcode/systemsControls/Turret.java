package org.firstinspires.ftc.teamcode.systemsControls;

import static org.firstinspires.ftc.teamcode.utils.RobotConstants.*;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.Pose;
import com.qualcomm.hardware.dfrobot.HuskyLens;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.ServoImplEx;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.systemsControls.visionSystem.AprilTagDetection;
import org.firstinspires.ftc.teamcode.systemsControls.visionSystem.AprilTags;
import org.firstinspires.ftc.teamcode.systemsControls.visionSystem.VisionSystem;

@Configurable
public class Turret {


    // === TUNING ===


    public enum TurretState {
        IDLE ,
        SEARCHING ,
        ACQUIRING, // While searching is snapping based off of mathamatical inference, ACQUIRING is using a small sweep to visually find the april tag in the lens.
        LOCKED , // Uses a PID controller to keep the april tag at the center of the lens
    }

    private TurretState state = TurretState.IDLE;



    private long lastStepTime = 0;


    private AprilTags targetTag;
    private VisionSystem VSystem;
    private  boolean currentlyTracking;

    private Pose targetTagLocation;
    private  Pose currentLocation;
    private  float currentLocationTagCentricX;
    private  float currentLocationTagCentricY;

    private long servoMovementStartTime = 0;
    private  float targetAngle;

    private float baseSearchAngle = 0.0f;

    private  float lastVisionError = 0;
    int currentCounter = 0;
    boolean movingPositive = true;
    Follower follower;

    Servo turretServo;

    /***
     *
     * @param camera - A reference to the camera on the bot
     * @param cameraUpdatePeriod - how often to read the cameras data, in milliseconds
     * @param tele - a reference to the telemetry used on the DS
     */
    public  Turret(HuskyLens camera, int cameraUpdatePeriod, Telemetry tele, Follower follower,  ServoImplEx turretServo) {
       VSystem = new VisionSystem(cameraUpdatePeriod, camera, tele, HuskyLens.Algorithm.TAG_RECOGNITION);
       currentlyTracking = false;
       this.follower = follower;
       this.turretServo = turretServo;

       turretServo.setPosition(SERVO_IDLE_POSITION);
    }

    public void startTracking(AprilTags targetTag) {
        this.targetTag = targetTag;
        currentlyTracking = true;
        this.state = TurretState.SEARCHING;

        this.currentCounter = 0;
        this.movingPositive = true;
        this.lastVisionError = 0f;
        this.lastStepTime = System.currentTimeMillis();
    }

    public void stopTracking() {
        currentlyTracking = false;
    }

    public void update() {
        if (!currentlyTracking) {
            state = TurretState.IDLE;
            return;
        }

        // FSM
        switch (state) {
            case IDLE:
                turretServo.setPosition(SERVO_IDLE_POSITION);
                break;

            case SEARCHING:
                state = search(follower.getPose());
                break;

            case ACQUIRING:
                state = acquire();
                break;

            case LOCKED:
                state = lock();
                break;
        }
    }

    private TurretState search(Pose currentPosition) {
        targetTagLocation = targetTag.fieldPose;
        currentLocation = follower.getPose();

        currentLocationTagCentricX = (float) (currentLocation.getX() - targetTagLocation.getX());
        currentLocationTagCentricY = (float) (currentLocation.getY() - targetTagLocation.getY());

        float expectedAngle = (float) Math.atan2(currentLocationTagCentricY, currentLocationTagCentricX);

        float robotRelativeAngle = expectedAngle - (float) follower.getHeading();

        robotRelativeAngle = (float) Math.atan2(Math.sin(robotRelativeAngle), Math.cos(robotRelativeAngle));

        TurretState nextState = TurretState.ACQUIRING;

        //not using function due to requirement of extra code in min/max IF blocks

        if (robotRelativeAngle > maxLimit) {
            robotRelativeAngle = maxLimit;
            nextState = TurretState.SEARCHING;
            return TurretState.SEARCHING; // if we hit mechanical limit likely cant see april tag, no point in acquiring
        } else if (robotRelativeAngle < minLimit) {
            robotRelativeAngle = minLimit;
            nextState = TurretState.SEARCHING;
        }

        boolean servoSet = setTurretAngle(robotRelativeAngle);

        if (servoSet) {
            baseSearchAngle = robotRelativeAngle;
            return  nextState;
        }

        return TurretState.SEARCHING;
    }

    private  TurretState acquire() {
        // no detection
        if (VSystem.getDetection(targetTag) == null) {
            long currentTime = System.currentTimeMillis();
            if (currentTime - lastStepTime < VISION_WAIT_TIME_MS) {
                return TurretState.ACQUIRING;
            }

            lastStepTime = currentTime;

            float sweepAngle = baseSearchAngle + (currentCounter * turretStepSize);
            setTurretAngle(sweepAngle); // Set The Turret Angle To next Sweep Angle

            // Update Counter
            if (movingPositive) {
                if (currentCounter < turretSteps) {
                    currentCounter++;
                } else {
                    currentCounter = -1;
                    movingPositive = false;
                }
            } else {
                if (currentCounter > -turretSteps) {
                    currentCounter--;
                } else {
                    return TurretState.SEARCHING; // Did not find tag, go back to search phase
                }
            }
        }

        else {
            targetAngle = baseSearchAngle + (currentCounter * turretStepSize); // Reset target angle to current Radian Position
            return TurretState.LOCKED; // Transition to PID for locking
        }

        return  TurretState.ACQUIRING;
    }

    private  TurretState lock() {
        AprilTagDetection det = VSystem.getDetection(targetTag);

        if (det == null) return  TurretState.ACQUIRING; // TO-DO replace with a frame counter

        float currentError = CAMERA_CENTER_X - det.centerLocationX;

        float errorChange = currentError - lastVisionError;
        lastVisionError = currentError;

        float pidOutputAdjustment = (float) ((currentError * Kp) - (errorChange * Kd));

        targetAngle += pidOutputAdjustment;

        setTurretAngle(targetAngle);

        return TurretState.LOCKED;
    }

    public boolean setTurretAngle(float theta) {
        theta = normalizeAndClampAngle(theta);
        float servoPos = normalizeToZeroOne(theta);

        if (servoPos != turretServo.getPosition()) {
            servoMovementStartTime = System.currentTimeMillis();
            turretServo.setPosition(servoPos);
        }

        long timeElapsed = System.currentTimeMillis() - servoMovementStartTime;

        return timeElapsed >= TURRET_LOCK_DELAY;
    }

    public void displayDeveloperTelemetry(Telemetry tele) {
        tele.addData("State", state);
        tele.addData("Current Servo Angle", targetAngle);
        tele.addData("Tag Tracking Name", targetTag.name());
    }

    private float normalizeAndClampAngle(float angle) {
        angle = (float) Math.atan2(Math.sin(angle), Math.cos(angle));

        if (angle > maxLimit) {
            return  maxLimit;
        } else if (angle < minLimit) {
            return minLimit;
        }

        return  angle;
    }

    private float normalizeToZeroOne(float angle) {
        return (angle - minLimit) / (maxLimit - minLimit);
    }
}
