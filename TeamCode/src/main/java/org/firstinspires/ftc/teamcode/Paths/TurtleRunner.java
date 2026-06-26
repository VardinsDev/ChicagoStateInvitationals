package org.firstinspires.ftc.teamcode.Paths;

import com.google.gson.Gson;
import com.pedropathing.follower.Follower;
import com.pedropathing.paths.PathChain;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import java.io.InputStream;
import java.util.List;

public class TurtleRunner {
    public static void run(
            String assetPath,
            Follower follower,
            LinearOpMode opMode,
            AutoConfiguration config) {

        try {
            InputStream is = opMode.hardwareMap.appContext.getAssets().open(assetPath);

            String json = TurtleCompiler.readAssetFile(is);

            Gson gson = new Gson();
            TurtleFile file = gson.fromJson(json, TurtleFile.class);

            PathProgram program =
                    TurtleCompiler.compile(file, follower, config);
            for (PathChain path : program.paths) {
                follower.followPath(path);

                while (follower.isBusy() && opMode.opModeIsActive()) {
                    follower.update();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            opMode.telemetry.addLine("TurtleRunner crashed!");
            opMode.telemetry.update();
        }
    }
}
