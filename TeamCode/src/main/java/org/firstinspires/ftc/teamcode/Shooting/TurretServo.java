//ATTENTION: This is a turret program using servos NOT motors. It is for the V1 of the automatrons turret.
package org.firstinspires.ftc.teamcode.Shooting;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.math.Pose;
import com.pedropathing.math.Velocity;
import com.pedropathing.follower.Follower;

import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

@Config
public class TurretServo {

    private Servo turretServo;
    private Telemetry telemetry;
    private Follower follower;

    // Servo movement constants
    public static double MAX_ANGLE = 90;
    public static double MIN_ANGLE = -90;

    public static double SERVO_MIN_POSITION = 0.0;
    public static double SERVO_MAX_POSITION = 1.0;

    public static double CENTER_OFFSET = 0;

    // Servo control
    private double targetAngle = 0;
    private double targetPosition = 0.5;

    // Button states
    private boolean resetPrevButton = false;
    private boolean aimEnabled = true;
    private boolean wasPressedAim = false;

    public TurretServo(HardwareMap hm, Telemetry telemetry, Follower follower) {

        this.telemetry = telemetry;
        this.follower = follower;

        turretServo = hm.get(Servo.class, "rotary");

        turretServo.setPosition(0.5);
    }

    public void update(
            Pose robotPose,
            double goalX,
            double goalY,
            boolean resetButton,
            boolean aimButton) {

        if (resetButton && !resetPrevButton) {

            turretServo.setPosition(0.5);
            targetAngle = 0;
            targetPosition = 0.5;

            aimEnabled = false;
        }

        resetPrevButton = resetButton;

        if (aimButton && !wasPressedAim) {
            aimEnabled = !aimEnabled;
        }

        wasPressedAim = aimButton;

        if (!aimEnabled) {

            telemetry.addData("Turret Mode", "DISABLED");
            telemetry.addData("Servo Position", turretServo.getPosition());

            return;
        }

        double robotX = robotPose.x();
        double robotY = robotPose.y();

        Velocity fieldVelocity = follower.velocity();

        double xVelocity = fieldVelocity.vx;
        double yVelocity = fieldVelocity.vy;

        double robotHeading = Math.toDegrees(
                robotPose.heading()
        );

        double dx = goalX - robotX;
        double dy = goalY - robotY;

        double distanceToGoal = Math.hypot(dx, dy);

        double goalAngle = Math.toDegrees(
                Math.atan2(dy, dx)
        );

        double rotadj = 0;

        if (distanceToGoal > 0.001) {

            rotadj = (dy * xVelocity - dx * yVelocity)
                    / (distanceToGoal * distanceToGoal);
        }

        double turretAngle = goalAngle - robotHeading;

        turretAngle = ((turretAngle + 180) % 360 + 360)
                % 360 - 180;

        turretAngle += CENTER_OFFSET;

        double limitedAngle = Math.max(
                MIN_ANGLE,
                Math.min(MAX_ANGLE, turretAngle)
        );

        double position = SERVO_MIN_POSITION +
                (limitedAngle - MIN_ANGLE) *
                        (SERVO_MAX_POSITION - SERVO_MIN_POSITION) /
                        (MAX_ANGLE - MIN_ANGLE);

        targetAngle = limitedAngle;
        targetPosition = Math.max(
                SERVO_MIN_POSITION,
                Math.min(SERVO_MAX_POSITION, position)
        );

        turretServo.setPosition(targetPosition);

        telemetry.addData("Turret Mode", "AUTO AIM");
        telemetry.addData("Robot X", robotX);
        telemetry.addData("Robot Y", robotY);
        telemetry.addData("Robot Heading", robotHeading);

        telemetry.addData("Goal Angle", goalAngle);
        telemetry.addData("Turret Angle", turretAngle);
        telemetry.addData("Limited Angle", limitedAngle);

        telemetry.addData("Servo Position", targetPosition);
        telemetry.addData("Servo Current Position", turretServo.getPosition());

        telemetry.addData("Turret RotAdj", rotadj);
    }

    public void setAngle(double angle) {

        angle = Math.max(
                MIN_ANGLE,
                Math.min(MAX_ANGLE, angle)
        );

        targetAngle = angle;

        double position = SERVO_MIN_POSITION +
                (angle - MIN_ANGLE) *
                        (SERVO_MAX_POSITION - SERVO_MIN_POSITION) /
                        (MAX_ANGLE - MIN_ANGLE);

        targetPosition = Math.max(
                SERVO_MIN_POSITION,
                Math.min(SERVO_MAX_POSITION, position)
        );

        turretServo.setPosition(targetPosition);
    }

    public double getTargetAngle() {
        return targetAngle;
    }

    public double getTargetPosition() {
        return targetPosition;
    }

}
