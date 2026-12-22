package org.firstinspires.ftc.teamcode.Shooting;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.math.Pose;
import com.pedropathing.math.Velocity;
import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.ToolBox.PIDF;

import org.firstinspires.ftc.teamcode.Constants;

@Config
public class TurretNoZeroing {
    private DcMotorEx turretMotor;
    private Telemetry telemetry;
    private final PIDF pidf;
    private Follower follower;

    public enum ZeroingState {
        ZEROING,
        IDLE
    }


    private boolean resetPrevButton = false;
    private boolean aimEnabled = true;
    private boolean wasPressedAim = false;


    public TurretNoZeroing(HardwareMap hm, Telemetry telemetry, Follower follower) {
        this.telemetry = telemetry;
        this.follower = follower;

        turretMotor = hm.get(DcMotorEx.class, "turret");

        turretMotor.setMode(
                DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turretMotor.setMode(
                DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        turretMotor.setZeroPowerBehavior(
                DcMotor.ZeroPowerBehavior.BRAKE
        );

        pidf = new PIDF();
        pidf.reset();
        
        
    }

    public void update(Pose robotPose,
                       double goalX,
                       double goalY,
                       boolean resetButton,
                       boolean aimButton) {

        //το ρεσετ για να βρει το 0 με mechanical stop
        if (resetButton && !resetPrevButton) {

            turretMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

            turretMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

            pidf.reset();

        }
        resetPrevButton = resetButton;


        //Ayto aim on/off
        if (aimButton && !wasPressedAim) {
            aimEnabled = !aimEnabled;
        }
        wasPressedAim = aimButton;

        //gia to on off
        if (!aimEnabled) {
            turretMotor.setPower(0);
            return;
        }

        double robotX = robotPose.x();
        double robotY = robotPose.y();

        Velocity fieldVelocity = follower.velocity();
        double xVelocity = fieldVelocity.vx;
        double yVelocity = fieldVelocity.vy;
        double angularVelocity = fieldVelocity.omega;

        double speed = Math.hypot(fieldVelocity.vx, fieldVelocity.vy);

        double robotHeading = Math.toDegrees(
                robotPose.heading()
        );


        //apostash
        double dx = goalX - robotX;
        double dy = goalY - robotY;

        double distanceToGoal = Math.sqrt(dx * dx + dy * dy);

        double goalAngle = Math.toDegrees(
                Math.atan2(dy, dx)
        );

        double rotadj = 0;

        if (distanceToGoal > 0.001) { //failsafe an einai 0 kai koblarei
            rotadj = (dy * xVelocity - dx * yVelocity)
                    / (distanceToGoal * distanceToGoal);
        }



        double turretAngle = goalAngle - robotHeading;

        // nomizo to exoume etsi to phra apo persi to exo valei 150 - (-150) gia na mhn snaparei sto kalodio alla den eimai sigours pou paei thelei testing
        turretAngle = ((turretAngle + 180) % 360 + 360)
                % 360 - 180;

        double limitedAngle = Math.max(
                Constants.Turret.MIN_ANGLE,
                Math.min(Constants.Turret.MAX_ANGLE, turretAngle)
        );

        boolean canAimAtGoal =
                Math.abs(turretAngle - limitedAngle) < 0.001;

        int desiredPosition = (int) Math.round(
                (limitedAngle - Constants.Turret.CENTER_OFFSET)
                        * Constants.Turret.TICKS_PER_DEGREE
        );

        runPID(desiredPosition, rotadj);

        telemetry.addData("Robot X", robotX);
        telemetry.addData("Robot Y", robotY);
    }




    private void runPID(int desiredPosition, double rotadj) {

        int currentPosition = turretMotor.getCurrentPosition();

        double power = pidf.calculate(
                desiredPosition,
                currentPosition
        );

        double Fpower = power + (1*rotadj);
        //when testing for safety mace the constant of rotadj to 0 or smth low.
        //has to be not 0 ------to prosimo mporei na allaxei analogos me to pia pleura einai to thetiko tou turret, kai also to 0.1 einai h stathera

        turretMotor.setPower(Fpower);

        double error = desiredPosition - currentPosition;

        telemetry.addData("Turret Error (degrees)", error / Constants.Turret.TICKS_PER_DEGREE);
        telemetry.addData("Turret Power", power);
        telemetry.addData("Turret RotAdj", rotadj);
        telemetry.addData("Turret FPower", Fpower);
        telemetry.addData("Turret Desired Position", desiredPosition);
        telemetry.addData("Turret Current Position", currentPosition);
    }
}