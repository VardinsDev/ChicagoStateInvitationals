package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Gamepad;
import org.firstinspires.ftc.robotcore.external.Telemetry;


/**
 * Usage Example
 * TelemetryMenu menu = new TelemetryMenu(this, gamepad1); //ONLY DO THIS ONCE
 * String[] rowsOptions = {"1", "2", "3"}; Make a variable for the options
 * menu.setMenu("Rows", rowsOptions); Provide the title of the question and the options
 * int rows = menu.run(); Gets the index of the option chosen
 */
public class TelemetryMenu {

    private final LinearOpMode opMode;
    private final Telemetry telemetry;
    private final Gamepad gamepad;

    private String title;
    private String[] options;
    private int selectedIndex;

    // Edge-detection flags
    private boolean lastDpadUp;
    private boolean lastDpadDown;
    private boolean lastAButton;

    public TelemetryMenu(LinearOpMode opMode, Gamepad gamepad) {
        this.opMode   = opMode;
        this.telemetry = opMode.telemetry;
        this.gamepad  = gamepad;
    }

    public void setMenu(String title, String[] options) {
        this.title        = title;
        this.options      = options;
        this.selectedIndex = 0;
        this.lastDpadUp   = false;
        this.lastDpadDown = false;
        this.lastAButton  = false;
    }

    public int run() {
        while (!opMode.isStarted() && !opMode.isStopRequested()) {

            if (gamepad.dpad_up && !lastDpadUp) {
                selectedIndex--;
                if (selectedIndex < 0) selectedIndex = options.length - 1;
            }
            lastDpadUp = gamepad.dpad_up;

            if (gamepad.dpad_down && !lastDpadDown) {
                selectedIndex++;
                if (selectedIndex >= options.length) selectedIndex = 0;
            }
            lastDpadDown = gamepad.dpad_down;

            if (gamepad.a && !lastAButton) {
                telemetry.addData("Confirmed", options[selectedIndex]);
                telemetry.update();
                opMode.sleep(300);
                return selectedIndex;
            }
            lastAButton = gamepad.a;

            // Draw menu
            telemetry.addLine("=== " + title + " ===");
            telemetry.addLine("D-Pad UP/DOWN  |  A to confirm");
            telemetry.addLine("");
            for (int i = 0; i < options.length; i++) {
                if (i == selectedIndex) {
                    telemetry.addLine("  --> " + options[i] + " <--");
                } else {
                    telemetry.addLine("      " + options[i]);
                }
            }
            telemetry.update();
        }

        return selectedIndex;
    }

    public String getSelectedOption() {
        return options[selectedIndex];
    }
}