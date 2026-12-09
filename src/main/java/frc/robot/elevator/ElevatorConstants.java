package frc.robot.elevator;

import edu.wpi.first.math.util.Units;

public final class ElevatorConstants {
  public static final int m0Id = 1;
  public static final int m1Id = 2;
  public static final int currentLimit = 40;

  public static final boolean m0Inverted = false;
  public static final boolean m1Opposed = true;

  public static final double gearRatio = 1.0;
  public static final double sprocketDiameter = Units.inchesToMeters(1.5);
  public static final double metersPerRotation = Math.PI * sprocketDiameter / gearRatio;

  public static final double kP = 0.1;
  public static final double kI = 0.0;
  public static final double kD = 0.0;
  public static final double kG = 0.0;

  public static final double minHeight = 0.0;
  public static final double maxHeight = 1.0;
  public static final double tolerance = 0.02;
}
