//
//package org.firstinspires.ftc.teamcode.Shooting;
//
//import com.pedropathing.math.Pose;
//
//import com.qualcomm.robotcore.hardware.DcMotorEx;
//import com.qualcomm.robotcore.hardware.Servo;
//import com.qualcomm.robotcore.hardware.HardwareMap;
//
//import org.firstinspires.ftc.teamcode.Constants;
//
//public class Shooter {
//
//    private DcMotorEx shooterMotor;
//    private Servo hoodServo;
//
//    private double currentPower = 0;
//    private double currentHoodPosition = 0;
//    private double currentDistance = 0;
//
//    // Format: {distance, motor power}
//    private final double[][] wheelCalibration =
//            Constants.Shooter.WHEEL_CALIBRATION;
//
//    private final double[][] hoodCalibration =
//            Constants.Shooter.HOOD_CALIBRATION;
//
//
//    public Shooter(HardwareMap hardwareMap) {
//
//        shooterMotor = hardwareMap.get(
//                DcMotorEx.class, "shooter");
//
//        hoodServo = hardwareMap.get(
//                Servo.class, "hood");
//    }
//
//
//
//    private double calculateDistance(
//            Pose robotPose,
//            double goalX,
//            double goalY) {
//
//        double robotX = robotPose.x();
//        double robotY = robotPose.y();
//
//        double dx = goalX - robotX;
//        double dy = goalY - robotY;
//
//        return Math.sqrt(dx * dx + dy * dy);
//    }
//
//
//
//    private double interpolate(
//            double[][] calibration,
//            double distance) {
//
//        if (calibration.length < 2) {
//            return 0;
//        }
//
//        if (distance <= calibration[0][0]) {
//            return calibration[0][1];
//        }
//
//        int last = calibration.length - 1;
//
//        if (distance >= calibration[last][0]) {
//            return calibration[last][1];
//        }
//
//        for (int i = 0; i < last; i++) {
//
//            double x1 = calibration[i][0];
//            double y1 = calibration[i][1];
//
//            double x2 = calibration[i + 1][0];
//            double y2 = calibration[i + 1][1];
//
//            if (distance >= x1 && distance <= x2) {
//
//                double t = (distance - x1) / (x2 - x1);
//
//                return y1 + t * (y2 - y1);
//            }
//        }
//
//        return 0;
//    }
//
//
//    public void update(
//            Pose robotPose,
//            double basketX,
//            double basketY) {
//
//        currentDistance = calculateDistance(
//                robotPose, basketX, basketY);
//
//        currentPower = interpolate(
//                wheelCalibration, currentDistance);
//
//        currentHoodPosition = interpolate(
//                hoodCalibration, currentDistance);
//
//        shooterMotor.setPower(currentPower);
//
//        hoodServo.setPosition(currentHoodPosition);
//    }
//
//
//
//    public void stop() {
//
//        shooterMotor.setPower(0);
//        currentPower = 0;
//    }
//
//
//
//    public double getWheelPower() {
//        return currentPower;
//    }
//
//    public double getHoodPosition() {
//        return currentHoodPosition;
//    }
//
//    public double getDistance() {
//        return currentDistance;
//    }
//}
