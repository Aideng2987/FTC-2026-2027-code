package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;


@TeleOp(name = "Mecanum Drive Control", group = "Drivetrain")
public class drivetrain extends LinearOpMode {

    @Override
    public void runOpMode() {
        // Initialize motors from the hardware map
        DcMotor frontLeft = hardwareMap.get(DcMotor.class, "topLeftWheel");


        // Reverse left side motors so positive power moves the robot forward
        frontLeft.setDirection(DcMotor.Direction.REVERSE);

        frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        telemetry.addData("Status", "Mecanum Drive Initialized");
        telemetry.update();

        // Wait for the driver to press PLAY
        waitForStart();

        // Run until the driver presses STOP
        while (opModeIsActive()) {
            double y = gamepad1.left_stick_y;
            frontLeft.setPower(y);
            telemetry.addData("other buttons", "LT" , gamepad1.left_stick_y);
            telemetry.update();
        }
    }
}

