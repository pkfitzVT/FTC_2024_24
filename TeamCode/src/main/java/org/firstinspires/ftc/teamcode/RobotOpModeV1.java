package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

// Import the Bumble class
import org.firstinspires.ftc.teamcode.Bumble;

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

        robot.driveForwardAuto(10);


        double drivePower=.2;

        robot.resetEncoders();

        // Run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {

            if (gamepad1.dpad_up) {
                robot.driveForward(drivePower);
            } else if (gamepad1.dpad_down){
                robot.driveBackward(drivePower);
            } else if (gamepad1.dpad_left) {
                robot.strafeLeft(drivePower);
            } else if (gamepad1.dpad_right) {
                robot.strafeRight(drivePower);
            } else if (gamepad1.right_bumper){
                robot.rotateRight(drivePower);
            } else if (gamepad1.left_bumper){
                robot.rotateLeft(drivePower);
            }  else{
                robot.allStop();
            }
            robot.displayMotorEncoders(telemetry);





        }
    }

}
