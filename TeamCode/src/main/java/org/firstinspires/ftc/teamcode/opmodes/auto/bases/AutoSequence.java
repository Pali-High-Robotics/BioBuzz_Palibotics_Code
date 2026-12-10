package org.firstinspires.ftc.teamcode.opmodes.auto.bases;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitUntil;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.commands.Commands;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

import org.firstinspires.ftc.teamcode.config.Robot;
import org.firstinspires.ftc.teamcode.config.lib.Direction;
import org.firstinspires.ftc.teamcode.config.lib.RobotConstants;

import java.util.ArrayList;
import java.util.List;

/**
 * Fluent builder for authoring autonomous routines in a single sequence.
 *
 * <p>All coordinates are passed through the supplied {@link PoseFactory}, so
 * alliance mirroring relative to {@code homeAlliance} is handled automatically.</p>
 */
public class AutoSequence {

    private final Robot robot;
    private final Follower follower;
    private final PoseFactory poseFactory;
    private final List<Command> commands = new ArrayList<>();

    private Pose startPose;
    private Pose currentPose;

    public AutoSequence(Robot robot, Follower follower, PoseFactory poseFactory) {
        this.robot = robot;
        this.follower = follower;
        this.poseFactory = poseFactory;
    }

    /**
     * Creates a field {@link Pose} using the routine's {@link PoseFactory} (mirrored if needed).
     */
    public Pose pose(double x, double y, double headingDeg) {
        return poseFactory.of(x, y, headingDeg);
    }

    /**
     * Sets the starting pose of the autonomous routine. Must be called before adding path segments.
     */
    public AutoSequence startAt(double x, double y, double headingDeg) {
        this.startPose = pose(x, y, headingDeg);
        this.currentPose = this.startPose;
        return this;
    }

    /**
     * Drives in a straight line from the current pose to {@code (x, y, headingDeg)} with linear heading interpolation.
     */
    public AutoSequence lineTo(double x, double y, double headingDeg) {
        Pose target = pose(x, y, headingDeg);
        Path path = Paths.line(requireCurrentPose(), target).linear(currentPose, target);
        return appendPath(path, target);
    }

    /**
     * Drives in a straight line from the current pose to {@code (x, y, headingDeg)} holding constant heading.
     */
    public AutoSequence lineToConstant(double x, double y, double headingDeg) {
        Pose target = pose(x, y, headingDeg);
        Path path = Paths.line(requireCurrentPose(), target).constant(target);
        return appendPath(path, target);
    }

    /**
     * Follows a quadratic Bezier curve from the current pose through {@code (cx, cy)} to {@code (x, y, headingDeg)}
     * with linear heading interpolation.
     */
    public AutoSequence curveTo(double cx, double cy, double x, double y, double headingDeg) {
        Pose ctrl = pose(cx, cy, 0);
        Pose target = pose(x, y, headingDeg);
        Path path = Paths.curve(requireCurrentPose(), ctrl, target).linear(currentPose, target);
        return appendPath(path, target);
    }

    /**
     * Follows a quadratic Bezier curve from the current pose through {@code (cx, cy)} to {@code (x, y, headingDeg)}
     * holding constant heading.
     */
    public AutoSequence curveToConstant(double cx, double cy, double x, double y, double headingDeg) {
        Pose ctrl = pose(cx, cy, 0);
        Pose target = pose(x, y, headingDeg);
        Path path = Paths.curve(requireCurrentPose(), ctrl, target).constant(target);
        return appendPath(path, target);
    }

    /**
     * Follows a cubic Bezier curve from the current pose through two control points to {@code (x, y, headingDeg)}
     * with linear heading interpolation.
     */
    public AutoSequence curveTo(double c1x, double c1y, double c2x, double c2y, double x, double y, double headingDeg) {
        Pose ctrl1 = pose(c1x, c1y, 0);
        Pose ctrl2 = pose(c2x, c2y, 0);
        Pose target = pose(x, y, headingDeg);
        Path path = Paths.curve(requireCurrentPose(), ctrl1, ctrl2, target).linear(currentPose, target);
        return appendPath(path, target);
    }

