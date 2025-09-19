// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.Constants.RollerConstants;
import frc.robot.Constants.RollerConstants.OperatorConstants;
import frc.robot.commands.AutoCommand;
import frc.robot.commands.DriveCommand;
import frc.robot.commands.RollerCommand;
import frc.robot.subsystems.CANDriveSubsystem;
import frc.robot.subsystems.CANRollerSubsystem;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  // The robot's subsystems and commands are defined here...
  
    // Robotun subsystemları
  private final CANDriveSubsystem driveSubsystem = new CANDriveSubsystem();
  private final CANRollerSubsystem rollerSubsystem = new CANRollerSubsystem();

  // Replace with CommandPS4Controller or CommandJoystick if needed
  private final CommandXboxController driverController =
      new CommandXboxController(OperatorConstants.DRIVER_CONTROLLER_PORT);
  

  
  // Joystickteki tuşları kullanmak için USB hangi portuna bağlı olduunu gösterir
  private final CommandXboxController operatorController = new CommandXboxController(OperatorConstants.OPERATOR_CONTROLLER_PORT);
  

    // Otonomda hangi komutu çalıştıracağımızı seçmek için
    private final SendableChooser<Command> autoChooser = new SendableChooser<>();
        
    
    
    
    
      /** The container for the robot. Contains subsystems, OI devices, and commands. */
      public RobotContainer() {
        // Configure the trigger bindings
        configureBindings();
    
        autoChooser.setDefaultOption("Autonomous", new AutoCommand(driveSubsystem)); // Otonomda çalışacak komut drivesubsystem seçildi
      }
    
      /**
       * Use this method to define your trigger->command mappings. Triggers can be created via the
       * {@link Trigger#Trigger(java.util.function.BooleanSupplier)} constructor with an arbitrary
       * predicate, or via the named factories in {@link
       * edu.wpi.first.wpilibj2.command.button.CommandGenericHID}'s subclasses for {@link
       * CommandXboxController Xbox}/{@link edu.wpi.first.wpilibj2.command.button.CommandPS4Controller
       * PS4} controllers or {@link edu.wpi.first.wpilibj2.command.button.CommandJoystick Flight
       * joysticks}.
       */
      private void configureBindings() {
           
        
        operatorController.a()
        .whileTrue(new RollerCommand(() -> RollerConstants.ROLLER_EJECT_VALUE, () -> 0, rollerSubsystem)); // a tuşu basılı olduğu sürece
        // roller subsystem komutu roller eject value hızında çalışır.
    
        
        driveSubsystem.setDefaultCommand(new DriveCommand( // başka bir komut bunu drivesubsystem'i kullanmıyorsa hep bu kullanıyor
        //  Robot her zaman joystick girdilerini okuyarak arcade drive yapıyor.    
        () -> -driverController.getLeftY() * 
            (driverController.getHID().getRightBumperButton() ? 1 : 0.5),  // Sağ bumpera basılmadığında hız yüzde 50'ye sınırlanıyor 
        () -> -driverController.getRightX(), // Sağ bumper basılıyken tam hız sürüşe geçiliyor.
        driveSubsystem));

        rollerSubsystem.setDefaultCommand(new RollerCommand( // başka bir komut bunu rollersubsystem'i kullanmıyorsa hep bu kullanıyor
          () -> operatorController.getRightTriggerAxis(), // değer okuyo
          () -> operatorController.getLeftTriggerAxis(), // değer okuyo
          rollerSubsystem));

  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    // An example command will be run in autonomous
    return autoChooser.getSelected();
  }
}
