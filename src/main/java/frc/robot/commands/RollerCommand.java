// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import java.util.function.DoubleSupplier;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.CANRollerSubsystem;

/** An example command that uses an example subsystem. */
public class RollerCommand extends Command {
    
    private final DoubleSupplier forward;
    private final DoubleSupplier reverse;
    private final CANRollerSubsystem rollerSubsystem;
  
    public RollerCommand(DoubleSupplier forward, DoubleSupplier reverse, CANRollerSubsystem rollerSubsystem) {
      
      this.forward = forward;
      this.reverse = reverse;
      this.rollerSubsystem = rollerSubsystem;
  
      addRequirements(this.rollerSubsystem);// bu kod varken başka komut rollerSubsystem kullanamaz

  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {

    rollerSubsystem.runRoller(forward.getAsDouble(), reverse.getAsDouble()); // İleri ve ters değişkenlerini alıp
    // canrollersubsystem'a gidiyor ve roller dönüyor.
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
