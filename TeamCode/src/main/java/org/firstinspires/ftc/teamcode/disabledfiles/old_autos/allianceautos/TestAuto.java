package org.firstinspires.ftc.teamcode.disabledfiles.old_autos.allianceautos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.config.lib.Alliance;
import org.firstinspires.ftc.teamcode.disabledfiles.old_autos.bases.smalltestAuto;

/**
 * Autonomous parking routine for the Blue Alliance.
 */
@Disabled
@Autonomous(name = "BlueSimpleTest", group = "Autonomous", preselectTeleOp = "Red")
public class TestAuto extends smalltestAuto {

    public TestAuto() {
        super(Alliance.RED);
    }
}