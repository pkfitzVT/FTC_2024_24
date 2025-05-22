// File: LidarCalibrationManual.java
package org.firstinspires.ftc.teamcode;

import android.content.Context;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.io.IOException;

@TeleOp(name="LIDAR Calibration Manual", group="Calib")
public class LidarAutoCalibration extends LinearOpMode {
    private Servo scanner;
    private DistanceSensor lidar;

    private static final int    SCAN_STEPS     = 20;
    private static final double SERVO_MIN      = 0.3;
    private static final double SERVO_MAX      = 1.0;
    private static final long   SCAN_SETTLE_MS = 500;
    private static final String FILE_NAME      = "lidar_calibration.csv";

    @Override
    public void runOpMode() {
        // 1) map hardware
        scanner = hardwareMap.get(Servo.class,       "lidar_servo");
        lidar   = hardwareMap.get(DistanceSensor.class, "lidar_sensor");

        // 2) open CSV for writing (overwrite old)
        BufferedWriter writer = null;
        try {
            writer = new BufferedWriter(
                    new OutputStreamWriter(
                            hardwareMap.appContext.openFileOutput(FILE_NAME, Context.MODE_PRIVATE)
                    )
            );
            writer.write("angle_deg,safe_dist_in\n");
            writer.flush();
        } catch (IOException e) {
            telemetry.clearAll();
            telemetry.addData("Error", "Could not open file: " + e.getMessage());
            telemetry.update();
            waitForStart();
            return;
        }

        telemetry.clearAll();
        telemetry.addLine("LIDAR Calibration Manual");
        telemetry.addLine("Press A to record & advance");
        telemetry.update();

        waitForStart();

        // 3) home servo
        scanner.setPosition(SERVO_MIN);
        sleep(SCAN_SETTLE_MS);

        // 4) manual step-through
        for (int i = 0; i <= SCAN_STEPS && opModeIsActive(); i++) {
            double pos   = SERVO_MIN + (SERVO_MAX - SERVO_MIN) * i / SCAN_STEPS;
            double angle = (pos - SERVO_MIN) / (SERVO_MAX - SERVO_MIN) * 180.0;

            // move & settle
            scanner.setPosition(pos);
            sleep(SCAN_SETTLE_MS);

            boolean saved = false;
            while (opModeIsActive() && !saved) {
                double dist = lidar.getDistance(DistanceUnit.INCH);

                telemetry.clearAll();
                telemetry.addData("Step",     "%d/%d", i, SCAN_STEPS);
                telemetry.addData("Angle°",   "%.1f", angle);
                telemetry.addData("Dist (in)","%.2f", dist);
                telemetry.addLine("Press A to SAVE and ADVANCE");
                telemetry.update();

                if (gamepad1.a) {
                    try {
                        writer.write(String.format("%.1f,%.2f\n", angle, dist));
                        writer.flush();
                    } catch (IOException e) {
                        telemetry.clearAll();
                        telemetry.addData("Error", "Write failed: " + e.getMessage());
                        telemetry.update();
                    }
                    saved = true;
                }
                idle();
            }

            // debounce: wait for button release
            while (gamepad1.a && opModeIsActive()) {
                idle();
            }
        }

        // 5) clean up
        try {
            writer.close();
        } catch (IOException ignored) { }

        telemetry.clearAll();
        telemetry.addLine("Calibration COMPLETE");
        telemetry.addLine("File: " + FILE_NAME);
        telemetry.update();

        // hold until stop pressed
        while (opModeIsActive()) {
            idle();
        }
    }
}
