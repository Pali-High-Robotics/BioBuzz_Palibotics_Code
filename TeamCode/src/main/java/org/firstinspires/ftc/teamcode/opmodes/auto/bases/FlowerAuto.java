package org.firstinspires.ftc.teamcode.opmodes.auto.bases;

import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.config.lib.Alliance;
import org.firstinspires.ftc.teamcode.config.lib.Direction;
import org.firstinspires.ftc.teamcode.config.lib.RobotConstants;

/**
 * One-file autonomous routine for the 4x launch, ground intake, launch 2, flower intake, launch 3, and park.
 * Coordinates are authored for {@link Alliance#RED} and automatically mirrored for {@link Alliance#BLUE}.
 */
public abstract class FlowerAuto extends BaseAutonomous {

    @Autonomous(name = "RedFlowerAuto", group = "Autonomous", preselectTeleOp = "Red")
    public static class Red extends FlowerAuto {
        public Red() {
            super(Alliance.RED);
        }
    }

    @Autonomous(name = "BlueFlowerAuto", group = "Autonomous", preselectTeleOp = "Blue")
    public static class Blue extends FlowerAuto {
        public Blue() {
            super(Alliance.BLUE);
        }
    }

    private AutoSequence auto;

    public FlowerAuto(Alliance alliance) {
        super(alliance, Alliance.RED);
    }

    @Override
    protected void buildPaths() {
        auto = sequence()
                .startAt(58.75, 10.75, 270)
                .shoot4()
                .waitMs(RobotConstants.AUTO_POST_LAUNCH1_WAIT_MS)

                .curveToWithAction(
                        43.75, 34.75,
                        4.75, 31.75,
                        9.75, 10.75, 270,
                        0.75,
                        () -> {
                            robot.intake.setBlocker(true);
                            robot.intake.runIntake(Direction.FORWARDS);
                        }
                )
                .waitMs(RobotConstants.AUTO_INTAKE_DWELL_MS)

                .intakeStop()
                .blocker(false)
                .curveTo(27.75, 26.75, 23.75, 131.75, 59.75, 122.75, 90)
                .lineToConstant(59.75, 131.75, 90)
                .shoot4()

                .pollinator(true)
                .intake(Direction.FORWARDS)
                .blocker(true)
                .curveToConstant(52.75, 112.75, 46.75, 127.75, 90)
                .waitMs(RobotConstants.AUTO_FLOWER_INTAKE_DWELL_MS)

                .pollinator(false)
                .intakeStop()
                .blocker(false)
                .curveToConstant(52.75, 112.75, 59.75, 131.75, 90)
                .shoot4()

                .curveToConstant(40.75, 94.75, 10.75, 94.75, 90)
                .stopAll();
    }

    @Override
    protected Pose getStartPose() {
        return auto.getStartPose();
    }

    @Override
    protected Command getRoutine() {
        return auto.build();
    }
}
