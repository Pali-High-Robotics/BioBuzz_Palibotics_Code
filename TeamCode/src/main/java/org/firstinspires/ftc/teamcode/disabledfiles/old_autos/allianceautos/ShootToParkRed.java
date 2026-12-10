package org.firstinspires.ftc.teamcode.disabledfiles.old_autos.allianceautos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.config.lib.Alliance;
import org.firstinspires.ftc.teamcode.disabledfiles.old_autos.bases.ShootToParkAuto;

/**
 * Autonomous routine for the Red Alliance that shoots pre-loaded pollen and parks.
 */
@Disabled
@Autonomous(name = "ShootandParkRed", group = "Autonomous", preselectTeleOp = "Red")
public class ShootToParkRed extends ShootToParkAuto {

    public ShootToParkRed() {
        super(Alliance.RED);
    }
}
