// File: LidarAutoSlowTelemetry.java
package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

@Autonomous(name="LIDAR Auto Slower+Telemetry", group="Auto")
public class LidarAutoWithDrive extends LinearOpMode {

    private Bumble drive;
    private Servo scanner;
    private DistanceSensor lidar;

    // === tuned for very slow motion ===
    private static final double TICKS_PER_INCH   = 42.1;
    private static final double DRIVE_POWER      = 0.05;  // even slower forward
    private static final double STRAFE_POWER     = 0.05;  // even slower strafe
    private static final double HAZARD_DISTANCE  = 24.0;  // trigger distance
    private static final double SAFE_DISTANCE    = 30.0;  // clear distance
    private static final long   SCAN_SETTLE_MS   = 500;   // much longer dwell per step
    private static final int    SCAN_STEPS       = 20;    // resolution
    private static final double SERVO_MIN        = 0.3;
    private static final double SERVO_MAX        = 1.0;

    @Override
    public void runOpMode() {
        // 1) Init drive helper and sensors
        drive   = new Bumble();
        drive.init(hardwareMap, telemetry);
        scanner = hardwareMap.get(Servo.class, "lidar_servo");
        lidar   = hardwareMap.get(DistanceSensor.class, "lidar_sensor");

        // 2) Home scanner to known zero
        scanner.setPosition(SERVO_MIN);
        telemetry.addData("Init", "Scanner at %.2f (0°→ rightmost)", SERVO_MIN);
        telemetry.update();

        waitForStart();

        // 3) Drive forward slowly with LIDAR avoidance
        driveForwardWithLidarAvoidance(24.0);

        // 4) Done
        drive.allStop();
        telemetry.addLine("=== COMPLETE ===");
        telemetry.update();
    }

    private void driveForwardWithLidarAvoidance(double inches) {
        int targetTicks = (int)(inches * TICKS_PER_INCH);

        drive.resetEncoders();
        drive.setRunEncoders();
        drive.driveForward(DRIVE_POWER);

        while (opModeIsActive() && drive.absAverageMotorEncoders() < targetTicks) {
            // 1) Telemetry: remaining distance
            int currentTicks    = drive.absAverageMotorEncoders();
            double remainingIn  = (targetTicks - currentTicks) / TICKS_PER_INCH;
            telemetry.addData("Remaining (in)", "%.1f", remainingIn);

            // 2) Full 180° sweep, right→left
            boolean hazard       = false;
            double  hazardAngle  = 0, hazardDist = 0;

            for (int i = 0; i <= SCAN_STEPS; i++) {
                double pos      = SERVO_MIN + (SERVO_MAX - SERVO_MIN) * i / SCAN_STEPS;
                scanner.setPosition(pos);
                sleep(SCAN_SETTLE_MS);

                // map pos: rightmost (SERVO_MIN) → 0°, leftmost (SERVO_MAX) → 180°
                double angleDeg = 180.0
                        - ((pos - SERVO_MIN) / (SERVO_MAX - SERVO_MIN) * 180.0);

                double distIn = lidar.getDistance(DistanceUnit.INCH);

                // 3) Telemetry: angle & distance
                telemetry.addData("Scan step", "%d/%d", i, SCAN_STEPS);
                telemetry.addData("Angle (°)",   "%.1f", angleDeg);
                telemetry.addData("Distance (in)","%.1f", distIn);
                telemetry.update();

                // hazard if anything in front sector is too close
                double forward = distIn * Math.cos(Math.toRadians(angleDeg));
                if (forward > 0 && distIn < HAZARD_DISTANCE) {
                    hazard      = true;
                    hazardAngle = angleDeg;
                    hazardDist  = distIn;
                    break;
                }
            }

            // 4) Handle hazard
            if (hazard) {
                telemetry.addLine("🚧 HAZARD DETECTED!");
                telemetry.addData("At angle",  "%.1f°", hazardAngle);
                telemetry.addData("At dist",   "%.1f in", hazardDist);
                telemetry.update();

                drive.allStop();

                telemetry.addLine("Strafing RIGHT until > " + SAFE_DISTANCE + " in");
                telemetry.update();
                while (opModeIsActive() &&
                        lidar.getDistance(DistanceUnit.INCH) < SAFE_DISTANCE) {
                    double d = lidar.getDistance(DistanceUnit.INCH);
                    telemetry.addData("Strafe dist", "%.1f", d);
                    telemetry.update();
                    drive.strafeRight(STRAFE_POWER);
                }
                drive.allStop();

                // reset scanner to rightmost and resume forward
                scanner.setPosition(SERVO_MIN);
                sleep(200);
                drive.driveForward(DRIVE_POWER);
            }

            telemetry.update();
        }

        drive.allStop();
    }
}
