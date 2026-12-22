
package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.config.Config;

@Config
public class Constants {

    public static class Basket {

        public static double LEFT_X = 45.0;
        public static double LEFT_Y = 45.0;
        public static double RIGHT_X = 95.0;
        public static double RIGHT_Y = 45.0;
    }



    public static class Turret {

        public static final double TICKS_PER_DEGREE = 6.5;
        public static final double CENTER_OFFSET = 156.0;
        public static final double CENTER_OFFSET_0 = 0;

        public static final double MAX_ANGLE = 60.0;
        public static final double MIN_ANGLE = -60.0;

        public static final double ZEROING_POWER = 0.003;
        public static final double STALL_CURRENT = 2.0;
        public static final long STALL_TIME_MS = 200;
    }



    public static class Shooter {
        //to φορματ ειναι αυτο που ειναι commend kai sta dio den exei []
        // {distance, motor power}
        public static final double[][] WHEEL_CALIBRATION = {
                {40, 0.55},
                {50, 0.62},
                {60, 0.68},
                {70, 0.74},
                {80, 0.80},
                {90, 0.86},
                {100, 0.92},
                {110, 0.98}
        };

        // {distance, hood position}
        public static final double[][] HOOD_CALIBRATION = {
                {40, 0.15},
                {50, 0.22},
                {60, 0.30},
                {70, 0.38},
                {80, 0.46},
                {90, 0.54},
                {100, 0.62},
                {110, 0.70}
        };
    }



    public static class ShootingZone {

        public static final double G1 = 1.0;
        public static final double T1 = 0.0;

        public static final double G2 = -1.0;
        public static final double T2 = 130.0;
    }

}