    /**
     * Follows a cubic Bezier curve from the current pose through two control points to {@code (x, y, headingDeg)}
     * holding constant heading.
     */
    public AutoSequence curveToConstant(double c1x, double c1y, double c2x, double c2y, double x, double y, double headingDeg) {
        Pose ctrl1 = pose(c1x, c1y, 0);
        Pose ctrl2 = pose(c2x, c2y, 0);
        Pose target = pose(x, y, headingDeg);
        Path path = Paths.curve(requireCurrentPose(), ctrl1, ctrl2, target).constant(target);
        return appendPath(path, target);
    }

    /**
     * Follows a cubic Bezier curve and runs {@code action} once path parametric completion reaches {@code triggerProgress}.
     */
    public AutoSequence curveToWithAction(
            double c1x, double c1y,
            double c2x, double c2y,
            double x, double y, double headingDeg,
            double triggerProgress,
            Runnable action
    ) {
        Pose ctrl1 = pose(c1x, c1y, 0);
        Pose ctrl2 = pose(c2x, c2y, 0);
        Pose target = pose(x, y, headingDeg);
        Path path = Paths.curve(requireCurrentPose(), ctrl1, ctrl2, target).linear(currentPose, target);
        commands.add(parallel(
                follow(follower, path),
                sequential(
                        waitUntil(() -> follower.parametricCompletion() >= triggerProgress),
                        instant(action)
                )
        ));
        currentPose = target;
        return this;
    }

    /**
     * Runs the 4-shot automated launch sequence at {@link RobotConstants#SHOOTER_TARGET_VELOCITY}.
     */
    public AutoSequence shoot4() {
        commands.add(robot.shooter.runLaunchSequence(RobotConstants.SHOOTER_TARGET_VELOCITY));
        return this;
    }

    /**
     * Runs the 1-shot automated launch sequence at {@link RobotConstants#SHOOTER_TARGET_VELOCITY}.
     */
    public AutoSequence shoot1() {
        commands.add(robot.shooter.runLaunchSequenceSS(RobotConstants.SHOOTER_TARGET_VELOCITY));
        return this;
    }

    /**
     * Sets the intake motor direction.
     */
    public AutoSequence intake(Direction direction) {
        return run(() -> robot.intake.runIntake(direction));
    }

    /**
     * Stops the intake motor.
     */
    public AutoSequence intakeStop() {
        return run(() -> robot.intake.runIntake(0));
    }

    /**
     * Sets the pollinator servo position.
     */
    public AutoSequence pollinator(boolean down) {
        return run(() -> robot.intake.setPollinator(down));
    }

    /**
     * Sets the blocker servo position.
     */
    public AutoSequence blocker(boolean up) {
        return run(() -> robot.intake.setBlocker(up));
    }

    /**
     * Waits for the specified duration in milliseconds.
     */
    public AutoSequence waitMs(double ms) {
        commands.add(Commands.waitMs(ms));
        return this;
    }

    /**
     * Runs an instant action.
     */
    public AutoSequence run(Runnable action) {
        commands.add(instant(action));
        return this;
    }

    /**
     * Appends an arbitrary IVY {@link Command} to the sequence.
     */
    public AutoSequence add(Command command) {
        commands.add(command);
        return this;
    }

    /**
     * Stops intake and shooter motors and resets servos to safe idle positions.
     */
    public AutoSequence stopAll() {
        return run(() -> {
            robot.intake.setPollinatorUp();
            robot.intake.runIntake(0);
            robot.intake.setBlocker(false);
            robot.shooter.runShooter(0);
            robot.shooter.flipDown();
        });
    }

    public Pose getStartPose() {
        if (startPose == null) {
            throw new IllegalStateException("AutoSequence.startAt(...) must be called before getStartPose().");
        }
        return startPose;
    }

    /**
     * Builds the sequential {@link Command} representing this routine.
     */
    public Command build() {
        return sequential(commands.toArray(new Command[0]));
    }

    private AutoSequence appendPath(Path path, Pose target) {
        commands.add(follow(follower, path));
        currentPose = target;
        return this;
    }

    private Pose requireCurrentPose() {
        if (currentPose == null) {
            throw new IllegalStateException("AutoSequence.startAt(...) must be called before adding path segments.");
        }
        return currentPose;
    }
}
