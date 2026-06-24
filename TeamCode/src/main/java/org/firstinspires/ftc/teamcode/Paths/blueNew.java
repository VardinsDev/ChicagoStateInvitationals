/* ============================================================= *
 *                 Turtle Tracer — Auto-Generated                *
 *                                                               *
 *  Version: 2.2.0.                                              *
 *  Copyright (c) 2026 Matthew Allen                             *
 *                                                               *
 *  THIS FILE IS AUTO-GENERATED — DO NOT EDIT MANUALLY.          *
 *  Changes will be overwritten when regenerated.                *
 * ============================================================= */

package org.firstinspires.ftc.teamcode.Paths;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.pedropathing.follower.Follower;
import com.pedropathing.ftc.InvertedFTCCoordinates;
import com.pedropathing.ftc.PoseConverter;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.PedroCoordinates;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.HeadingInterpolator;
import com.pedropathing.paths.PathChain;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.teamcode.autonomous.pedroPathing.Constants;

@Disabled
@Autonomous(name = "Turtle Tracer Autonomous", group = "Autonomous")
@Configurable // Panels
class TurtleTracerAutonomous extends OpMode {

  private TelemetryManager panelsTelemetry; // Panels Telemetry instance
  public Follower follower; // Pathing follower instance
  private int pathState; // Current autonomous path state (state machine)
  private ElapsedTime pathTimer; // Timer for path state machine
  private Paths paths; // Paths defined in the Paths class

  @Override
  public void init() {
    panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();
    // ...
    panelsTelemetry.debug("Status", "Initialized");
    panelsTelemetry.update(telemetry);

    follower = Constants.createFollower(hardwareMap);
    // Determine starting heading: prefer geometric heading when a path exists, otherwise fall back to explicit startPoint values
    follower.setStartingPose(new Pose(71.567, 171.048, Math.toRadians(35.000)));

    pathTimer = new ElapsedTime();
    paths = new Paths(follower); // Build paths
  }

  @Override
  public void loop() {
    follower.update(); // Update follower
    pathState = autonomousPathUpdate(); // Update autonomous state machine

    // Log values to Panels and Driver Station
    panelsTelemetry.debug("Path State", pathState);
    panelsTelemetry.debug("X", follower.getPose().getX());
    panelsTelemetry.debug("Y", follower.getPose().getY());
    panelsTelemetry.debug("Heading", follower.getPose().getHeading());
    panelsTelemetry.update(telemetry);
  }

  public static class Paths {

    public PathChain Row1;
    public PathChain Shoot1;
    public PathChain Row2;
    public PathChain Shoot2;
    public PathChain Row3;
    public PathChain Shoot3;

    public Paths(Follower follower) {
      Row1 = follower
        .pathBuilder()
        .addPath(
          new BezierCurve(
            new Pose(71.567, 171.048),
            new Pose(77.535, 97.084),
            new Pose(14.000, 105.802)
          )
        )
        .setLinearHeadingInterpolation(Math.toRadians(35), Math.toRadians(180))
        .build();

      Shoot1 = follower
        .pathBuilder()
        .addPath(
          new BezierLine(new Pose(14.000, 105.802), new Pose(47.620, 140.675))
        )
        .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(35))
        .build();

      Row2 = follower
        .pathBuilder()
        .addPath(
          new BezierCurve(
            new Pose(47.620, 140.675),
            new Pose(80.592, 74.366),
            new Pose(14.000, 82.352)
          )
        )
        .setLinearHeadingInterpolation(Math.toRadians(35), Math.toRadians(180))
        .build();

      Shoot2 = follower
        .pathBuilder()
        .addPath(
          new BezierLine(new Pose(14.000, 82.352), new Pose(47.620, 140.675))
        )
        .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(35))
        .build();

      Row3 = follower
        .pathBuilder()
        .addPath(
          new BezierCurve(
            new Pose(47.620, 140.675),
            new Pose(69.861, 50.000),
            new Pose(14.000, 58.831)
          )
        )
        .setLinearHeadingInterpolation(Math.toRadians(35), Math.toRadians(180))
        .build();

      Shoot3 = follower
        .pathBuilder()
        .addPath(
          new BezierLine(new Pose(14.000, 58.831), new Pose(47.620, 140.675))
        )
        .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(35))
        .build();
    }
  }

  public int autonomousPathUpdate() {
    switch (pathState) {
      case 0:
        follower.followPath(paths.Row1, true);
        setPathState(1);
        break;
      case 1:
        if (!follower.isBusy()) {
          setPathState(2);
        }
        break;
      case 2:
        follower.followPath(paths.Shoot1, true);
        setPathState(3);
        break;
      case 3:
        if (!follower.isBusy()) {
          setPathState(4);
        }
        break;
      case 4:
        follower.followPath(paths.Row2, true);
        setPathState(5);
        break;
      case 5:
        if (!follower.isBusy()) {
          setPathState(6);
        }
        break;
      case 6:
        follower.followPath(paths.Shoot2, true);
        setPathState(7);
        break;
      case 7:
        if (!follower.isBusy()) {
          setPathState(8);
        }
        break;
      case 8:
        follower.followPath(paths.Row3, true);
        setPathState(9);
        break;
      case 9:
        if (!follower.isBusy()) {
          setPathState(10);
        }
        break;
      case 10:
        follower.followPath(paths.Shoot3, true);
        setPathState(11);
        break;
      case 11:
        if (!follower.isBusy()) {
          setPathState(12);
        }
        break;
      case 12:
        requestOpModeStop();
        pathState = -1;
        break;
    }
    return pathState;
  }

  public void setPathState(int pState) {
    pathState = pState;
    pathTimer.reset();
  }
}
