/* ============================================================= *
 *                 Turtle Tracer — Auto-Generated                *
 *                                                               *
 *  Version: 2.2.0.                                              *
 *  Copyright (c) 2026 Matthew Allen                             *
 *                                                               *
 *  THIS FILE IS AUTO-GENERATED — DO NOT EDIT MANUALLY.          *
 *  Changes will be overwritten when regenerated.                *
 * ============================================================= */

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
