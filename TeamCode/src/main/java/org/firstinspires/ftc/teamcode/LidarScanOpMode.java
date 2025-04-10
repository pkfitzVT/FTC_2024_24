package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import java.util.List;

@TeleOp(name = "Lidar Scan", group = "Test")
public class LidarScanOpMode extends LinearOpMode {
    private LidarScanner lidar = new LidarScanner();

    @Override
    public void runOpMode() {
        lidar.init(hardwareMap);

        telemetry.addLine("Press A to start LIDAR scan.");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            if (gamepad1.a) {
                telemetry.clear();
                telemetry.addLine("Scanning...");
                telemetry.update();

                List<LidarScanner.LidarReading> scan = lidar.scan();

                for (LidarScanner.LidarReading reading : scan) {
                    telemetry.addData("Angle " + (int)reading.angleDegrees + "°",
                            String.format("%.2f m", reading.distanceMeters));
                }
                telemetry.update();

                sleep(2000); // Delay to avoid multiple scans if button held
            }
        }
    }
}
