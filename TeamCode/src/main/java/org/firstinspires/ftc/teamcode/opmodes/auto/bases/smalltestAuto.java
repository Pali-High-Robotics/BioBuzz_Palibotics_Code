package org.firstinspires.ftc.teamcode.opmodes.auto.bases;

import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.config.lib.Alliance;

/**
 * One-file autonomous routine for simple point-to-point testing.
 * Coordinates are authored for {@link Alliance#RED} and automatically mirrored for {@link Alliance#BLUE}.
 */
public abstract class smalltestAuto extends BaseAutonomous {

    @Autonomous(name = "RedSimpleTest", group = "Autonomous", preselectTeleOp = "Red")
    public static class Red extends smalltestAuto {
        public Red() {
            super(Alliance.RED);
        }
    }

    @Autonomous(name = "BlueSimpleTest", group = "Autonomous", preselectTeleOp = "Blue")
    public static class Blue extends smalltestAuto {
        public Blue() {
            super(Alliance.BLUE);
        }
    }

    private AutoSequence auto;

    public smalltestAuto(Alliance alliance) {
        super(alliance, Alliance.RED);
    }

    @Override
    protected void buildPaths() {
        auto = sequence()
                .startAt(131.75, 131.75, 270)
                .lineTo(81.91, 129.83, 90)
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
