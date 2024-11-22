package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

/*
This class was created to help simplify the code for the robot.
All of the hardware mapping is done in this class.
 */


public class Bumble {
    private DcMotor leftFrontDrive = null;
    private DcMotor leftBackDrive = null;
    private DcMotor rightFrontDrive = null;
    private DcMotor rightBackDrive = null;

    HardwareMap hwMap = null;
   // Constructor
    public Bumble() {
    }
    // Initialize standard Hardware interfaces
    public void init(HardwareMap ahwMap) {
        hwMap = ahwMap;

        leftFrontDrive = hwMap.get(DcMotor.class, "left_front_drive");
        leftBackDrive = hwMap.get(DcMotor.class, "left_back_drive");
        rightFrontDrive = hwMap.get(DcMotor.class, "right_front_drive");
        rightBackDrive = hwMap.get(DcMotor.class, "right_back_drive");

        leftFrontDrive.setDirection(DcMotor.Direction.REVERSE);
        leftBackDrive.setDirection(DcMotor.Direction.REVERSE);
        rightFrontDrive.setDirection(DcMotor.Direction.FORWARD);
        rightBackDrive.setDirection(DcMotor.Direction.FORWARD);
  }
    public void driveForward (double drivePower) {
        leftFrontDrive.setPower(drivePower);
        rightFrontDrive.setPower(drivePower);
        leftBackDrive.setPower(drivePower);
        rightBackDrive.setPower(drivePower);
    }

    public void driveBackward (double drivePower) {
        leftFrontDrive.setPower(-drivePower);
        rightFrontDrive.setPower(-drivePower);
        leftBackDrive.setPower(-drivePower);
        rightBackDrive.setPower(-drivePower);
    }


    public void strafeRight (double drivePower) {
        leftFrontDrive.setPower(drivePower);
        rightFrontDrive.setPower(-drivePower);
        leftBackDrive.setPower(-drivePower);
        rightBackDrive.setPower(drivePower);
    }

    public void strafeLeft (double drivePower) {
        leftFrontDrive.setPower(-drivePower);
        rightFrontDrive.setPower(drivePower);
        leftBackDrive.setPower(drivePower);
        rightBackDrive.setPower(-drivePower);
    }

    public void rotateRight (double drivePower) {
        leftFrontDrive.setPower(drivePower);
        rightFrontDrive.setPower(-drivePower);
        leftBackDrive.setPower(drivePower);
        rightBackDrive.setPower(-drivePower);
    }

    public void rotateLeft (double drivePower) {
        leftFrontDrive.setPower(-drivePower);
        rightFrontDrive.setPower(drivePower);
        leftBackDrive.setPower(-drivePower);
        rightBackDrive.setPower(drivePower);
    }
    public void allStop() {
        leftFrontDrive.setPower(0);
        rightFrontDrive.setPower(0);
        leftBackDrive.setPower(0);
        rightBackDrive.setPower(0);
    }


    // Method to display motor encoder values
    public void displayMotorEncoders(Telemetry telemetry) {
        telemetry.addData("Left Front Encoder", leftFrontDrive.getCurrentPosition());
        telemetry.addData("Left Back Encoder", leftBackDrive.getCurrentPosition());
        telemetry.addData("Right Front Encoder", rightFrontDrive.getCurrentPosition());
        telemetry.addData("Right Back Encoder", rightBackDrive.getCurrentPosition());
        telemetry.update();
    }


    public void resetEncoders() {
        leftFrontDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftBackDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightFrontDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightBackDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        // After resetting, set the motors to RUN_WITHOUT_ENCODER mode
        leftFrontDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        leftBackDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightFrontDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightBackDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }
    public void setRunEncoders(){
        leftFrontDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        leftBackDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightFrontDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightBackDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

    }

    //autonomous methods
    public void driveForwardAuto(int target){

        // Calculate the target encoder clicks
        int targetClicks = (int) (target * 42.1);
        while(averageMotorEncoders()<targetClicks){
            driveForward(.2);
        }

    }



    public int averageMotorEncoders() {
        int leftFrontPosition = leftFrontDrive.getCurrentPosition();
        int leftBackPosition = leftBackDrive.getCurrentPosition();
        int rightFrontPosition = rightFrontDrive.getCurrentPosition();
        int rightBackPosition = rightBackDrive.getCurrentPosition();
        int averagePosition = (leftFrontPosition + leftBackPosition + rightFrontPosition + rightBackPosition) / 4;
        return averagePosition;
    }

}
