package org.firstinspires.ftc.teamcode.opmodes.auto.allianceautos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.config.lib.Alliance;
import org.firstinspires.ftc.teamcode.opmodes.auto.bases.smalltestAuto;

/**
 * Autonomous parking routine for the Blue Alliance.
 */
@Autonomous(name = "BlueSimpleTest", group = "Autonomous", preselectTeleOp = "Red")
public class TestAuto extends smalltestAuto {

    public TestAuto() {
        super(Alliance.RED);
    }
}