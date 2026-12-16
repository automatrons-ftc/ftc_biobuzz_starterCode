package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;

import org.firstinspires.ftc.teamcode.Movement.Drivetrain;
import org.firstinspires.ftc.teamcode.ToolBox.RobotIMU;

@TeleOp(name="Op mode Basic", group="Linear OpMode")
public class TeleOP extends LinearOpMode {
    private Drivetrain drivetrain;
    private RobotIMU imu;

    @Override
    public void runOpMode() {

        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        drivetrain = new Drivetrain(hardwareMap, telemetry);
        imu = new RobotIMU(hardwareMap, telemetry);

        waitForStart();

        while (opModeIsActive()) {


            drivetrain.update(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x,
                              imu.getHeading(), gamepad1.y, gamepad1.right_trigger);
            if (gamepad1.options) {
                imu.resetYaw();
            }


            telemetry.update();
        }
    }}
