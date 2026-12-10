package org.firstinspires.ftc.teamcode.config.subsystems;

import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import static com.pedropathing.ivy.pedro.PedroCommands.hold;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.CommandBuilder;
import com.pedropathing.ivy.commands.Commands;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.CompoundPath;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.config.lib.Alliance;
import org.firstinspires.ftc.teamcode.config.lib.LaunchArc;
import org.firstinspires.ftc.teamcode.config.lib.RobotConstants;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

/**
 * Subsystem controlling the robot chassis via the PedroPathing follower.
 * Supports teleoperated driving (robot-centric or field-centric) and autonomous movement.
 */
public class Chassis {
    public static final double STICK_DEADBAND = 0.15;
    private final Follower follower;
    private final Alliance alliance;
    private boolean fieldCentric = true;
    private Pose snapTarget = null;

    public Chassis(HardwareMap hardwareMap, Alliance alliance, Pose startPos) {
        this.follower = Constants.create(hardwareMap);
        this.follower.setPose(startPos);
        this.follower.update();
        this.alliance = alliance;
    }

    /**
     * Updates follower localization and path calculations. Call once per loop.
     */
    public void update() {
        follower.update();
    }

    /**
     * Manual drive using gamepad sticks (Left Y: drive, Left X: strafe, Right X: turn).
     * If an auto-align snap target is active, driver stick movement cancels the snap
     * and resumes manual control.
     */
    public void drive(Gamepad gamepad) {
        boolean stickMoved = Math.hypot(gamepad.left_stick_x, gamepad.left_stick_y) > STICK_DEADBAND
                || Math.abs(gamepad.right_stick_x) > STICK_DEADBAND;

        if (snapTarget != null) {
            if (stickMoved) {
                cancelSnap();
            } else {
                return;
            }
        }

        double drive = -gamepad.left_stick_y * RobotConstants.DRIVE_SPEED;
        double strafe = -gamepad.left_stick_x * RobotConstants.STRAFE_SPEED;
        double turnMultiplier = isSlowTurn(gamepad) ? RobotConstants.SLOW_TURN_FACTOR : 1.0;
        double turn = -gamepad.right_stick_x * RobotConstants.TURN_SPEED * turnMultiplier;

        DrivePowers powers = new DrivePowers(drive, strafe, turn);

        if (fieldCentric) {
            powers = ManualDrive.fieldCentric(powers, getPose().heading());
        }

        follower.manual(powers);
    }

    /**
     * Returns true if any D-pad button is held down to enable half-speed rotation.
     */
    public boolean isSlowTurn(Gamepad gamepad) {
        return gamepad.dpad_up || gamepad.dpad_down || gamepad.dpad_left || gamepad.dpad_right;
    }

    /**
     * Returns the current estimated robot pose (x, y, heading) from the follower.
     */
    public Pose getPose() {
        return follower.pose();
    }

    public Follower getFollower() {
        return follower;
    }

    public Alliance getAlliance() {
        return alliance;
    }

    public void toggleFieldCentric() {
        fieldCentric = !fieldCentric;
    }

    public void setFieldCentric(boolean fieldCentric) {
        this.fieldCentric = fieldCentric;
    }

    public boolean getIsFieldCentric() {
        return fieldCentric;
    }

    /**
     * Commands the robot to move to and hold a target shooting pose using PedroPathing.
     *
     * @param target Target pose to align with and hold.
     */
    public void snapToPose(Pose target) {
        this.snapTarget = target;
        follower.hold(target);
    }

    /**
     * Cancels active snap-to-pose alignment.
     */
    public void cancelSnap() {
        this.snapTarget = null;
    }

    /**
     * Returns whether the chassis is currently auto-aligning to a snap target.
     */
    public boolean isSnapping() {
        return snapTarget != null;
    }

    /**
     * Returns the active snap target pose, or null if not snapping.
     */
    public Pose getSnapTarget() {
        return snapTarget;
    }

    /**
     * Finds the closest valid shooting pose along the launch arcs for the given alliance within maxDistance.
     *
     * @param alliance    RED or BLUE alliance.
     * @param maxDistance Maximum capture distance in inches from the arc.
     * @return The closest {@link Pose} on an alliance launch arc within range, or null if none qualify.
     */
    public Pose findClosestAlliancePose(Alliance alliance, double maxDistance) {
        return findClosestArcPose(
                getPose(),
                RobotConstants.getLaunchArcs(alliance),
                RobotConstants.LAUNCH_ARC_SPAN_DEGREES,
                maxDistance
        );
    }

    /**
     * Projects {@code current} onto each candidate {@link LaunchArc} and returns the closest pose
     * within {@code maxDistance}, or {@code null} if none are within range.
     */
    public static Pose findClosestArcPose(Pose current, LaunchArc[] arcs, double arcSpanDegrees, double maxDistance) {
        Pose closest = null;
        double minDistance = Double.MAX_VALUE;

        for (LaunchArc arc : arcs) {
            Pose candidate = arc.closestPoseOnArc(current, arcSpanDegrees);
            double dist = current.distance(candidate);
            if (dist <= maxDistance && dist < minDistance) {
                minDistance = dist;
                closest = candidate;
            }
        }
        return closest;
    }

    /**
     * Default teleop driving command running continuously from gamepad inputs.
     */
    public CommandBuilder driveCommand(Gamepad gamepad) {
        return Commands.infinite(() -> drive(gamepad))
                .requiring(this);
    }

    /**
     * Command to hold the robot at a specific target field pose.
     *
     * @param pose Target field pose to hold.
     */
    public Command holdPosCommand(Pose pose) {
        return hold(follower, pose)
                .requiring(this);
    }

    /**
     * Command to hold the robot at its current position.
     */
    public Command holdPosCommand() {
        return hold(follower)
                .requiring(this);
    }

    /**
     * Command to turn and hold at a target heading angle at the current (x, y) position.
     *
     * @param degrees Target heading angle in degrees.
     */
    public Command turnToCommand(double degrees) {
        return hold(follower, new Pose(getPose().x(), getPose().y(), degrees))
                .requiring(this);
    }

    /**
     * Command to follow a specified compound path using PedroPathing.
     *
     * @param path The path sequence to execute.
     */
    public Command followPathCommand(CompoundPath path) {
        return follow(follower, path)
                .requiring(this);
    }
}
