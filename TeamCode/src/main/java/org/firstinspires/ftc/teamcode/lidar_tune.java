package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "Lidar Servo Tuner", group = "Test")
public class lidar_tune extends LinearOpMode {
    private Servo lidarServo;

    @Override
    public void runOpMode() {
        // Match this name to your robot config
        lidarServo = hardwareMap.get(Servo.class, "lidar_servo");

        telemetry.addLine("Ready to tune servo!");
        telemetry.addLine("Use LEFT/RIGHT bumpers to adjust position");
        telemetry.addLine("Press A to reset to 0.0, B to set to 1.0");
        telemetry.update();

        double pos = 1.0; //
        lidarServo.setPosition(pos);

        waitForStart();

        while (opModeIsActive()) {
            // Fine-tune position using bumpers
            if (gamepad1.right_bumper) {
                pos += 0.01;
                sleep(100); // debounce
            }
            if (gamepad1.left_bumper) {
                pos -= 0.01;
                sleep(100); // debounce
            }

            // Quick set to endpoints
            if (gamepad1.a) pos = 1.0;
            if (gamepad1.b) pos = 0.3;




            // Clamp to legal range
            pos = Math.max(0.0, Math.min(1.0, pos));

            // Set servo
            lidarServo.setPosition(pos);

            // Show current position
            telemetry.addData("Servo Position", pos);
            telemetry.update();
        }
    }
}
