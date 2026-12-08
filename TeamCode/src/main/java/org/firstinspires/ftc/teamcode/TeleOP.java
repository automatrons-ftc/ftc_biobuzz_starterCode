package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Mechanisms.AutoShooter;
import org.firstinspires.ftc.teamcode.Mechanisms.Beam;
import org.firstinspires.ftc.teamcode.Mechanisms.Drivetrain;
import org.firstinspires.ftc.teamcode.Mechanisms.Hood2;
import org.firstinspires.ftc.teamcode.Mechanisms.Intake;
import org.firstinspires.ftc.teamcode.Tools.RobotIMU;
//import org.firstinspires.ftc.teamcode.Mechanisms.Shooter;
import org.firstinspires.ftc.teamcode.Trashcan.Turret;
import org.firstinspires.ftc.teamcode.Mechanisms.TurretNew;
import org.firstinspires.ftc.teamcode.Tools.Pedro.Constants;
import org.firstinspires.ftc.teamcode.Mechanisms.ShootingZone;
import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;

@TeleOp(name="OpMode 1", group="Linear OpMode")
public class TeleOP extends LinearOpMode {
    private Drivetrain drivetrain;
//    private Hood hood;
    private Hood2 hood2;
    private RobotIMU imu;
    private Intake intake;
    private Beam beam;
    private Turret turret;
    private TurretNew turretNew;
    private AutoShooter autoShooter;
    private Follower follower;
    private ShootingZone shootingZone;


    @Override
    public void runOpMode() {

        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        drivetrain = new Drivetrain(hardwareMap, telemetry);
        imu = new RobotIMU(hardwareMap, telemetry);
        beam = new Beam(hardwareMap, telemetry);
        intake = new Intake(hardwareMap, telemetry, beam);
        hood2 = new Hood2(hardwareMap, telemetry);
        follower = Constants.create(hardwareMap);
        Pose startPose = new Pose(11, 11, Math.toRadians(0));
        follower.setPose(startPose);
        turretNew = new TurretNew(hardwareMap, telemetry, follower);
        autoShooter = new AutoShooter(hardwareMap, telemetry, intake, beam);

        shootingZone = new ShootingZone(telemetry);


        waitForStart();

        while (opModeIsActive()) {

            if (gamepad1.options) {
                imu.resetYaw();
            }
            drivetrain.update(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x,
                              imu.getHeading(), gamepad1.y, gamepad1.right_trigger);

            //hood.update(gamepad1.a);

            // i know this is problematic but i don't have a second gamepad :(
            hood2.update(gamepad1.right_stick_y);


            follower.update();
            shootingZone.update(follower.pose());

            double basketX = 45;
            double basketY = 45;

            turretNew.update(
                    follower.pose(),
                    basketX,
                    basketY,
                    gamepad1.options,
                    gamepad1.y
            );

            beam.update();
            intake.update(gamepad1.right_bumper);
            autoShooter.update(gamepad1.left_bumper);
            telemetry.update();
        }
    }
}
