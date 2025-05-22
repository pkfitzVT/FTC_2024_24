package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;

import com.qualcomm.robotcore.hardware.Servo;


public class Wrist {
    public Servo    wrist       = null; //the wrist servo
    /* Variables to store the positions that the wrist should be set
    to when folding in, or folding out. */
    final double WRIST_FOLDED_IN   = 0.25;
    final double WRIST_FOLDED_OUT  = 0.60;
    final double WRIST_FOLDED_RIGHT  = 0.95;
    private double currentPosition;
    HardwareMap hwMap = null;
    // Constructor
    public Wrist() {
    }

    public void init(HardwareMap ahwMap) {
        hwMap = ahwMap;
        wrist  = hwMap.get(Servo.class, "wrist");
        //currentPosition = WRIST_FOLDED_IN; // Initialize to folded in position
        //wrist.setPosition(currentPosition);

    }

    public void foldOut() {
        currentPosition = WRIST_FOLDED_OUT; // Update current position
        wrist.setPosition(currentPosition);
    }
    public void foldIn() {
        currentPosition = WRIST_FOLDED_IN; // Update current position
        wrist.setPosition(currentPosition);
    }
    public void foldRight() {
        currentPosition = WRIST_FOLDED_RIGHT; // Update current position
        wrist.setPosition(currentPosition);
    }

    public void holdPosition() {
        wrist.setPosition(currentPosition);// Continuously hold current position
    }
    // Getter method to access currentPosition
    public double getCurrentPosition() {
        return currentPosition;
    }
}
