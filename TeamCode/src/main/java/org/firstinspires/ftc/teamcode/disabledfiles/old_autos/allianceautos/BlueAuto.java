package org.firstinspires.ftc.teamcode.disabledfiles.old_autos.allianceautos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.config.lib.Alliance;
import org.firstinspires.ftc.teamcode.disabledfiles.old_autos.bases.FlowerAuto;

/**
 * Autonomous routine for the Blue Alliance that executes the full flower cycle and parks.
 */
@Disabled
@Autonomous(name = "BlueFlowerAuto", group = "Autonomous", preselectTeleOp = "Blue")
public class BlueAuto extends FlowerAuto {

    public BlueAuto() {
        super(Alliance.BLUE);
    }
}
