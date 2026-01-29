// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static edu.wpi.first.units.Units.*;

import com.ctre.phoenix6.swerve.SwerveModule.DriveRequestType;
import com.ctre.phoenix6.swerve.SwerveRequest;

import com.pathplanner.lib.auto.NamedCommands;
import com.pathplanner.lib.auto.AutoBuilder;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
<<<<<<< HEAD
//import edu.wpi.first.math.geometry.Translation2d;
//import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
//import edu.wpi.first.math.kinematics.SwerveModulePosition;
//import edu.wpi.first.wpilibj.smartdashboard.Field2d;
=======
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
>>>>>>> aeaf0682552d094c47bfa4b1b00d7a2e13977c9a
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.PrintCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.RobotModeTriggers;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.generated.TunerConstants;
import frc.robot.subsystems.CommandSwerveDrivetrain;

public class RobotContainer {

    private double MaxSpeed = 0.7 * TunerConstants.kSpeedAt12Volts.in(MetersPerSecond); 
    // 設置最大平移速度，in(MetersPerSecond):換單位
    private double MaxAngularRate = RotationsPerSecond.of(0.75).in(RadiansPerSecond); 
    // 設置最大旋轉速度 (一秒鐘3/4圈)，in(RadiansPerSecond):換單位(弧度)

    private final SwerveRequest.FieldCentric drive = new SwerveRequest.FieldCentric()
        .withDeadband(MaxSpeed * 0.1).withRotationalDeadband(MaxAngularRate * 0.1) // 設定10%的死區(降低搖桿靈敏度)
        .withDriveRequestType(DriveRequestType.OpenLoopVoltage); // 根據你搖桿推的幅度給電壓
    private final SwerveRequest.SwerveDriveBrake brake = new SwerveRequest.SwerveDriveBrake(); //讓四個輪子排成x型，推不動(煞車)
    private final SwerveRequest.PointWheelsAt point = new SwerveRequest.PointWheelsAt(); //讓所有輪子轉到同一方向

    private final Telemetry logger = new Telemetry(MaxSpeed);  //收集數據，回傳電腦

    private final CommandXboxController joystick = new CommandXboxController(0);

    public final CommandSwerveDrivetrain drivetrain = TunerConstants.createDrivetrain();
    //本體是drivetrain

    // Creates a Chooser with PP Autos
    private final SendableChooser<Command> ppChooser = AutoBuilder.buildAutoChooser();

    public RobotContainer() {
        // An example of registering commands
        NamedCommands.registerCommand("Test", new PrintCommand("Testing NamedCommand"));
        // Puts the Chooser to SmartDashboard
        SmartDashboard.putData("Auto Chooser", ppChooser);

        configureBindings();
    }

    private void configureBindings() {
        
        drivetrain.setDefaultCommand(
            drivetrain.applyRequest(() ->
                drive.withVelocityX(-joystick.getLeftY() * MaxSpeed) // 座標x是前後，座標Y是左右 //左邊搖桿前後動，機器可以前後動
                    .withVelocityY(-joystick.getLeftX() * MaxSpeed)  // 搖桿X是左右，搖桿Y是前後 //左邊搖桿左右動，機器可以左右動(平移)
                    .withRotationalRate(-joystick.getRightX() * MaxAngularRate) // 右邊搖桿左右動，可以控制旋轉速度
            )
        );
        //左搖桿控制移動方向，右搖桿控制旋轉方向

        final var idle = new SwerveRequest.Idle();
        RobotModeTriggers.disabled().whileTrue(
            drivetrain.applyRequest(() -> idle).ignoringDisable(true)
        );

        joystick.a().whileTrue(drivetrain.applyRequest(() -> brake)); //按a煞車
        joystick.b().whileTrue(drivetrain.applyRequest(() ->
            point.withModuleDirection(new Rotation2d(-joystick.getLeftY(), -joystick.getLeftX()))
        ));
        //按b推左搖桿輪子會一起轉向

<<<<<<< HEAD
        joystick.back().and(joystick.y()).whileTrue(drivetrain.sysIdDynamic(Direction.kForward)); //back按鍵+Y按鍵=開始測試(往前的最大速度)
        joystick.back().and(joystick.x()).whileTrue(drivetrain.sysIdDynamic(Direction.kReverse)); //back按鍵+X按鍵=開始測試(往後的最大速度) Dynamic(動態測試)
        joystick.start().and(joystick.y()).whileTrue(drivetrain.sysIdQuasistatic(Direction.kForward)); //start+Y按鍵=測試最大靜摩擦 Quasistatic(準靜態測試)
        joystick.start().and(joystick.x()).whileTrue(drivetrain.sysIdQuasistatic(Direction.kReverse)); //start+X按鍵=測試另一個方向的最大靜摩擦

=======
        // Reset the field-centric heading on left bumper press.
>>>>>>> aeaf0682552d094c47bfa4b1b00d7a2e13977c9a
        joystick.leftBumper().onTrue(drivetrain.runOnce(() -> {
            drivetrain.resetPose(new Pose2d());
            drivetrain.seedFieldCentric();
        }));
        //按下BP按鍵，可以回正

        drivetrain.registerTelemetry(logger::telemeterize);
        //將logger連到drivetrain
    }

    public Command getAutonomousCommand() {
<<<<<<< HEAD
        final var idle = new SwerveRequest.Idle();
        return Commands.sequence(
            drivetrain.runOnce(() -> drivetrain.seedFieldCentric(Rotation2d.kZero)),
           
            drivetrain.applyRequest(() ->
                drive.withVelocityX(0.5)
                    .withVelocityY(0)
                    .withRotationalRate(0)
            )
            .withTimeout(5.0),
            // Finally idle for the rest of auton
            drivetrain.applyRequest(() -> idle)
        );
=======
        // Run selected auto
        return ppChooser.getSelected();
>>>>>>> aeaf0682552d094c47bfa4b1b00d7a2e13977c9a
    }
}
