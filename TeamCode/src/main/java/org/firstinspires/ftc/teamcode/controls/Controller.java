package org.firstinspires.ftc.teamcode.controls;


import com.bylazar.gamepad.Gamepad;
import org.firstinspires.ftc.teamcode.utils.ToggleButton;

/**
 * This Is An Abstraction Build Upon Controller Meant To Be Used Instead Of Directly Looking at Game Pads**/
public class Controller {

    private final Gamepad gamepad;
    public Controller(Gamepad gamepad1) {
        this.gamepad = gamepad1;

        // Toggle Button Registration
    }

    //updates all special controls such as toggle buttons and the such
    public void updateAllControls() {

    }

}
