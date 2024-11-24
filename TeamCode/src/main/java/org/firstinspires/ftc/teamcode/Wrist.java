package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;

import com.qualcomm.robotcore.hardware.Servo;


public class Wrist {
    public Servo    wrist       = null; //the wrist servo
    /* Variables to store the positions that the wrist should be set to when folding in, or folding out. */
    final double WRIST_FOLDED_IN   = 0.5;
    final double WRIST_FOLDED_OUT  = 0.833;
    HardwareMap hwMap = null;
    // Constructor
    public Wrist() {
    }

    public void init(HardwareMap ahwMap) {
        hwMap = ahwMap;
        wrist  = hwMap.get(Servo.class, "wrist");
        wrist.setPosition(WRIST_FOLDED_IN);
    }

    public void foldOut(){
        wrist.setPosition(WRIST_FOLDED_OUT);
    }
    public void foldIn(){
        wrist.setPosition(WRIST_FOLDED_IN);
    }
}
