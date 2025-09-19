// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;




import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.RollerConstants;

public class CANRollerSubsystem extends SubsystemBase {
  /** Creates a new ExampleSubsystem. */
   // talon oluşturma(kraken ile kullanılacak)
  private final TalonFX roller_talonfx;
  
  
  public CANRollerSubsystem() {
   roller_talonfx = new TalonFX(RollerConstants.ROLLER_MOTOR_ID); // Port ayarlama

  TalonFXConfiguration roller_config = new TalonFXConfiguration(); // config oluşturma
  
  roller_config.Voltage.PeakForwardVoltage = RollerConstants.ROLLER_MOTOR_VOLTAGE_COMP; // max extra artış ayarlanır
  roller_config.Voltage.PeakReverseVoltage = -RollerConstants.ROLLER_MOTOR_VOLTAGE_COMP; // max extra azalış ayarlanır

  roller_config.CurrentLimits.SupplyCurrentLimitEnable = true; // kontrol için
  roller_config.CurrentLimits.SupplyCurrentLimit = RollerConstants.ROLLER_MOTOR_CURRENT_LIMIT;  // uygulanacak hız

  roller_talonfx.getConfigurator().apply(roller_config); // config'i talona uygulama

  }

  /**
   * Example command factory method.
   *
   * @return a command
   */
  public Command exampleMethodCommand() {
    // Inline construction of command goes here.
    // Subsystem::RunOnce implicitly requires `this` subsystem.
    return runOnce(
        () -> {
          /* one-time action goes here */
        });
  }

  /**
   * An example method querying a boolean state of the subsystem (for example, a digital sensor).
   *
   * @return value of some boolean subsystem state, such as a digital sensor.
   */
  public boolean exampleCondition() {
    // Query some boolean state, such as a digital sensor.
    return false;
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  public void runRoller(double forward, double reverse) {
    roller_talonfx.set(forward - reverse); // rollerın dönmesini sağlar
  }
  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }
}
