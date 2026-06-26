package org.firstinspires.ftc.teamcode.autonomous.blue;

import static org.firstinspires.ftc.teamcode.autonomous.pedroPathing.Tuning.follower;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Paths.AutoConfiguration;
import org.firstinspires.ftc.teamcode.Paths.TurtleRunner;
import org.firstinspires.ftc.teamcode.utils.TelemetryMenu;

@Autonomous(name = "Blue Prism Goal")
public class BluePrism extends LinearOpMode {

    @Override
    public void runOpMode() {
        TelemetryMenu menu = new TelemetryMenu(this, gamepad1);

        String[] rowsOptions = {"1", "2", "3"};
        menu.setMenu("Rows", rowsOptions);
        int rows = menu.run();

        String[] batteryOptions = {"Charged", "Not Charged"};
        menu.setMenu("Battery State", batteryOptions);
        int battery = menu.run();

        String[] directionOptions = {"Forward", "Backwards"};
        menu.setMenu("Direction", directionOptions);
        int direction = menu.run();

        String[] choices = {rowsOptions[rows], batteryOptions[battery], directionOptions[direction]};

        telemetry.addLine("=== Ready to Run ===");
        telemetry.addData("Rows",  rows + 1);
        telemetry.addData("Battery State", battery == 0 ? "Charged" : "Uncharged");
        telemetry.addData("Direction", direction == 0 ? "Forward" : "Backwards");
        telemetry.update();

        waitForStart();

        if (opModeIsActive()) {
            AutoConfiguration config = new AutoConfiguration(
                    rows + 1,
                    battery == 0
                            ? AutoConfiguration.BatteryState.CHARGED
                            : AutoConfiguration.BatteryState.UNCHARGED,
                    direction == 0
                            ? AutoConfiguration.Direction.FORWARD
                            : AutoConfiguration.Direction.BACKWARD
            );
            TurtleRunner.run("Paths/bluePrism.turt", follower, this, config);
            while (opModeIsActive()) {
                //Things

            }
        }
    }
}