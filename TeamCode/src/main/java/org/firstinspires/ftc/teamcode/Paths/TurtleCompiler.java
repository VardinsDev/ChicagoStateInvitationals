package org.firstinspires.ftc.teamcode.Paths;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TurtleCompiler {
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

    private static PathChain compileLine(Line line, Pose startPose, Follower follower) {
        BezierCurve curve;

        if (line.controlPoints == null || line.controlPoints.isEmpty()) {
            curve = new BezierCurve(
                    startPose,
                    new Pose(line.endPoint.x, line.endPoint.y)
            );
        } else {
            Pose cp = new Pose(
                    line.controlPoints.get(0).getX(),
                    line.controlPoints.get(0).getY()
            );

            curve = new BezierCurve(
                    startPose,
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

    public static List<PathChain> buildPathsFromFile(TurtleFile file, Follower follower, LinearOpMode linearOpMode, AutoConfiguration config) {
        List<PathChain> paths = new ArrayList<>();

        Map<String, Line> lineMap = new HashMap<>();

        for (Line line : file.lines) {
            lineMap.put(line.id, line);
        }

        Pose currentPose = new Pose(
                file.startPoint.x,
                file.startPoint.y
        );

        for (SequenceItem item : file.sequence) {
            Line line = lineMap.get(item.lineId);
            if (line == null) {
                linearOpMode.telemetry.addData(
                        "Turtle Error",
                        "Missing line for id %s", item.lineId);
                linearOpMode.telemetry.update();

                throw new IllegalStateException(
                        "Missing line: " + item.lineId);
            }

            PathChain path = compileLine(line, currentPose, follower);
            paths.add(path);

            currentPose = new Pose(
                    line.endPoint.x,
                    line.endPoint.y
            );
        }
        return paths;
    }

    public static PathProgram compile(
            TurtleFile file,
            Follower follower,
            AutoConfiguration config
    ) {
        List<PathChain> output = new ArrayList<>();

        Map<String, Line> lineMap = new HashMap<>();
        for (Line line : file.lines) {
            lineMap.put(line.id, line);
        }

        Pose currentPose = new Pose(
                file.startPoint.x,
                file.startPoint.y
        );

        for (SequenceItem item : file.sequence) {
            Line line = lineMap.get(item.lineId);
            if (line == null) continue;

            String name = line.name;
            if (name.startsWith("Row")) {
                int rowNumber = Integer.parseInt(name.substring(3));

                if (rowNumber > config.rows) {
                    continue;
                }
            }

            if (name.startsWith("Shoot")) {
                int shotNumber = Integer.parseInt(name.substring(5));

                if (shotNumber > config.rows + 1) {
                    continue;
                }
            }

            PathChain compiled = compileLine(line, currentPose, follower);

            output.add(compiled);

            currentPose = new Pose(
                    line.endPoint.x,
                    line.endPoint.y
            );
        }

        return new PathProgram(output);
    }
}
