package frc.robot.elevator;

import static frc.robot.elevator.ElevatorConstants.*;

import com.revrobotics.PersistMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

public class ElevatorIOSpark implements ElevatorIO {
  private final SparkMax m0 = new SparkMax(m0Id, MotorType.kBrushless);
  private final SparkMax m1 = new SparkMax(m1Id, MotorType.kBrushless);
  private final RelativeEncoder encoder = m0.getEncoder();
  private final SparkClosedLoopController controller = m0.getClosedLoopController();

  public ElevatorIOSpark() {
    var config = new SparkMaxConfig();
    config.idleMode(IdleMode.kBrake).smartCurrentLimit(currentLimit).inverted(false);
    config.encoder.positionConversionFactor(metersPerRotation);
    config.closedLoop.pid(kP, kI, kD).feedForward.kG(kG);
    m0.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    m1.configure(config.follow(m0, true), ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    encoder.setPosition(0.0);
  }

  @Override
  public void updateInputs(ElevatorIOInputs inputs) { inputs.pos = encoder.getPosition(); }

  @Override
  public void setPosition(double meters) { controller.setSetpoint(meters, ControlType.kPosition); }
}
