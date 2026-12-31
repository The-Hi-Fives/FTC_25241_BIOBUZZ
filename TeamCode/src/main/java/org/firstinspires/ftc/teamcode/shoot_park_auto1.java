package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name = "shoot_park_auto1")
public class shoot_park_auto1 extends LinearOpMode {

    private DcMotor left_front_motor;
    private DcMotor right_front_motor;
    private DcMotor left_back_motor;
    private DcMotor right_back_motor;
    private CRServo pollen_gate_servo;
    private DcMotor pollen_shooter;
    private DcMotor left_intake_motor;

    private final ElapsedTime runtime = new ElapsedTime();

    @Override
    public void runOpMode() {
        left_front_motor = hardwareMap.get(DcMotor.class, "left_front_motor");
        right_front_motor = hardwareMap.get(DcMotor.class, "right_front_motor");
        left_back_motor = hardwareMap.get(DcMotor.class, "left_back_motor");
        right_back_motor = hardwareMap.get(DcMotor.class, "right_back_motor");
        pollen_gate_servo = hardwareMap.get(CRServo.class, "pollen_servo");
        pollen_shooter = hardwareMap.get(DcMotor.class, "pollen_shooter");
        left_intake_motor = hardwareMap.get(DcMotor.class, "left_intake_motor");


        // Match your TeleOp motor directions
        right_front_motor.setDirection(DcMotor.Direction.REVERSE);
        right_back_motor.setDirection(DcMotor.Direction.REVERSE);
        pollen_shooter.setDirection(DcMotor.Direction.REVERSE);

        // Keep servo stationary on init
        pollen_gate_servo.setPower(0.0);

        telemetry.addData("Status", "Initialized - shoot_move_auto");
        telemetry.update();

        waitForStart();

        if (opModeIsActive()) {
            // 1. Spin up and shoot with the pollen shooter
            telemetry.addData("Step", "1. Shooting pollen");
            telemetry.update();
            pollen_shooter.setPower(0.93);
            sleep(1000); // Adjust spin-up / shot time as needed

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

            // 3. Drive backward a little bit
            telemetry.addData("Step", "3. Driving backward");
            telemetry.update();
            setDrivePower(-0.35);
            sleep(600); // Adjust drive duration for how far back you want to go
            setDrivePower(0.0);

            // 4. Turn 90 degrees before step 5
            telemetry.addData("Step", "4. Turning 90 degrees");
            telemetry.update();
            setTurnPower(-0.55); // Negative = counter-clockwise/left; use +0.35 for clockwise/right
            sleep(500); // Tune duration until the robot turns a full 90 degrees
            setDrivePower(0.0);
            //5
            telemetry.addData("Step", "2. Opening pollen gate");
            telemetry.update();
            runtime.reset();
            while (opModeIsActive() && runtime.seconds() < 0.65) {
                pollen_gate_servo.setPower(0.2);
            }
            pollen_gate_servo.setPower(0.0);

            //6 drive to intake
            telemetry.addData("Step", "12c. Driving backward (repeat Step 3)");
            telemetry.update();
            setDrivePower(0.35);
            sleep(2000);
            setDrivePower(0.0);

            // 7. Turn 90 degrees before step
            telemetry.addData("Step", "4. Turning 90 degrees");
            telemetry.update();
            setTurnPower(0.55); // Negative = counter-clockwise/left; use +0.35 for clockwise/right
            sleep(500); // Tune duration until the robot turns a full 90 degrees
            setDrivePower(0.0);

            // 8. Drive forward while intaking
            telemetry.addData("Step", "5. Driving forward while intaking");
            telemetry.update();
            left_intake_motor.setPower(0.7);
            sleep(1000);

            //9
            telemetry.addData("Step", "12c. Driving backward (repeat Step 3)");
            telemetry.update();
            setDrivePower(0.35);
            sleep(1000);
            setDrivePower(0.0);




            telemetry.addData("Status", "Auto complete");
            telemetry.update();


            telemetry.addData("Status", "Auto complete");
            telemetry.update();
        }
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
    private void setTurnPower(double turnPower) {
        // Because setDrivePower inverts sign via backwardPower = -drivePower,
        // left and right sides use opposite signs to rotate in place.
        left_front_motor.setPower(turnPower);
        left_back_motor.setPower(turnPower);
        right_front_motor.setPower(-turnPower);
        right_back_motor.setPower(-turnPower);
    }
}
