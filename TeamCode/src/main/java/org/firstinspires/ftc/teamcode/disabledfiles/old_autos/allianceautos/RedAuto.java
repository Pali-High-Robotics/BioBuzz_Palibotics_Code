package org.firstinspires.ftc.teamcode.disabledfiles.old_autos.allianceautos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.config.lib.Alliance;
import org.firstinspires.ftc.teamcode.disabledfiles.old_autos.bases.FlowerAuto;

/**
 * Autonomous routine for the Red Alliance that executes the full flower cycle and parks.
 */
@Disabled
@Autonomous(name = "RedFlowerAuto", group = "Autonomous", preselectTeleOp = "Red")
public class RedAuto extends FlowerAuto {

    public RedAuto() {
        super(Alliance.RED);
    }
}
