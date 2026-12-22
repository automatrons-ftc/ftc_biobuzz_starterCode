
package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;

import org.firstinspires.ftc.teamcode.Movement.Drivetrain;
import org.firstinspires.ftc.teamcode.Shooting.Turret;
import org.firstinspires.ftc.teamcode.Shooting.ShootingZone;
import org.firstinspires.ftc.teamcode.IntakeAndPass.Intake;
//import org.firstinspires.ftc.teamcode.Shooting.Shooter;

import org.firstinspires.ftc.teamcode.Constants;

@TeleOp(name = "Op mode Basic", group = "Linear OpMode")
public class TeleOP extends LinearOpMode {

    private Drivetrain drivetrain;
    private Turret turret;
    private ShootingZone shootingZone;
    private Follower follower;
    private Intake intake;
//    private Shooter shooter;

    public enum BasketState {
        LEFT,
        RIGHT
    }

    private BasketState basketState = BasketState.LEFT;
    private boolean previousLeft = false;
    private boolean previousRight = false;

    private void updateBasketSelection() {

        boolean leftPressed = gamepad2.dpad_left;
        boolean rightPressed = gamepad2.dpad_right;

        if (leftPressed && !previousLeft) {
            basketState = BasketState.LEFT;
        }

        if (rightPressed && !previousRight) {
            basketState = BasketState.RIGHT;
        }

        previousLeft = leftPressed;
        previousRight = rightPressed;
    }

    private double[] getSelectedBasket() {

        switch (basketState) {
            case LEFT:
                return new double[]{
                        Constants.Basket.LEFT_X,
                        Constants.Basket.LEFT_Y
                };

            case RIGHT:
                return new double[]{
                        Constants.Basket.RIGHT_X,
                        Constants.Basket.RIGHT_Y
                };

            default:
                return new double[]{
                        Constants.Basket.LEFT_X,
                        Constants.Basket.LEFT_Y
                };
        }
    }

    @Override
    public void runOpMode() {

        telemetry = new MultipleTelemetry(
                telemetry,
                FtcDashboard.getInstance().getTelemetry()
        );

        // Initialize PedroPathing and Pinpoint
        follower = org.firstinspires.ftc.teamcode.ToolBox.Pedro.Constants.create(hardwareMap);

        Pose startPose = new Pose(11, 11, Math.toRadians(0));
        follower.setPose(startPose);

        // Initialize mechanisms
        drivetrain = new Drivetrain(hardwareMap, telemetry);

        turret = new Turret(hardwareMap, telemetry, follower);
        shootingZone = new ShootingZone(telemetry);

        //shooter = new Shooter(hardwareMap);
        intake = new Intake(hardwareMap, telemetry);

        waitForStart();

        if (isStopRequested()) return;

        while (opModeIsActive()) {

            // Update Pinpoint localization
            follower.update();

            // Get heading directly from Pinpoint through PedroPathing
            double heading = follower.pose().heading();

            // Drivetrain
            drivetrain.update(
                    -gamepad1.left_stick_y,
                    gamepad1.left_stick_x,
                    gamepad1.right_stick_x,
                    heading,
                    gamepad1.dpad_up,
                    gamepad1.left_trigger
            );

            updateBasketSelection();

            double[] basket = getSelectedBasket();

            double basketX = basket[0];
            double basketY = basket[1];

//            Turret
            turret.update(
                    follower.pose(),
                    basketX,
                    basketY,
                    gamepad1.options,
                    gamepad1.y
            );

            // Shooter
            //shooter.update(
            //        follower.pose(),
            //        basketX,
            //        basketY
            //);

            // Intake
            intake.update(gamepad1.right_bumper);

            // Shooting zone
            shootingZone.update(follower.pose());

            telemetry.addData("Selected Basket", basketState);
            telemetry.addData("Basket X", basketX);
            telemetry.addData("Basket Y", basketY);
            telemetry.addData("Pinpoint Heading (rad)", heading);
            telemetry.addData("Pinpoint Heading (deg)", Math.toDegrees(heading));

            telemetry.update();
        }
    }
}
