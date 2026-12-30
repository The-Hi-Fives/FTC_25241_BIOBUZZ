package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name = "shoot_park_auto")
public class shoot_intake_auto extends LinearOpMode {

    private DcMotor left_front_motor;
    private DcMotor right_front_motor;
    private DcMotor left_back_motor;
    private DcMotor right_back_motor;
    private CRServo pollen_gate_servo;
    private DcMotor pollen_shooter;
    private DcMotor intake_motor;

    private final ElapsedTime runtime = new ElapsedTime();

    @Override
    public void runOpMode() {
        left_front_motor = hardwareMap.get(DcMotor.class, "left_front_motor");
        right_front_motor = hardwareMap.get(DcMotor.class, "right_front_motor");
        left_back_motor = hardwareMap.get(DcMotor.class, "left_back_motor");
        right_back_motor = hardwareMap.get(DcMotor.class, "right_back_motor");
        pollen_gate_servo = hardwareMap.get(CRServo.class, "pollen_servo");
        pollen_shooter = hardwareMap.get(DcMotor.class, "pollen_shooter");
        intake_motor = hardwareMap.get(DcMotor.class, "intake_motor");

        // Match your TeleOp motor directions
        right_front_motor.setDirection(DcMotor.Direction.REVERSE);
        right_back_motor.setDirection(DcMotor.Direction.REVERSE);
        pollen_shooter.setDirection(DcMotor.Direction.REVERSE);
        // intake_motor.setDirection(DcMotor.Direction.REVERSE); // Uncomment if needed

        // Keep servo stationary on init
        pollen_gate_servo.setPower(0.0);

        telemetry.addData("Status", "Initialized - shoot_move_auto");
        telemetry.update();

        waitForStart();

        if (opModeIsActive()) {
            // --- Initial cycle (Steps 1-3) ---
            shootAndClear();

            // 3. Drive backward a little bit (0.6s)
            telemetry.addData("Step", "3. Driving backward");
            telemetry.update();
            setDrivePower(-0.35);
            sleep(600);
            setDrivePower(0.0);

            // 4. Strafe left the same amount (0.6s)
            telemetry.addData("Step", "4. Strafing left");
            telemetry.update();
            setStrafePower(-0.35);
            sleep(600);
            setDrivePower(0.0);

            // 5. Drive backward 3 times as much (1.8s)
            telemetry.addData("Step", "5. Driving backward 3x");
            telemetry.update();
            setDrivePower(-0.35);
            sleep(1800);
            setDrivePower(0.0);

            // 6. Strafe left again (0.6s)
            telemetry.addData("Step", "6. Strafing left again");
            telemetry.update();
            setStrafePower(-0.35);
            sleep(600);
            setDrivePower(0.0);

            // 7. Drive left twice as much as the 1.8s backward move (3.6s)
            telemetry.addData("Step", "7. Strafing left 2x previous back");
            telemetry.update();
            setStrafePower(-0.35);
            sleep(3600);
            setDrivePower(0.0);

            // 8. Drive forward while intaking (0.6s)
            telemetry.addData("Step", "8. Driving forward while intaking");
            telemetry.update();
            intake_motor.setPower(0.7);
            setDrivePower(0.35);
            sleep(600);
            setDrivePower(0.0);
            intake_motor.setPower(0.0);

            // 9. Drive backward again (0.6s)
            telemetry.addData("Step", "9. Driving backward again");
            telemetry.update();
            setDrivePower(-0.35);
            sleep(600);
            setDrivePower(0.0);

            // 10. Drive left (0.6s)
            telemetry.addData("Step", "10. Strafing left");
            telemetry.update();
            setStrafePower(-0.35);
            sleep(600);
            setDrivePower(0.0);

            // 11. Drive forward again (0.6s)
            telemetry.addData("Step", "11. Driving forward again");
            telemetry.update();
            setDrivePower(0.35);
            sleep(600);
            setDrivePower(0.0);

            // 12. Repeat Steps 1 through 3
            shootAndClear();

            telemetry.addData("Step", "12c. Driving backward (repeat Step 3)");
            telemetry.update();
            setDrivePower(-0.35);
            sleep(600);
            setDrivePower(0.0);

            telemetry.addData("Status", "Auto complete");
            telemetry.update();
        }
    }

    private void shootAndClear() {
        // 1. Spin up and shoot with the pollen shooter
        telemetry.addData("Step", "1. Shooting pollen");
        telemetry.update();
        pollen_shooter.setPower(0.93);
        sleep(1200); // Adjust spin-up / shot time as needed

        // 2. Open the pollen gate (matches your 0.65s / 0.2 power timing)
        telemetry.addData("Step", "2. Opening pollen gate");
        telemetry.update();
        runtime.reset();
        while (opModeIsActive() && runtime.seconds() < 0.65) {
            pollen_gate_servo.setPower(-0.2);
        }
        pollen_gate_servo.setPower(0.0);

        // Allow time for shot to clear while gate is open, then stop shooter
        sleep(6000);
        pollen_shooter.setPower(0.0);
    }

    private void setDrivePower(double drivePower) {
        double backwardPower = -drivePower;
        left_front_motor.setPower(backwardPower);
        right_front_motor.setPower(backwardPower);
        left_back_motor.setPower(backwardPower);
        right_back_motor.setPower(backwardPower);
    }

    private void setStrafePower(double strafePower) {
        // Negative = left, Positive = right (standard mecanum setup)
        left_front_motor.setPower(strafePower);
        right_front_motor.setPower(-strafePower);
        left_back_motor.setPower(-strafePower);
        right_back_motor.setPower(strafePower);
    }
}
