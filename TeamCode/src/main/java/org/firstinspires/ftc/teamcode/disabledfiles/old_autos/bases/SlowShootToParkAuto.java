package org.firstinspires.ftc.teamcode.disabledfiles.old_autos.bases;

import org.firstinspires.ftc.teamcode.opmodes.auto.bases.BaseAutonomous;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

import org.firstinspires.ftc.teamcode.config.lib.Alliance;
import org.firstinspires.ftc.teamcode.config.lib.RobotConstants;

/**
 * Autonomous routine that fires 4x pollen from the launch position, then drives to park.
 */
public abstract class SlowShootToParkAuto extends BaseAutonomous {

    protected Pose start;
    protected Pose park;
    protected Pose parkControl1;
    protected Path launchtoParkPath;

    public SlowShootToParkAuto(Alliance alliance) {
        super(alliance);
    }

    @Override
    protected void buildPaths() {
        start = poseFactory.of(58.33, 129.83, 90);
        park = poseFactory.of(12.0104, 120.362, 90);
        parkControl1 = poseFactory.of(48.5193, 98.7847, 0);

        launchtoParkPath = Paths.curve(start, parkControl1, park).constant(park);
    }

    @Override
    protected Pose getStartPose() {
        return start;
    }

    @Override
    protected Command getRoutine() {
        return sequential(
                waitMs(20000),
                robot.shooter.runLaunchSequence(RobotConstants.SHOOTER_TARGET_VELOCITY),
                waitMs(RobotConstants.AUTO_POST_LAUNCH1_WAIT_MS),
                follow(follower, launchtoParkPath),
                instant(() -> {
                    robot.shooter.runShooter(0);
                    robot.shooter.flipDown();
                })
        );
    }
}
