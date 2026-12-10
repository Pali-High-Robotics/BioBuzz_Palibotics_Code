package org.firstinspires.ftc.teamcode.opmodes.auto.bases;

import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.config.lib.Alliance;
import org.firstinspires.ftc.teamcode.config.lib.RobotConstants;

/**
 * One-file autonomous routine that fires 4x pollen from the launch position, then drives to park.
 * Coordinates are authored for {@link Alliance#RED} and automatically mirrored for {@link Alliance#BLUE}.
 */
public abstract class ShootToParkAuto extends BaseAutonomous {

    @Autonomous(name = "ShootandParkRed", group = "Autonomous", preselectTeleOp = "Red")
    public static class Red extends ShootToParkAuto {
        public Red() {
            super(Alliance.RED);
        }
    }

    @Autonomous(name = "ShootAndParkBlue", group = "Autonomous", preselectTeleOp = "Blue")
    public static class Blue extends ShootToParkAuto {
        public Blue() {
            super(Alliance.BLUE);
        }
    }

    private AutoSequence auto;

    public ShootToParkAuto(Alliance alliance) {
        super(alliance, Alliance.RED);
    }

    @Override
    protected void buildPaths() {
        auto = sequence()
                .startAt(58.75, 8.00, 270)
                .shoot4()
                .waitMs(RobotConstants.AUTO_POST_LAUNCH1_WAIT_MS)
                .curveTo(14.75, 40.75, 12.75, 94.75, 270)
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
