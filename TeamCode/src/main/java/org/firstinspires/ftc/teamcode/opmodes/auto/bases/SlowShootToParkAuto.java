package org.firstinspires.ftc.teamcode.opmodes.auto.bases;

import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.config.lib.Alliance;
import org.firstinspires.ftc.teamcode.config.lib.RobotConstants;

/**
 * One-file autonomous routine that waits 20s, fires 4x pollen from the launch position, then drives to park.
 * Coordinates are authored for {@link Alliance#RED} and automatically mirrored for {@link Alliance#BLUE}.
 */
public abstract class SlowShootToParkAuto extends BaseAutonomous {

    @Autonomous(name = "SlowShootToParkRed", group = "Autonomous", preselectTeleOp = "Red")
    public static class Red extends SlowShootToParkAuto {
        public Red() {
            super(Alliance.RED);
        }
    }

    @Autonomous(name = "SlowShootToParkBlue", group = "Autonomous", preselectTeleOp = "Blue")
    public static class Blue extends SlowShootToParkAuto {
        public Blue() {
            super(Alliance.BLUE);
        }
    }

    private AutoSequence auto;

    public SlowShootToParkAuto(Alliance alliance) {
        super(alliance, Alliance.RED);
    }

    @Override
    protected void buildPaths() {
        auto = sequence()
                .startAt(58.33, 129.83, 90)
                .waitMs(20000)
                .shoot4()
                .waitMs(RobotConstants.AUTO_POST_LAUNCH1_WAIT_MS)
                .curveToConstant(48.5193, 98.7847, 12.0104, 120.362, 90)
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
