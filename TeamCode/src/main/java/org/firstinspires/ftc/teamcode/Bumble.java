package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

/*
This class was created to help simplify the code for the robot.
All of the hardware mapping is done in this class.
 */


public class Bumble {
    public DcMotor leftFrontDrive = null;
    public DcMotor leftBackDrive = null;
    public DcMotor rightFrontDrive = null;
    public DcMotor rightBackDrive = null;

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


}
