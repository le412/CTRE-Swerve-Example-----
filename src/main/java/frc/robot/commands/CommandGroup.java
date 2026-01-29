
package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
//import edu.wpi.first.wpilibj2.command.Subsystem;
import frc.robot.subsystems.CommandSwerveDrivetrain;
//import edu.wpi.first.wpilibj2.command.InstantCommand;
//import frc.robot.subsystems.CommandSwerveDrivetrain;

public class CommandGroup extends SequentialCommandGroup {
  public CommandGroup(CommandSwerveDrivetrain swerve) {

  addCommands(
    );

  //要執行的指令加在這，可以加無限多的指令
    
  }

}
