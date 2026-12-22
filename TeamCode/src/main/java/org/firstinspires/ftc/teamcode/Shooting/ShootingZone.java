
package org.firstinspires.ftc.teamcode.Shooting;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Constants;

import com.pedropathing.math.Pose;

public class ShootingZone {

    private Telemetry telemetry;

    // Constructor
    public ShootingZone(Telemetry telemetry) {
        this.telemetry = telemetry;
    }

    public static boolean isInside(Pose robotPose) {

        double x = robotPose.x();
        double y = robotPose.y();

        double line1 =
                Constants.ShootingZone.G1 * x
                        + Constants.ShootingZone.T1;

        double line2 =
                Constants.ShootingZone.G2 * x
                        + Constants.ShootingZone.T2;

        boolean checkLine1 = y <= line1;
        boolean checkLine2 = y <= line2;

        return checkLine1 && checkLine2;
    }

    public void update(Pose robotPose) {

        boolean inShootingZone = isInside(robotPose);

        telemetry.addData("[ShootingZone] In Shooting Zone", inShootingZone);
        telemetry.addData("[ShootingZone] X", robotPose.x());
        telemetry.addData("[ShootingZone] Y", robotPose.y());
    }
}
