package org.firstinspires.ftc.teamcode.autonomous.blue;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.utils.TelemetryMenu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Autonomous(name = "Blue Alternate Goal")
public class BlueAlternate extends LinearOpMode {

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

        telemetry.addLine("=== Ready to Run ===");
        telemetry.addData("Rows",  rows + 1);
        telemetry.addData("Battery State", battery == 0 ? "Charged" : "Uncharged");
        telemetry.addData("Direction", direction == 0 ? "Forward" : "Backwards");
        telemetry.update();

        waitForStart();

        if (opModeIsActive()) {
            // Pre-run
            while (opModeIsActive()) {
                // OpMode loop

            }
        }
    }
}