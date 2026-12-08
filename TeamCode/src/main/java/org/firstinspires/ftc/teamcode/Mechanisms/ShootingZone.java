
package org.firstinspires.ftc.teamcode.Mechanisms;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import com.pedropathing.math.Pose;

public class ShootingZone {

    private Telemetry telemetry;

    private static final double G1 = 1;
    private static final double T1 = 0.0;

    private static final double G2 = -1;
    private static final double T2 = 130.0;

    // Constructor
    public ShootingZone(Telemetry telemetry) {
        this.telemetry = telemetry;
    }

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

        telemetry.addData("[ShootingZone] In Shooting Zone", inShootingZone);
        telemetry.addData("[ShootingZone] X", robotPose.x());
        telemetry.addData("[ShootingZone] Y", robotPose.y());
    }
}
