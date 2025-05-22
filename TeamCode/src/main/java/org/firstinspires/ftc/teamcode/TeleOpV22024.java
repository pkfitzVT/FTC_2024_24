package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

// Import the Bumble class
import org.firstinspires.ftc.teamcode.Bumble;
/*
This class was created to integrate the new hardware class, Bumble,
with the teleOp methods.
*/

@TeleOp(name = "TeleOp_2024_v3", group = "Linear Opmode")
public class TeleOpV22024 extends LinearOpMode {
    // Declare OpMode members

    private Bumble robot = new Bumble(telemetry);
    private Wrist Wrist = new Wrist();
    private Intake intake = new Intake();
    private Arm arm = new Arm();

    @Override
    public void runOpMode() {
        // Initialize the hardware variables
        robot.init(hardwareMap);
        Wrist.init(hardwareMap);
        intake.init(hardwareMap);
        arm.init(hardwareMap);


        // Send telemetry message to signify robot waiting;
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        // Wait for the game to start (driver presses PLAY)
        waitForStart();

        //Autonomous Commands Go Here

        //robot.driveForwardAuto(20);


        //robot.driveForwardAuto(48);



        double drivePower = -.3;


        robot.resetEncoders();      // clears any old STOP_AND_RESET
        robot.setRunWithoutEncoders();

        // Run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {
            //Drive Controls
            if (gamepad1.left_trigger>0){
                drivePower = -0.2;
            }
            else if (gamepad1.right_trigger>0){
                drivePower = -0.5;
            }
            else {
                drivePower = -.3;
            }
            if (gamepad1.dpad_up) {
                robot.driveForward(drivePower);
            } else if (gamepad1.dpad_down) {
                robot.driveBackward(drivePower);
            } else if (gamepad1.dpad_left) {
                robot.strafeLeft(drivePower);
            } else if (gamepad1.dpad_right) {
                robot.strafeRight(drivePower);
            } else if (gamepad1.right_bumper) {
                if(drivePower<0){
                    robot.rotateLeft(drivePower);
                }
                else {
                    robot.rotateRight(drivePower);
                }
            } else if (gamepad1.left_bumper) {
                if(drivePower<0){
                    robot.rotateRight(drivePower);
                }
                else {
                    robot.rotateLeft(drivePower);
                }
            } else {
                robot.allStop();
            }
            robot.displayMotorEncoders(telemetry);


            //Arm Controls
            //this caused logic problem and was replaced

            if (gamepad2.dpad_up) {
                arm.armClearBarrier();
            }
            if (gamepad2.dpad_right) {
                arm.armCollect();
            }
            if (gamepad2.dpad_down) {
                arm.armScoreSampleInLow();
            }
            if (gamepad2.dpad_left) {
                arm.armAttachHangingHook();
            }
            if (Math.abs(gamepad2.left_stick_y)>.20){
                arm.manArm(gamepad2.left_stick_y);
            }



            //intake methods
            if (gamepad2.left_bumper) {
                intake.Collect();

            }
            else if (gamepad2.right_bumper) {
                intake.Deposit();
            }
            else if (gamepad2.x){
                Wrist.foldIn();
            }
            else if (gamepad2.y){
                Wrist.foldOut();
            }
            else if (gamepad2.b){
                Wrist.foldRight();
            }
            else{
                intake.intakeOff();
            }
        }
    }
}

