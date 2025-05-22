// File: LidarAutoCalibrated.java
package org.firstinspires.ftc.teamcode;

import android.content.Context;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Autonomous(name="LIDAR Auto Calibrated (Trimmed Sweep)", group="Auto")
public class LidarAutoCalibrated extends LinearOpMode {
    private Bumble drive;
    private Servo scanner;
    private DistanceSensor lidar;
    private Map<Double,Double> safeMap;

    // === drive parameters ===
    private static final double TARGET_INCHES    = 24.0;
    private static final double TICKS_PER_INCH   = 42.1;
    private static final double DRIVE_POWER       = 0.1;
    private static final double STRAFE_POWER      = 0.3;

    // === scanning parameters ===
    private static final int    SCAN_STEPS        = 20;    // total discretization
    private static final int    SKIP_END_STEPS    = 2;     // skip this many at end
    private static final long   SCAN_SETTLE_MS    = 150;   // ms per position
    private static final double SERVO_MIN         = 0.3;   // rightmost
    private static final double SERVO_MAX         = 1.0;   // leftmost

    // fallback safe‐distance if no calibration point
    private static final double DEFAULT_SAFE_DIST = 24.0;

    @Override
    public void runOpMode() {
        // 1) init hardware
        drive   = new Bumble();
        drive.init(hardwareMap, telemetry);
        scanner = hardwareMap.get(Servo.class,         "lidar_servo");
        lidar   = hardwareMap.get(DistanceSensor.class,"lidar_sensor");

        // 2) load your angle → safeDistance map
        safeMap = loadCalibration();

        // 3) home scanner to rightmost (0°)
        scanner.setPosition(SERVO_MIN);
        telemetry.addData("Init","Scanner homed to %.2f", SERVO_MIN);
        telemetry.update();

        waitForStart();

        // 4) drive with avoidance
        driveForwardWithAvoidance(TARGET_INCHES);

        // 5) done
        drive.allStop();
        telemetry.addLine("=== COMPLETE ===");
        telemetry.update();
    }

    private Map<Double,Double> loadCalibration() {
        Map<Double,Double> map = new HashMap<>();
        try (BufferedReader r = new BufferedReader(new InputStreamReader(
                hardwareMap.appContext.openFileInput("lidar_calibration.csv")))) {
            // skip header
            String line = r.readLine();
            while ((line = r.readLine()) != null) {
                String[] p = line.split(",");
                double angle = Double.parseDouble(p[0]);
                double dist  = Double.parseDouble(p[1]);
                map.put(angle, dist);
            }
            telemetry.addData("Calib","Loaded %d points", map.size());
        } catch (IOException e) {
            telemetry.addData("Calib Error", e.getMessage());
        }
        telemetry.update();
        return map;
    }

    private void driveForwardWithAvoidance(double inches) {
        int targetTicks = (int)(inches * TICKS_PER_INCH);

        drive.resetEncoders();
        drive.setRunEncoders();
        drive.driveBackward(DRIVE_POWER);

        while (opModeIsActive() &&
                drive.absAverageMotorEncoders() < targetTicks) {

            // remaining distance
            int curr = drive.absAverageMotorEncoders();
            telemetry.addData("Remaining","%.1f in", (targetTicks-curr)/TICKS_PER_INCH);

            // scan right→left but stop BEFORE last SKIP_END_STEPS
            boolean hazard = false;
            double  hzAngle=0, hzDist=0, hzSide=0;

            for (int i = 0; i <= SCAN_STEPS - SKIP_END_STEPS; i++) {
                double pos = SERVO_MIN + (SERVO_MAX - SERVO_MIN) * i / SCAN_STEPS;
                scanner.setPosition(pos);
                sleep(SCAN_SETTLE_MS);

                // map pos→0°..180°
                double angleDeg = ((pos - SERVO_MIN)/(SERVO_MAX - SERVO_MIN)) * 180.0;
                double distIn   = lidar.getDistance(DistanceUnit.INCH);

                // decompose into forward & side
                double forward = distIn * Math.sin(Math.toRadians(angleDeg));
                double side    = distIn * Math.cos(Math.toRadians(angleDeg));

                double threshold = safeMap.getOrDefault(angleDeg, DEFAULT_SAFE_DIST);

                telemetry.addData("Scan","%d/%d @ %.1f°", i, SCAN_STEPS, angleDeg);
                telemetry.addData("D/T","%.1f/%.1f in", distIn, threshold);
                telemetry.update();

                if (forward>0 && distIn<threshold) {
                    hazard = true;
                    hzAngle=angleDeg;
                    hzDist =distIn;
                    hzSide =side;
                    break;
                }
            }

            if (hazard) {
                telemetry.addLine("⚠️ HAZARD @ " + String.format("%.1f°",hzAngle));
                telemetry.addData("Dist", "%.1f in", hzDist);
                telemetry.update();

                drive.allStop(); sleep(100);

                // strafe away: if object on right (hzSide>0), go left
                if (hzSide>0) {
                    telemetry.addLine("Strafe LEFT"); telemetry.update();
                    while (opModeIsActive() &&
                            lidar.getDistance(DistanceUnit.INCH) <
                                    safeMap.getOrDefault(hzAngle,DEFAULT_SAFE_DIST)) {
                        drive.strafeLeft(STRAFE_POWER);
                    }
                } else {
                    telemetry.addLine("Strafe RIGHT"); telemetry.update();
                    while (opModeIsActive() &&
                            lidar.getDistance(DistanceUnit.INCH) <
                                    safeMap.getOrDefault(hzAngle,DEFAULT_SAFE_DIST)) {
                        drive.strafeRight(STRAFE_POWER);
                    }
                }

                drive.allStop(); sleep(100);

                // reset scanner for next sweep
                scanner.setPosition(SERVO_MIN);
                sleep(50);
                drive.driveBackward(DRIVE_POWER);
            }

            telemetry.update();
        }
    }
}
