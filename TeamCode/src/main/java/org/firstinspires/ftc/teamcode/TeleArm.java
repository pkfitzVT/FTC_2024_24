package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

// Import the Bumble class
import org.firstinspires.ftc.teamcode.Bumble;
import org.firstinspires.ftc.teamcode.Intake;
import org.firstinspires.ftc.teamcode.Arm;
import org.firstinspires.ftc.teamcode.Wrist;


/*
This class was created to integrate the new hardware class, Bumble,
with the teleOp methods.

 */



@TeleOp(name = "TeleArmV1", group = "Linear Opmode")
public class TeleArm extends LinearOpMode {
    // Declare OpMode members
    private Wrist Wrist = new Wrist();
    private Intake intake = new Intake();
    private Arm arm = new Arm();
    @Override
    public void runOpMode() {
        // Initialize the hardware variables
        Wrist.init(hardwareMap);
        intake.init(hardwareMap);
        arm.init(hardwareMap);

        // Send telemetry message to signify robot waiting;
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        // Wait for the game to start (driver presses PLAY)
        waitForStart();



        // Run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {

            //arm methods
            if (gamepad2.dpad_up) {
               arm.armClearBarrier();
               Wrist.foldOut();
            }
            if (gamepad2.dpad_right){
                arm.armCollect();
                Wrist.foldOut();

            }
            if (gamepad2.dpad_down) {
                arm.armScoreSampleInLow();

            }
            if (gamepad2.dpad_left) {
                arm.armAttachHangingHook();

            }
             //intake methods
            if (gamepad2.a) {
                intake.Collect();

            }
            else if (gamepad2.b) {
                intake.Deposit();

            }
            else{
                intake.intakeOff();

            }
            Wrist.holdPosition();
            // Display telemetry data
            // Enhanced telemetry for debugging
            telemetry.addData("Wrist Position", Wrist.wrist.getPosition());
            telemetry.addData("Current Position Command", Wrist.getCurrentPosition());
            telemetry.update();
        }
    }

}
