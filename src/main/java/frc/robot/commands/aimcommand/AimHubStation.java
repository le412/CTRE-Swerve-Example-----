package frc.robot.commands.aimcommand;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.LimelightHelpers;
import frc.robot.subsystems.CommandSwerveDrivetrain;
import edu.wpi.first.apriltag.AprilTag;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;


public class AimHubStation extends SequentialCommandGroup {
   private final CommandSwerveDrivetrain swerve;
   private final LimelightHelpers limelight ;

   private  Pose2d robotpose, llPose, targerPose;

   private final int AprilTagID;
   //初始化當前位置(成為一個物件)

   public AimHubStation(CommandSwerveDrivetrain swerve){

   }
   double x =currentPose.getX();
   double y =currentPose.getY();
   double degree =currentPose.getRotation().getDegrees();
   
   private final Pose2d target = new Pose2d(10, 10, Rotation2d.fromDegrees(0));
   double distance = currentPose.getTranslation().getDistance(target.getTranslation());
   //計算機器目前位置到務標位置的距離
   //traslation是平移(不包含角度)

   double angleDifference = Math.abs(currentPose.getRotation().minus(target.getRotation()).getDegrees()); 

  public AimHubStation(CommandSwerveDrivetrain swerve,LimelightHelpers limelightHelpers) {
    this.swerve = swerve;
    addRequirements(swerve);
  }                                                                                                                                                         
  

  @Override
  public void initialize() {
  
    }

  @Override
  public void execute() {
    Pose2d currentPose = LimelightHelpers.getBotPose2d_wpiBlue("limelight");
    double xError = target.getX() - currentPose.getX();
    double yError = target.getY() - currentPose.getY();
    double rotationError = target.getRotation().minus(currentPose.getRotation()).getDegrees();
    distance = currentPose.getTranslation().getDistance(target.getTranslation());
    //計算機器目前位置到務標位置的距離
    //traslation是平移(不包含角度)
    double xSpeed = xError *0.5 ;
    double ySpeed = yError *0.5 ;
    double rotSpeed = rotationError *0.02 ;
    (swerve).drive(ySpeed, rotSpeed);

  }


  @Override
  public void end(boolean interrupted) {
    swerve.drive(0, 0);
  }


  @Override
  public boolean isFinished() {
    return  distance < 0.1 && Math.abs(angleDifference) < 2.0;
  }
}
