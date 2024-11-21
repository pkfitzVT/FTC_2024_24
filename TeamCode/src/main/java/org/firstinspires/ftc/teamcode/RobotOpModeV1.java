package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

/*
This class was created to integrate the new hardware class, Bumble,
with the teleOp methods.

 */



@TeleOp(name = "RobotOpModeV1", group = "Linear Opmode")
public class RobotOpModeV1 extends LinearOpMode {
    // Declare OpMode members
    private Bumble robot = new Bumble();

    @Override
    public void runOpMode() {
        // Initialize the hardware variables
        robot.init(hardwareMap);

        // Send telemetry message to signify robot waiting;
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        // Wait for the game to start (driver presses PLAY)
        waitForStart();


        double drivePower=.2;

        // Run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {

            if (gamepad1.dpad_up) {
                driveForward(drivePower);
            } else if (gamepad1.dpad_down){
                driveBackward(drivePower);
            } else if (gamepad1.dpad_left) {
                strafeLeft(drivePower);
            } else if (gamepad1.dpad_right){
                strafeRight(drivePower);
            }  else{
               allStop();
            }

        }
    }
    public void driveForward (double drivePower) {
        robot.leftFrontDrive.setPower(drivePower);
        robot.rightFrontDrive.setPower(drivePower);
        robot.leftBackDrive.setPower(drivePower);
        robot.rightBackDrive.setPower(drivePower);
    }

    public void driveBackward (double drivePower) {
        robot.leftFrontDrive.setPower(-drivePower);
        robot.rightFrontDrive.setPower(-drivePower);
        robot.leftBackDrive.setPower(-drivePower);
        robot.rightBackDrive.setPower(-drivePower);
    }


    public void strafeRight (double drivePower) {
        robot.leftFrontDrive.setPower(drivePower);
        robot.rightFrontDrive.setPower(-drivePower);
        robot.leftBackDrive.setPower(-drivePower);
        robot.rightBackDrive.setPower(drivePower);
    }

    public void strafeLeft (double drivePower) {
        robot.leftFrontDrive.setPower(-drivePower);
        robot.rightFrontDrive.setPower(drivePower);
        robot.leftBackDrive.setPower(drivePower);
        robot.rightBackDrive.setPower(-drivePower);
    }

    public void allStop() {
        robot.leftFrontDrive.setPower(0);
        robot.rightFrontDrive.setPower(0);
        robot.leftBackDrive.setPower(0);
        robot.rightBackDrive.setPower(0);
    }

}
