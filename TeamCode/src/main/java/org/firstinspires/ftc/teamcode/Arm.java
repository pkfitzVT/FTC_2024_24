package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;


public class Arm {
    public DcMotor  armMotor    = null; //the arm motor

    final double ARM_TICKS_PER_DEGREE =
            28 // number of encoder ticks per rotation of the bare motor
                    * 250047.0 / 4913.0 // This is the exact gear ratio of the 50.9:1 Yellow Jacket gearbox
                    * 100.0 / 20.0 // This is the external gear reduction, a 20T pinion gear that drives a 100T hub-mount gear
                    * 1/360.0; // we want ticks per degree, not per rotation

    final double ARM_COLLAPSED_INTO_ROBOT  = 0;
    final double ARM_COLLECT               = 260 * ARM_TICKS_PER_DEGREE;
    //255 was too little
    //Initial value
    //final double ARM_COLLECT               = 250 * ARM_TICKS_PER_DEGREE;
    final double ARM_CLEAR_BARRIER         = 230 * ARM_TICKS_PER_DEGREE;
    final double ARM_SCORE_SPECIMEN        = 160 * ARM_TICKS_PER_DEGREE;
    final double ARM_SCORE_SAMPLE_IN_LOW   = 160 * ARM_TICKS_PER_DEGREE;
    final double ARM_ATTACH_HANGING_HOOK   = 120 * ARM_TICKS_PER_DEGREE;
    final double ARM_WINCH_ROBOT           = 15  * ARM_TICKS_PER_DEGREE;
      private static final double INCREMENT = 5; // Amount to move per joystick input
    HardwareMap hwMap = null;
    final double FUDGE_FACTOR = 15 * ARM_TICKS_PER_DEGREE;

    /* Variables that are used to set the arm to a specific position */
    int armPosition = (int) ARM_COLLAPSED_INTO_ROBOT;
    double armPositionFudgeFactor;

   public Arm(){
   }

    public void init(HardwareMap ahwMap) {
        hwMap = ahwMap;
        armMotor   = hwMap.get(DcMotor.class, "arm"); //the arm motor
        armMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        /*This sets the maximum current that the
        control hub will apply to the arm before throwing a flag */
        ((DcMotorEx) armMotor).setCurrentAlert(5,CurrentUnit.AMPS);
        armMotor.setTargetPosition(0);
        armMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        armMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
    }

    public void armCollect(){

        armPosition = (int) ARM_COLLECT;
        armRun(armPosition);
    }
    public void armClearBarrier(){
        armPosition = (int) ARM_CLEAR_BARRIER;
        armRun(armPosition);
    }
    public void armScoreSpecimen(){
       armPosition = (int) ARM_SCORE_SPECIMEN;
       armRun(armPosition);
    }
    public void armScoreSampleInLow(){
        armPosition = (int) ARM_SCORE_SAMPLE_IN_LOW;
        armRun(armPosition);
    }
    public void armAttachHangingHook(){
        armPosition = (int) ARM_ATTACH_HANGING_HOOK;
        armRun(armPosition);
    }
    public void armWinchRobot(){
        armPosition = (int) ARM_WINCH_ROBOT;
        armRun(armPosition);
    }
    public void armRun(int Target){
        armMotor.setTargetPosition(Target);
        ((DcMotorEx) armMotor).setVelocity(2100);
        armMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
    }


    public void manArm(double joystickValue) {
        if (joystickValue < 0) { // Move arm forward
            armPosition += (int)(INCREMENT);
        } else if (joystickValue > 0) {
            // Move arm backward
            armPosition -= (int) (INCREMENT);
        }
        //clamp
        armPosition = (int)(Math.max(0, Math.min(ARM_COLLECT, armPosition)));
        armRun(armPosition);
    }



}
