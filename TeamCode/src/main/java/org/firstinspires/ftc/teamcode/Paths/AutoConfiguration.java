package org.firstinspires.ftc.teamcode.Paths;

public class AutoConfiguration {
    public final int rows;
    public final BatteryState batteryState;
    public final Direction direction;

    public AutoConfiguration(int rows,
                             BatteryState batteryState,
                             Direction direction) {
        this.rows = rows;
        this.batteryState = batteryState;
        this.direction = direction;
    }
    public enum BatteryState {
        CHARGED,
        UNCHARGED
    }
    public enum Direction {
        FORWARD,
        BACKWARD
    }

}
