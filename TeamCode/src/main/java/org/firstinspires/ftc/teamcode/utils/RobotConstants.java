package org.firstinspires.ftc.teamcode.utils;

import com.bylazar.configurables.annotations.Configurable;

@Configurable
public class RobotConstants {

    // === TURRET CONSTANTS ===
    public static  double Kp = 0;
    public static double Kd = 0;

    public static float CAMERA_CENTER_X = 160f;

    public static float maxLimit = (float) (Math.PI / 2.0); //90
    public static float minLimit = (float) (-Math.PI / 2.0); //-90

    public static long VISION_WAIT_TIME_MS = 20;

    public static float SERVO_IDLE_POSITION = 0.5f; // Centered

    public static int turretSteps = 5; //number of steps in each direction that turret sweeps when acquiring
    public static float turretStepSize = (float) (Math.PI / 45); // 4 degrees in radians

    public static float TURRET_LOCK_DELAY = 50; // MS

    // === SHOOTER CONSTANTS ===

    public static int MAX_MOTOR_RPM = 6000;

    public static float RPM_TOLERANCE = 100; // 100 RPM tolerance


}
