package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

// Import the Bumble class
import org.firstinspires.ftc.teamcode.Bumble;

/*
This class was created to integrate the new hardware class, Bumble,
with the teleOp methods.

 */



@TeleOp(name = "TeleArmV1", group = "Linear Opmode")
public class TeleArm extends LinearOpMode {
    // Declare OpMode members
    private Wrist Wrist = new Wrist();

    @Override
    public void runOpMode() {
        // Initialize the hardware variables
        Wrist.init(hardwareMap);

        // Send telemetry message to signify robot waiting;
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        // Wait for the game to start (driver presses PLAY)
        waitForStart();



        // Run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {

            if (gamepad2.dpad_up) {
                Wrist.foldIn();
            }
            if (gamepad2.dpad_down){
                Wrist.foldOut();
            }
        }
    }

}
