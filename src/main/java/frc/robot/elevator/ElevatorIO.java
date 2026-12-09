package frc.robot.elevator;

import org.littletonrobotics.junction.AutoLog;

public interface ElevatorIO {
  @AutoLog
  class ElevatorIOInputs { public double pos; }

  default void updateInputs(ElevatorIOInputs inputs) {}

  default void setPosition(double meters) {}
}
