package org.firstinspires.ftc.teamcode.disabledfiles.old_autos.allianceautos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.config.lib.Alliance;
import org.firstinspires.ftc.teamcode.disabledfiles.old_autos.bases.ShootToParkAuto;

/**
 * Autonomous routine for the Blue Alliance that shoots pre-loaded pollen and parks.
 */
@Disabled
@Autonomous(name = "ShootAndParkBlue", group = "Autonomous", preselectTeleOp = "Blue")
public class ShootToParkBlue extends ShootToParkAuto {

    public ShootToParkBlue() {
        super(Alliance.BLUE);
    }
}
