
package org.firstinspires.ftc.teamcode.Mechanisms;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.pedropathing.math.Pose;

public class ShootingZone {

    private static final double G1 = 1;
    private static final double T1 = 0.0;

    private static final double G2 = -1;
    private static final double T2 = 130.0;


    public static boolean isInside(Pose robotPose) {

        double x = robotPose.x();
        double y = robotPose.y();

        double line1 = G1 * x + T1;
        double line2 = G2 * x + T2;

        boolean checkLine1 = y <= line1;
        boolean checkLine2 = y <= line2;

        return checkLine1 && checkLine2;

    }
    public void update(Pose robotPose) {
        boolean inShootingZone = isInside(robotPose);
        telemetry.addData("In Shooting Zone", inShootingZone);
    }

}
