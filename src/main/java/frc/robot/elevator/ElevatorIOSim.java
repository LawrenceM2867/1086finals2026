package frc.robot.elevator;

import static frc.robot.elevator.ElevatorConstants.*;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.wpilibj.simulation.ElevatorSim;

public class ElevatorIOSim implements ElevatorIO {
  private final ElevatorSim sim = new ElevatorSim(DCMotor.getNEO(2), gearRatio, carriageMass, sprocketDiameter / 2.0, minHeight, maxHeight, true, minHeight);
  private final PIDController pid = new PIDController(kP, kI, kD);

  @Override
  public void updateInputs(ElevatorIOInputs inputs) {
    sim.setInputVoltage(pid.calculate(sim.getPositionMeters()) * 12.0 + kG);
    sim.update(0.02);
    inputs.pos = sim.getPositionMeters();
  }

  @Override
  public void setPosition(double meters) { pid.setSetpoint(meters); }
}