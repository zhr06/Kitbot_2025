// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.CANDriveSubsystem;


import java.util.function.DoubleSupplier;


import edu.wpi.first.wpilibj2.command.Command;

/** An example command that uses an example subsystem. */
public class DriveCommand extends Command {
  
  /**
     * Creates a new ExampleCommand.
     *
     * @param subsystem The subsystem used by this command.
     */


     private final DoubleSupplier x_speed;
     private final DoubleSupplier z_rotation;
     private final CANDriveSubsystem driveSubsystem;

  public DriveCommand(DoubleSupplier x_speed, DoubleSupplier z_rotation, CANDriveSubsystem driveSubsystem) {
      // Use addRequirements() here to declare subsystem dependencies.
      
    this.x_speed = x_speed; // parametre oluşturma
    this.z_rotation = z_rotation;
    this.driveSubsystem = driveSubsystem;

    addRequirements(this.driveSubsystem); // bu kod varken başka komut driveSubsystem kullanamaz


  }



// Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {

    driveSubsystem.driveArcade(x_speed.getAsDouble(), z_rotation.getAsDouble()); //Joystick’ten  alınan ileri geri ve dönüş 
    // değerlerini candrivesubsystem'a gönderip, robotu arcade drive  sürüyor.
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    
    // Return false to indicate that this command never ends. It can be interrupted
    // by another command needing the same subsystem.
    return false;
  }
}
