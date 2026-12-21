
package org.firstinspires.ftc.teamcode.Shooting;

import com.pedropathing.math.Pose;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Shooter {

    private DcMotorEx shooterMotor;
    private Servo hoodServo;

    private double currentPower = 0;
    private double currentHoodPosition = 0;
    private double currentDistance = 0;

    // Format: {distance, motor power}
    private final double[][] wheelCalibration = {
            {40, 0.55},
            {50, 0.62},
            {60, 0.68},
            {70, 0.74},
            {80, 0.80},
            {90, 0.86},
            {100, 0.92},
            {110, 0.98}
            // endiktikes
    };

    // Format: {distance, servo position}
    private final double[][] hoodCalibration = {
            {40, 0.15},
            {50, 0.22},
            {60, 0.30},
            {70, 0.38},
            {80, 0.46},
            {90, 0.54},
            {100, 0.62},
            {110, 0.70}
            // endiktikes
    };


    public Shooter(HardwareMap hardwareMap) {

        shooterMotor = hardwareMap.get(
                DcMotorEx.class, "shooter");

        hoodServo = hardwareMap.get(
                Servo.class, "hood");
    }



    private double calculateDistance(
            Pose robotPose,
            double goalX,
            double goalY) {

        double robotX = robotPose.x();
        double robotY = robotPose.y();

        double dx = goalX - robotX;
        double dy = goalY - robotY;

        return Math.sqrt(dx * dx + dy * dy);
    }



    private double interpolate(
            double[][] calibration,
            double distance) {

        if (calibration.length < 2) {
            return 0;
        }

        if (distance <= calibration[0][0]) {
            return calibration[0][1];
        }

        int last = calibration.length - 1;

        if (distance >= calibration[last][0]) {
            return calibration[last][1];
        }

        for (int i = 0; i < last; i++) {

            double x1 = calibration[i][0];
            double y1 = calibration[i][1];

            double x2 = calibration[i + 1][0];
            double y2 = calibration[i + 1][1];

            if (distance >= x1 && distance <= x2) {

                double t = (distance - x1) / (x2 - x1);

                return y1 + t * (y2 - y1);
            }
        }

        return 0;
    }


    public void update(
            Pose robotPose,
            double basketX,
            double basketY) {

        currentDistance = calculateDistance(
                robotPose, basketX, basketY);

        currentPower = interpolate(
                wheelCalibration, currentDistance);

        currentHoodPosition = interpolate(
                hoodCalibration, currentDistance);

        shooterMotor.setPower(currentPower);

        hoodServo.setPosition(currentHoodPosition);
    }



    public void stop() {

        shooterMotor.setPower(0);
        currentPower = 0;
    }



    public double getWheelPower() {
        return currentPower;
    }

    public double getHoodPosition() {
        return currentHoodPosition;
    }

    public double getDistance() {
        return currentDistance;
    }
}
