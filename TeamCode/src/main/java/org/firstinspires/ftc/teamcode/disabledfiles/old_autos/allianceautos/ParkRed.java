package org.firstinspires.ftc.teamcode.disabledfiles.old_autos.allianceautos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.config.lib.Alliance;
import org.firstinspires.ftc.teamcode.disabledfiles.old_autos.bases.ParkAuto;

/**
 * Autonomous parking routine for the Red Alliance.
 */
@Disabled
@Autonomous(name = "RedSimplePark", group = "Autonomous", preselectTeleOp = "Red")
public class ParkRed extends ParkAuto {

    public ParkRed() {
        super(Alliance.RED);
    }
}
