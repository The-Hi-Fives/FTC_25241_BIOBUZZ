package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.VoltageSensor;

@Autonomous(name = "Shoot Move Auto", group = "Autonomous")
public class shoot_move_auto extends LinearOpMode {

    private DcMotor left_front_motor;
    private DcMotor right_front_motor;
    private DcMotor left_back_motor;
    private DcMotor right_back_motor;
    private CRServo pollen_gate_servo;
    private DcMotor pollen_shooter;
    private DcMotor nectar_shooter;
    private VoltageSensor voltageSensor;

    @Override
    public void runOpMode() throws InterruptedException {
        // Initialize hardware mapping
        left_front_motor = hardwareMap.get(DcMotor.class, "left_front_motor");
        right_front_motor = hardwareMap.get(DcMotor.class, "right_front_motor");
        left_back_motor = hardwareMap.get(DcMotor.class, "left_back_motor");
        right_back_motor = hardwareMap.get(DcMotor.class, "right_back_motor");
        pollen_gate_servo = hardwareMap.get(CRServo.class, "pollen_servo");
        pollen_shooter = hardwareMap.get(DcMotor.class, "pollen_shooter");
        nectar_shooter = hardwareMap.get(DcMotor.class, "nectar_shooter");

        try {
            voltageSensor = hardwareMap.voltageSensor.iterator().next();
        } catch (Exception e) {
            voltageSensor = null;
        }

        // Set motor directions matching your TeleOp setup
        right_back_motor.setDirection(DcMotor.Direction.REVERSE);
        right_front_motor.setDirection(DcMotor.Direction.REVERSE);
        pollen_shooter.setDirection(DcMotor.Direction.REVERSE);

        waitForStart();

        if (isStopRequested()) return;

        // Step 1: Warm up shooters for 2 seconds
        pollen_shooter.setPower(0.85);
        setNectarPower(-0.85);
        sleep(2000);

        // Step 2: Open pollen gate (Matches TeleOp: 0.2 power for 200ms)
        pollen_gate_servo.setPower(0.2);
        sleep(200);
        pollen_gate_servo.setPower(0.0); // Stop servo so it stays in position

        // Step 3: Run shooters with the gate open for 7 full seconds
        pollen_shooter.setPower(0.85);
        setNectarPower(-0.85);
        sleep(7000);

        // Step 4: Close pollen gate (Matches TeleOp reverse: -0.2 power for 200ms)
        pollen_gate_servo.setPower(-0.2);
        sleep(200);
        pollen_gate_servo.setPower(0.0); // Stop servo completely

        // Stop shooters
        pollen_shooter.setPower(0.0);
        setNectarPower(0.0);

        // Step 5: Move forward ~6 inches
        setDrivePower(0.3);
        sleep(500);
        setDrivePower(0.0);
    }

    private void setNectarPower(double basePower) {
        if (voltageSensor != null && basePower != 0.0) {
            double voltageScale = 13.0 / voltageSensor.getVoltage();
            double scaledPower = basePower * voltageScale;
            scaledPower = Math.max(-1.0, Math.min(1.0, scaledPower));
            nectar_shooter.setPower(scaledPower);
        } else {
            nectar_shooter.setPower(basePower);
        }
    }

    private void setDrivePower(double power) {
        left_front_motor.setPower(power);
        right_front_motor.setPower(power);
        left_back_motor.setPower(power);
        right_back_motor.setPower(power);
    }
}