package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

import java.util.ArrayList;
import java.util.List;


import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import java.util.List;


@TeleOp(name = "LIDAR Hazard Detector")
public class LidarHazardDetector extends LinearOpMode {

    private Servo scanner;
    private DistanceSensor lidar;

    // Constants based on your robot
    private static final double SERVO_MIN = 0.3;
    private static final double SERVO_MAX = 1.0;
    private static final int SCAN_STEPS = 20;
    private static final double SENSOR_X = -14.0; // left = negative
    private static final double SENSOR_Y = 2.0;   // forward = positive
    private static final double SAFE_ZONE_WIDTH = 18.0; // in inches (adjust as needed)

    @Override
    public void runOpMode() {
        scanner = hardwareMap.get(Servo.class, "lidar_servo");
        lidar = hardwareMap.get(DistanceSensor.class, "lidar_sensor");

        waitForStart();

        while (opModeIsActive()) {
            boolean hazardDetected = false;

            // Sweep the servo across its range
            for (int i = 0; i <= SCAN_STEPS; i++) {
                double pos = SERVO_MIN + (SERVO_MAX - SERVO_MIN) * i / SCAN_STEPS;
                scanner.setPosition(pos);
                sleep(100); // Let servo settle

                double angle = servoPosToAngle(pos); // Convert to angle (in degrees or radians)
                double distanceInInches = lidar.getDistance(DistanceUnit.INCH);

                // Project the object location
                double obstacleX = SENSOR_X + distanceInInches * Math.cos(Math.toRadians(angle));
                double obstacleY = SENSOR_Y + distanceInInches * Math.sin(Math.toRadians(angle));

                // Define your hazard region: say, within 18" wide zone in front of robot
                if (obstacleY > 0 && Math.abs(obstacleX) < SAFE_ZONE_WIDTH / 2 && distanceInInches < 36) {
                    hazardDetected = true;
                    break;
                }
            }

            if (hazardDetected) {
                telemetry.addLine("⚠️ Navigation Hazard Detected!");
            } else {
                telemetry.addLine("✅ No Hazards Detected");
            }

            telemetry.update();
        }
    }

    private double servoPosToAngle(double pos) {
        // Map servo position to angle
        // e.g., pos 0.3 → 0°, pos 1.0 → 180°
        return (pos - SERVO_MIN) / (SERVO_MAX - SERVO_MIN) * 180.0;
    }
}
