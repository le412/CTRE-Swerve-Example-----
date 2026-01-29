// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import com.ctre.phoenix6.HootAutoReplay;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.smartdashboard.Field2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.math.estimator.SwerveDrivePoseEstimator;

public class Robot extends TimedRobot {
    private final Field2d m_Field2d = new Field2d();
    private final SwerveDriveKinematics getKinematics = new SwerveDriveKinematics(
    new Translation2d(0.32385, 0.32385), // 前左 
    new Translation2d(0.32385, -0.32385), //前右
    new Translation2d(-0.32385, 0.32385), //後左
    new Translation2d(-0.32385, -0.32385) //後右
    //x表前後，y表左右
    // 中心到各個輪子的距離(公尺)
  );
  private final Rotation2d rotation2d = new Rotation2d(0);
  private final SwerveModulePosition[] swerveModulePositions = new SwerveModulePosition[]
   { 
        new SwerveModulePosition(0, new Rotation2d(0)), // 前左  
        new SwerveModulePosition(0, new Rotation2d(0)), // 前右
        new SwerveModulePosition(0, new Rotation2d(0)), // 後左
        new SwerveModulePosition(0, new Rotation2d(0))  // 後右
    };
    //(輪子行走距離, 角度)
    //輪子到移動距離和角度初始值(目前是靜態的，改數字變動態)
  private Pose2d pose2d = new Pose2d();
  private final SwerveDrivePoseEstimator m_DrivePoseEstimator = new SwerveDrivePoseEstimator(getKinematics, rotation2d, swerveModulePositions, pose2d);
    
    private Command m_autonomousCommand;

    private final RobotContainer m_robotContainer;

    /* log and replay timestamp and joystick data */
    private final HootAutoReplay m_timeAndJoystickReplay = new HootAutoReplay()
        .withTimestampReplay()
        .withJoystickReplay();

    public Robot() {
        m_robotContainer = new RobotContainer();
    }

    @Override
    public void robotPeriodic() {
        try{
        LimelightHelpers.PoseEstimate mt2Result = 
        LimelightHelpers.getBotPoseEstimate_wpiBlue_MegaTag2("limelight");
        m_Field2d.setRobotPose(mt2Result.pose);
        SmartDashboard.putData(m_Field2d);
        }
        catch(Exception e1){
            System.out.println("failed");
        }
        try{
        LimelightHelpers.PoseEstimate mt2Result = 
        LimelightHelpers.getBotPoseEstimate_wpiBlue_MegaTag2("limelight");
        m_DrivePoseEstimator.addVisionMeasurement(mt2Result.pose, mt2Result.timestampSeconds);
        pose2d = m_DrivePoseEstimator.getEstimatedPosition();
        m_Field2d.setRobotPose(mt2Result.pose);
        SmartDashboard.putData(m_Field2d);
        }
        catch(Exception e2)
        {
            System.out.println("failed");
        }
        m_timeAndJoystickReplay.update();
        CommandScheduler.getInstance().run();
    }


    @Override
    public void disabledInit() {}

    @Override
    public void disabledPeriodic() {}

    @Override
    public void disabledExit() {}

    @Override
    public void autonomousInit() {
        m_autonomousCommand = m_robotContainer.getAutonomousCommand();

        if (m_autonomousCommand != null) {
            CommandScheduler.getInstance().schedule(m_autonomousCommand);
        }
    }

    @Override
    public void autonomousPeriodic() {}

    @Override
    public void autonomousExit() {}

    @Override
    public void teleopInit() {
        if (m_autonomousCommand != null) {
            CommandScheduler.getInstance().cancel(m_autonomousCommand);
        }
    }

    @Override
    public void teleopPeriodic() {}

    @Override
    public void teleopExit() {}

    @Override
    public void testInit() {
        CommandScheduler.getInstance().cancelAll();
    }

    @Override
    public void testPeriodic() {}

    @Override
    public void testExit() {}

    @Override
    public void simulationPeriodic() {}
}
