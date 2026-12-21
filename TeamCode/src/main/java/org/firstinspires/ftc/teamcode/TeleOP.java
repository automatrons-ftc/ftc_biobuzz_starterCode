
package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.ToolBox.Pedro.Constants;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;

import org.firstinspires.ftc.teamcode.Movement.Drivetrain;
import org.firstinspires.ftc.teamcode.ToolBox.RobotIMU;
import org.firstinspires.ftc.teamcode.Shooting.Turret;
import org.firstinspires.ftc.teamcode.Shooting.ShootingZone;
import org.firstinspires.ftc.teamcode.IntakeAndPass.Intake;
import org.firstinspires.ftc.teamcode.Shooting.Shooter;


@TeleOp(name = "Op mode Basic", group = "Linear OpMode")
public class TeleOP extends LinearOpMode {

    private Drivetrain drivetrain;
    private RobotIMU imu;
    private Turret turret;
    private ShootingZone shootingZone;
    private Follower follower;
    private Intake intake;
    private Shooter shooter;
    @Override
    public void runOpMode() {

        telemetry = new MultipleTelemetry(
                telemetry,
                FtcDashboard.getInstance().getTelemetry()
        );

        follower = Constants.create(hardwareMap);
        Pose startPose = new Pose(11, 11, Math.toRadians(0));
        follower.setPose(startPose);

        drivetrain = new Drivetrain(hardwareMap, telemetry);
        imu = new RobotIMU(hardwareMap, telemetry);

        turret = new Turret(hardwareMap, telemetry, follower);
        shootingZone = new ShootingZone(telemetry);
        shooter = new Shooter(hardwareMap);


        intake = new Intake(hardwareMap, telemetry);

        waitForStart();

        if (isStopRequested()) return;

        while (opModeIsActive()) {

            follower.update();

            drivetrain.update(
                    -gamepad1.left_stick_y,
                    gamepad1.left_stick_x,
                    gamepad1.right_stick_x,
                    imu.getHeading(),
                    gamepad1.dpad_up,
                    gamepad1.left_trigger
            );

            if (gamepad1.options) {
                imu.resetYaw();
            }

            double basketX = 45;
            double basketY = 45;

            turret.update(
                    follower.pose(),
                    basketX,
                    basketY,
                    gamepad1.options,
                    gamepad1.y
            );

            shooter.update(
                    follower.pose(),
                    basketX,
                    basketY
            );

            intake.update(gamepad1.right_bumper);

            shootingZone.update(follower.pose());

            telemetry.update();
        }
    }
}
