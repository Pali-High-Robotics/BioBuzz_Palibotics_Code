package org.firstinspires.ftc.teamcode.opmodes.auto.bases;

import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.config.lib.Alliance;

/**
 * One-file autonomous routine that drives directly from the start position to park.
 * Coordinates are authored for {@link Alliance#RED} and automatically mirrored for {@link Alliance#BLUE}.
 */
public abstract class ParkAuto extends BaseAutonomous {

    @Autonomous(name = "RedSimplePark", group = "Autonomous", preselectTeleOp = "Red")
    public static class Red extends ParkAuto {
        public Red() {
            super(Alliance.RED);
        }
    }

    @Autonomous(name = "BlueSimplePark", group = "Autonomous", preselectTeleOp = "Blue")
    public static class Blue extends ParkAuto {
        public Blue() {
            super(Alliance.BLUE);
        }
    }

    private AutoSequence auto;

    public ParkAuto(Alliance alliance) {
        super(alliance, Alliance.RED);
    }

    @Override
    protected void buildPaths() {
        auto = sequence()
                .startAt(9.75, 131.75, 270)
                .lineTo(13.75, 117.75, 270)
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
