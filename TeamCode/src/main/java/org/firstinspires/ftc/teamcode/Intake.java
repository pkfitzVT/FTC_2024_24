package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;


public class Intake {
    public CRServo  intake      = null; //the active intake servo
    /* Variables to store the speed the intake servo should be set at to intake, and deposit game elements. */
    final double INTAKE_COLLECT    = -1.0;
    final double INTAKE_OFF        =  0.0;
    final double INTAKE_DEPOSIT    =  0.5;
    HardwareMap hwMap = null;

    public Intake(){

    }
    public void init(HardwareMap ahwMap) {
        hwMap = ahwMap;
        intake = hwMap.get(CRServo.class, "intake");
            intake.setPower(0.0);
    }

    public void Collect(){
        intake.setPower(-1.0);
    }
    public void intakeOff(){
        intake.setPower(0.0);
    }
    public void Deposit(){
        intake.setPower(0.5);
    }








}
