package org.firstinspires.ftc.teamcode.opmodes.auto.allianceautos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.config.lib.Alliance;
import org.firstinspires.ftc.teamcode.opmodes.auto.bases.ShootToParkAuto;

/**
 * Autonomous routine for the Red Alliance that shoots pre-loaded pollen and parks.
 */
@Autonomous(name = "ShootandParkRed", group = "Autonomous", preselectTeleOp = "Red")
public class ShootToParkRed extends ShootToParkAuto {

    public ShootToParkRed() {
        super(Alliance.RED);
    }
}
