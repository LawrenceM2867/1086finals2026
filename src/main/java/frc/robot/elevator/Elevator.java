package frc.robot.elevator;

import static frc.robot.elevator.ElevatorConstants.*;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.littletonrobotics.junction.AutoLogOutput;
import org.littletonrobotics.junction.Logger;

public class Elevator extends SubsystemBase {
  private final ElevatorIO io;
  private final ElevatorIOInputsAutoLogged inputs = new ElevatorIOInputsAutoLogged();
  @AutoLogOutput private double goal = 0.0;

  public Elevator(ElevatorIO io) { this.io = io;}

  @Override
  public void periodic() {
    io.updateInputs(inputs);
    Logger.processInputs("Elevator", inputs);
  }

  public Command go(double meters) { return runOnce(() -> io.setPosition(meters)).andThen(Commands.waitUntil(this::done)); }

  public Command stop() { return runOnce(io::stop); }

  @AutoLogOutput
  public boolean done() { return Math.abs(inputs.positionMeters - goal) < tolerance; }
}
