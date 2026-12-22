
//THE IMU PROGRAM IS NOT USED IN ORDER TO AVOID ISSUES WITH THE CONTROL HUB. The cordinates direction  and other, are pulled from the pinpoint gobuilda with name "pinpoint".






//package org.firstinspires.ftc.teamcode.ToolBox;
//
//import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
//import com.qualcomm.robotcore.hardware.HardwareMap;
//import com.qualcomm.robotcore.hardware.IMU;
//
//import org.firstinspires.ftc.robotcore.external.Telemetry;
//import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
//
//public class RobotIMU {
//
//    private Telemetry telemetry;
//    private IMU imu;
//
//    public RobotIMU(HardwareMap hm, Telemetry telemetry){
//        this.telemetry = telemetry;
//
//        imu = hm.get(IMU.class, "pinpoint");
//
//        // Adjust the orientation parameters to match your robot
//        IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
//                RevHubOrientationOnRobot.LogoFacingDirection.LEFT, //RIGHT
//                RevHubOrientationOnRobot.UsbFacingDirection.DOWN)); //UP
//
//
//        // Without this, the REV Hub's orientation is assumed to be logo up / USB forward
//        imu.initialize(parameters);
//    }
//
//    public void resetYaw() {
//        //telemetry.addData("RESETTING CENTER", "");
//        imu.resetYaw();
//    }
//
//    public double getHeading() {
//        return imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
//    }
//}
