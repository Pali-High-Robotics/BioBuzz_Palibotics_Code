package org.firstinspires.ftc.teamcode.opmodes.auto.bases;

import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.config.lib.Alliance;
import org.firstinspires.ftc.teamcode.config.lib.Direction;
import org.firstinspires.ftc.teamcode.config.lib.RobotConstants;

/**
 * Copy-paste template for creating a one-file autonomous routine.
 *
 * <p>How to use:</p>
 * <ol>
 *   <li>Duplicate this file and rename the class (e.g., {@code MyNewAuto}).</li>
 *   <li>Remove {@code @Disabled} and set unique {@code @Autonomous(name = ...)} values.</li>
 *   <li>Set {@code homeAlliance} in the constructor ({@link Alliance#RED} or {@link Alliance#BLUE}).
 *       The opposite alliance automatically mirrors all poses 180 deg around (72, 72).</li>
 *   <li>Author your coordinates and subsystem actions inside {@link #buildPaths()}.</li>
 * </ol>
 */
public abstract class TemplateCustomAuto extends BaseAutonomous {

    @Disabled
    @Autonomous(name = "TemplateCustomRed", group = "Autonomous", preselectTeleOp = "Red")
    public static class Red extends TemplateCustomAuto {
        public Red() {
            super(Alliance.RED);
        }
    }

    @Disabled
    @Autonomous(name = "TemplateCustomBlue", group = "Autonomous", preselectTeleOp = "Blue")
    public static class Blue extends TemplateCustomAuto {
        public Blue() {
            super(Alliance.BLUE);
        }
    }

    private AutoSequence auto;

    public TemplateCustomAuto(Alliance alliance) {
        // Set the alliance these coordinates were written for (RED or BLUE).
        super(alliance, Alliance.RED);
    }

    @Override
    protected void buildPaths() {
        auto = sequence()
                // 1. Starting pose (x, y, headingDeg)
                .startAt(58.75, 10.75, 270)

                // 2. Fire 4 pre-loaded shots, then wait briefly
                .shoot4()
                .waitMs(RobotConstants.AUTO_POST_LAUNCH1_WAIT_MS)

                // 3. Drive a cubic curve while turning on intake + blocker at 75% path completion
                .curveToWithAction(
                        43.75, 34.75,   // control point 1
                        4.75, 31.75,    // control point 2
                        9.75, 10.75,    // target x, y
                        270,            // target heading (deg)
                        0.75,           // trigger action at 75% progress
                        () -> {
                            robot.intake.setBlocker(true);
                            robot.intake.runIntake(Direction.FORWARDS);
                        }
                )
                .waitMs(RobotConstants.AUTO_INTAKE_DWELL_MS)

                // 4. Stop intake and close blocker, then drive a straight line to shoot pose
                .intakeStop()
                .blocker(false)
                .lineTo(58.33, 11.66, 270)

                // 5. Fire a single shot (or use .shoot4() for 4 shots)
                .shoot1()

                // 6. Example: lower pollinator and intake along a quadratic curve, then raise it
                .pollinator(true)
                .intake(Direction.FORWARDS)
                .curveToConstant(40.0, 20.0, 24.0, 24.0, 270)
                .pollinator(false)
                .intakeStop()

                // 7. Park with constant heading and safely shut down all subsystems
                .lineToConstant(12.75, 94.75, 270)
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
