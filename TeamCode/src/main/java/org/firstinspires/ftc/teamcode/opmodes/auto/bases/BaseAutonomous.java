package org.firstinspires.ftc.teamcode.opmodes.auto.bases;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.config.Robot;
import org.firstinspires.ftc.teamcode.config.lib.Alliance;
import org.firstinspires.ftc.teamcode.config.lib.PoseStorage;

/**
 * Abstract base class providing common infrastructure for any autonomous routine.
 * Handles hardware initialization, alliance-based pose factory mirroring, and the execution loop.
 */
public abstract class BaseAutonomous extends LinearOpMode {

    protected final Alliance alliance;
    protected final Alliance homeAlliance;
    protected final PoseFactory poseFactory;
    protected Robot robot;
    protected Follower follower;

    /**
     * Creates an autonomous base instance with an explicit home alliance.
     * Waypoints are authored for {@code homeAlliance}; if {@code alliance != homeAlliance},
     * all poses are mirrored 180 degrees around the field center (72, 72).
     *
     * @param alliance     Competition match alliance being run.
     * @param homeAlliance Alliance that the routine's coordinates were authored for.
     */
    public BaseAutonomous(Alliance alliance, Alliance homeAlliance) {
        this.alliance = alliance;
        this.homeAlliance = homeAlliance;
        this.poseFactory = createPoseFactory(alliance, homeAlliance);
    }

    /**
     * Creates an autonomous base instance assuming {@link Alliance#RED} as the home alliance.
     *
     * @param alliance Competition match alliance being run.
     */
    public BaseAutonomous(Alliance alliance) {
        this(alliance, Alliance.RED);
    }

    /**
     * Creates a {@link PoseFactory} that mirrors around (72, 72) when {@code alliance != homeAlliance}.
     */
    public static PoseFactory createPoseFactory(Alliance alliance, Alliance homeAlliance) {
        return (alliance != homeAlliance)
                ? PoseFactory.degrees().mirrorAroundPoint(72, 72)
                : PoseFactory.degrees();
    }

    /**
     * Creates a new {@link AutoSequence} bound to this routine's robot, follower, and mirrored {@link PoseFactory}.
     */
    protected AutoSequence sequence() {
        return new AutoSequence(robot, follower, poseFactory);
    }

    /**
     * Returns the starting pose of the robot on the field for this routine.
     *
     * @return Field starting pose.
     */
    protected abstract Pose getStartPose();

    /**
     * Initializes paths and waypoints before start.
     */
    protected abstract void buildPaths();

    /**
     * Constructs and returns the complete autonomous Command sequence to execute.
     *
     * @return Autonomous sequence command.
     */
    protected abstract Command getRoutine();

    @Override
    public void runOpMode() {
        Scheduler.reset();

        robot = new Robot(hardwareMap, alliance);
        follower = robot.chassis.getFollower();

        buildPaths();

        Pose startPose = getStartPose();
        follower.setPose(startPose);
        follower.update();

        robot.shooter.flipDown();
        robot.intake.initServos();

        while (opModeInInit()) {
            telemetry.addData("Status", "Initialized (%s)", alliance);
            telemetry.addData("Start X", "%.2f", startPose.x());
            telemetry.addData("Start Y", "%.2f", startPose.y());
            telemetry.addData("Start Heading", "%.1f deg", Math.toDegrees(startPose.heading()));
            telemetry.update();
        }

        schedule(getRoutine());

        while (opModeIsActive()) {
            robot.update();
            Scheduler.execute();

            telemetry.addData("Alliance", alliance);
            telemetry.addData("x", "%.2f", follower.pose().x());
            telemetry.addData("y", "%.2f", follower.pose().y());
            telemetry.addData("heading", "%.1f deg", Math.toDegrees(follower.pose().heading()));

            if (follower.currentPath() != null) {
                telemetry.addData("Distance remaining", "%.2f", follower.distanceToEndpoint());
                telemetry.addData("Path completion", "%.1f%%", follower.parametricCompletion() * 100.0);
                telemetry.addData("Path index", follower.pathIndex());
            }

            telemetry.update();
        }

        PoseStorage.save(follower.pose());
        Scheduler.reset();
    }
}
