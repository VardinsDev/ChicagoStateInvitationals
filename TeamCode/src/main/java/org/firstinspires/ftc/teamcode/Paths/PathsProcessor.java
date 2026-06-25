package org.firstinspires.ftc.teamcode.Paths;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.teamcode.autonomous.pedroPathing.Tuning.follower;

import com.google.gson.Gson;
import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.utils.TelemetryMenu;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PathsProcessor {
    public static String readAssetFile(InputStream is) {
        StringBuilder builder = new StringBuilder();

        try (BufferedReader reader =
                new BufferedReader(new InputStreamReader(is))) {
            String line;

            while ((line = reader.readLine()) != null) {
                builder.append(line);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return builder.toString();
    }

    private static PathChain buildPath(Line line, Follower follower) {
        BezierCurve curve;

        if (line.controlPoints == null || line.controlPoints.isEmpty()) {
            curve = new BezierCurve(
                    new Pose(0,0),
                    new Pose(line.endPoint.x, line.endPoint.y)
            );
        } else {
            Pose cp = new Pose(
                    line.controlPoints.get(0).getX(),
                    line.controlPoints.get(0).getY()
            );

            curve = new BezierCurve(
                    new Pose(0,0),
                    cp,
                    new Pose(line.endPoint.x, line.endPoint.y)
            );
        }
        return follower.pathBuilder()
                .addPath(curve)
                .setLinearHeadingInterpolation(
                        Math.toRadians(line.endPoint.startDeg),
                        Math.toRadians(line.endPoint.endDeg)
                ).build();
    }

    public static List<PathChain> buildPathsFromFile(String json, Follower follower, LinearOpMode linearOpMode) {
        Gson gson = new Gson();
        List<PathChain> paths = new ArrayList<>();

        TurtleFile file = gson.fromJson(json, TurtleFile.class);

        Map<String, Line> lineMap = new HashMap<>();

        for (Line line : file.lines) {
            lineMap.put(line.id, line);
        }

        for (SequenceItem item : file.sequence) {
            Line line = lineMap.get(item.lineId);
            if (line == null) {
                TelemetryMenu menu = new TelemetryMenu(linearOpMode, gamepad1);

                String[] Choice = {"Okay", "Okay"};
                menu.setMenu("Rows", Choice);
                int rows = menu.run();
            }

            PathChain path = buildPath(line, follower);
            paths.add(path);
        }
        return paths;
    }
}
