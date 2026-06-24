package org.firstinspires.ftc.teamcode.utils;

public class mathUtils {
    public static float clamp(float min, float max, float value){
        return Math.min(max, Math.max(min, value));
    }
}
