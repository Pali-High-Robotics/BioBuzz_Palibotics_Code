package org.firstinspires.ftc.teamcode.disabledfiles.old_autos.allianceautos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.config.lib.Alliance;
import org.firstinspires.ftc.teamcode.disabledfiles.old_autos.bases.ParkAuto;

/**
 * Autonomous parking routine for the Blue Alliance.
 */
@Disabled
@Autonomous(name = "BlueSimplePark", group = "Autonomous", preselectTeleOp = "Blue")
public class ParkBlue extends ParkAuto {

    public ParkBlue() {
        super(Alliance.BLUE);
    }
}
