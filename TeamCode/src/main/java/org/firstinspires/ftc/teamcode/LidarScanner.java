package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

import java.util.ArrayList;
import java.util.List;

public class LidarScanner {
    private Servo lidarServo;
    private DistanceSensor distanceSensor;
    private HardwareMap hwMap;

    // Constants for sweep range
    private final double START_POS = 1.0; // physical 0 degrees
    private final double END_POS = 0.3;   // physical 180 degrees
    private final int NUM_STEPS = 15;     // number of scan steps

    public static class LidarReading {
        public double angleDegrees;
        public double distanceMeters;

        public LidarReading(double angleDegrees, double distanceMeters) {
            this.angleDegrees = angleDegrees;
            this.distanceMeters = distanceMeters;
        }
    }

    public LidarScanner() {}

    public void init(HardwareMap ahwMap) {
        hwMap = ahwMap;
        lidarServo = hwMap.get(Servo.class, "lidar_servo");
        distanceSensor = hwMap.get(DistanceSensor.class, "lidar_sensor");
    }

    public List<LidarReading> scan() {
        List<LidarReading> readings = new ArrayList<>();

        for (int i = 0; i <= NUM_STEPS; i++) {
            double frac = (double) i / NUM_STEPS;

            // Interpolate from START_POS to END_POS
            double servoPos = START_POS + frac * (END_POS - START_POS);
            double angle = frac * 180.0; // angle in degrees

            lidarServo.setPosition(servoPos);

            try {
                Thread.sleep(200); // allow time for servo to settle
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            double distance = distanceSensor.getDistance(DistanceUnit.METER);
            readings.add(new LidarReading(angle, distance));
        }

        return readings;
    }
}
