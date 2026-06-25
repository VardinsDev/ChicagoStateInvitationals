package org.firstinspires.ftc.teamcode.autonomous.blue;

import static org.firstinspires.ftc.teamcode.autonomous.pedroPathing.Tuning.follower;

import com.google.gson.Gson;
import com.pedropathing.paths.PathChain;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Paths.Line;
import org.firstinspires.ftc.teamcode.Paths.SequenceItem;
import org.firstinspires.ftc.teamcode.Paths.TurtleFile;
import org.firstinspires.ftc.teamcode.utils.TelemetryMenu;
import org.firstinspires.ftc.teamcode.Paths.PathsProcessor;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

        InputStream is = null;
        try {
            is = hardwareMap.appContext.getAssets().open("Paths/blueNew.turt");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        String json = PathsProcessor.readAssetFile(is);

        List<PathChain> paths = PathsProcessor.buildPathsFromFile(json, follower, this);

        waitForStart();

        if (opModeIsActive()) {
            // Pre-run
            while (opModeIsActive()) {
                for (PathChain path : paths) {
                    follower.followPath(path, true);

                    while(opModeIsActive() && follower.isBusy()) {
                        follower.update();
                    }
                }

            }
        }
    }
}