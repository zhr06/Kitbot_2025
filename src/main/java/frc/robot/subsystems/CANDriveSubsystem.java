// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.DriverConstants;


public class CANDriveSubsystem extends SubsystemBase {
  /** Creates a new ExampleSubsystem. */
  private final SparkMax leftfront;
  private final SparkMax leftback;
  private final SparkMax rightfront;
  private final SparkMax rightback;

  private final DifferentialDrive drive;




  
  public CANDriveSubsystem() {
    leftfront = new SparkMax(DriverConstants.LEFT_FRONT_ID, MotorType.kBrushless); // brushed motorlar oluşturma
    leftback = new SparkMax(DriverConstants.LEFT_BACK_ID, MotorType.kBrushless);
    rightfront = new SparkMax(DriverConstants.RIGHT_FRONT_ID, MotorType.kBrushless);
    rightback = new SparkMax(DriverConstants.RIGHT_BACK_ID, MotorType.kBrushless);


    drive = new DifferentialDrive(leftfront, rightfront); // differential drive oluşturma

    leftfront.setCANTimeout(250); // Roborio ile Spark arasında 250 milisaniyeden fazla zaman aşımı olursa hata verir.
    rightfront.setCANTimeout(250);
    leftback.setCANTimeout(250);
    rightback.setCANTimeout(250);

    // Config, Sparklara yüklenecek tüm ayarları içinde barındıran paket. 
    SparkMaxConfig spark_config = new SparkMaxConfig(); // Tüm parametreler burada toplanır.
    
    // motor kontrolcüsü, voltaj düşse bile motora verilen çıkışı sabit 12V’a göre ölçekler.
    spark_config.voltageCompensation(12); // Örnek eğer 6V verilmek isteniyorsa akü 12V iken %50 güç gönderir,
    // ama akü 10V’a düştüyse otomatik olarak %60 göndererek yine 6V elde etmeye çalışır.
    
    
    spark_config.smartCurrentLimit(DriverConstants.DRIVE_MOTOR_CURRENT_LIMIT); // Motorun max akımını sınırlandırır.

    
    spark_config.follow(leftfront); // config, leftfront'u takip edecek.
    
    // leftback'a config uygulanıyor. Yani leftback, leftfront'u takip edecek.
    leftback.configure(spark_config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    // ResetMode.kResetSafeParameters: Motoru güvenli bir şekilde resetle. Bu sayede robot her çalıştığında güvenli parametrelerle başlar.
    // Tehlikeli parametreler silinir ama kalıcı ve kimlik bilgileri korunur.
    // PersistMode.kPersistParameters: Ayarları kalıcı yap, robot reset atsa bile Spark Max içinde saklanır.

    // Aynı işlemler sağ taraf için
    spark_config.follow(rightfront);
    rightback.configure(spark_config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    
    // Amacı GÜVENLİK
    // Artık o spark bağımsız çalışacak
    spark_config.disableFollowerMode();
    
    // rightback'a yapılan işlemler rightfront'a da yapılıyor.
    rightfront.configure(spark_config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    // dönüş yönünü tersine çevirir. Robotun ileri gitmesi için iki taraftaki tekerleklerin aynı yönde dönmesi lazım. 
    // Ama drivetrain yapısı gereği bir taraf ileri, diğer taraf arkaya döner bu yüzden bir taraf ters çevirlir.
    spark_config.inverted(true);
    
    // Bu invert ayarına da leftfront'a uygular.
    leftfront.configure(spark_config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);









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
  public void driveArcade(double x_speed, double z_rotation) {
    drive.arcadeDrive(x_speed, z_rotation); // Arcade drive gösterimi, hız ve dönüş(açı)
  }
  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }
}