package org.firstinspires.ftc.teamcode.util;

import com.acmerobotics.dashboard.config.Config;

import org.firstinspires.ftc.teamcode.util.control.Feedforward;
import org.firstinspires.ftc.teamcode.util.control.PID;
import org.firstinspires.ftc.teamcode.util.types.Pose;

@Config
public class Constants {

    @Config
    public static class Odometry {
        public static double pinpointX, pinpointY;
        public static double opticalX, opticalY, opticalH;
    }

    @Config
    public static class Control {
        public static PID velPIDX, velPIDY, velPIDH; // Robot-Relative Velocity PIDs
        public static PID pidX, pidY, pidH; // Robot-Relative Position PIDs
        public static Feedforward feedforwardX, feedforwardY, feedforwardH; // Robot-Relative Feedforwards
        public static double bezierResolution = 0.01;
    }

    @Config
    public static class Auto {
        public static double moveSpeed = 0.75;
    }

    @Config
    public static class Fusion {
        public static double xBaseAlpha, yBaseAlpha, headingBaseAlpha;
    }

    @Config
    public static class Mechanics {
        public static Pose maxAcceleration;
        public static Pose maxVelocity;
    }

    @Config
    public static class Joysticks {
        public static double expoRate;
    }
}
