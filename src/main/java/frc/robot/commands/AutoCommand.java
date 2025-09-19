// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.CANDriveSubsystem;
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;

/** An example command that uses an example subsystem. */
public class AutoCommand extends Command {
  /**
   * Creates a new ExampleCommand.
   *
   * @param subsystem The subsystem used by this command.
   */

  CANDriveSubsystem driveSubsystem;
  private Timer timer;
  private double saniye = 1.0; // sürenin uzunluğu

  public AutoCommand(CANDriveSubsystem driveSubsystem) {
    // Use addRequirements() here to declare subsystem dependencies.
    this.driveSubsystem = driveSubsystem; // CANDrive sınıfının nesnesi
    timer = new Timer(); // süre oluşturma
    addRequirements(driveSubsystem); // bu komut çalışırken başka bir komut bu subsystem'ı kullanamaz
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    timer.restart(); // timer zaten çalışmıştı ve tekrar çalıştırmak istiyoruz.
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    // yaklaşık saniyede 50 kere çalışır ve döngü olarak tekrarlar
    
    driveSubsystem.driveArcade(0.5, 0.0); // yarım hızda istiyoruz.
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    // command bittiğinde bir kere çağırılır
    driveSubsystem.driveArcade(0.0, 0.0); // durdurma işlemi
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    // bitip bitmediğini kontrol etmek için
    return timer.get() >= saniye;
  }
}