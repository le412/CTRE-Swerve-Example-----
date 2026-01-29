package frc.robot.subsystems;

import edu.wpi.first.apriltag.AprilTagFields;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Transform2d;
import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.LimelightHelpers;
import edu.wpi.first.wpilibj.smartdashboard.Field2d;
import edu.wpi.first.apriltag.AprilTagFields;
import edu.wpi.first.apriltag.AprilTagFieldLayout;

public class limelight extends SubsystemBase{
    NetworkTable table = NetworkTableInstance.getDefault().getTable("limelight");
    AprilTagFieldLayout fieldLayout = AprilTagFields.k2026RebuiltWelded.loadAprilTagLayoutField();
    public Field2d LL_pose;
    public static AprilTagFieldLayout fieldLayoutStatic = AprilTagFields.k2026RebuiltWelded.loadAprilTagLayoutField();
    public int TagID;
    public static boolean tag = false;
    public static Transform2d robotoffset;
    public Pose2d avgPose;

    public limelight(){
        LL_pose = new Field2d();
    }
    public boolean getTag(){
        TagID = (int) LimelightHelpers.getFiducialID("limelight");
        if (TagID == -1){
            return tag = false;
        }else 
            return tag = true;
    }
}    
public Pose2d getRobotPose2d(){
    TagID = (int) LimelightHelpers.getFiducialID("limelight");
    Pose2d pose1 = LimelightHelpers.getBotPose2d_wpiBlue("limelight");
    if (TagID != -1){
        return LimelightHelpers.getBotPose2d_wpiBlue("limelight");
    
    }
}

