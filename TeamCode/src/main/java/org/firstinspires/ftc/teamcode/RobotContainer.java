package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.commands.drive.MecanumDriveRobotCentricCommand;
import org.firstinspires.ftc.teamcode.commands.drive.MecanumDriveVelocityControlRobotCentricCommand;
import org.firstinspires.ftc.teamcode.commands.odometry.UpdateOdometryCommand;
import org.firstinspires.ftc.teamcode.subsystems.GamepadSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.gamepad.JoystickSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.MecanumDriveSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.OdometrySubsystem;
import org.firstinspires.ftc.teamcode.util.Constants;

public class RobotContainer {

    public IntakeSubsystem intake;
    public MecanumDriveSubsystem driveTrain;
    public OdometrySubsystem odometry;
    public GamepadSubsystem gamepad1;
    public GamepadSubsystem gamepad2;

    public RobotContainer(HardwareMap map) {
        intake = new IntakeSubsystem(map);
        driveTrain = new MecanumDriveSubsystem(map);
        odometry = new OdometrySubsystem(map);
    }

    public void initGamepad(Gamepad gamepad) {
        if (gamepad1 != null) {
            gamepad1 = new GamepadSubsystem(gamepad);

            gamepad1.setJoystickExpos(Constants.Joysticks.expoRate,
                                      Constants.Joysticks.expoRate,
                                      Constants.Joysticks.expoRate);

        } else {
            gamepad2 = new GamepadSubsystem(gamepad);
        }
    }

    public void startOdometry() {
        odometry.setDefaultCommand(new UpdateOdometryCommand(odometry));
    }

    public void startDrive() {
        driveTrain.setDefaultCommand(new MecanumDriveRobotCentricCommand(driveTrain,
                                                                         () -> gamepad1.left_y(),
                                                                         () -> -gamepad1.right_x(),
                                                                         () -> gamepad1.left_x()));

//        driveTrain.setDefaultCommand(new MecanumDriveVelocityControlRobotCentricCommand(driveTrain,
//                odometry,
//                () -> gamepad1.left_y(),
//                () -> -gamepad1.right_x(),
//                () -> gamepad1.left_x(),
//                Constants.Mechanics.maxVelocity,
//                Constants.Control.feedforwardX,
//                Constants.Control.feedforwardH,
//                Constants.Control.feedforwardY,
//                Constants.Control.velPIDX,
//                Constants.Control.velPIDH,
//                Constants.Control.velPIDY));
    }
}
