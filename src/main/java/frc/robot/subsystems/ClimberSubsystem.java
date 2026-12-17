// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ClimberConstants;

public class ClimberSubsystem extends SubsystemBase {

  // Rotation
  private final TalonFX rotationMotor;
  private final double rotationGearRatio;

  // Telescope left and right
  private final TalonFX telescopeMotor;
  private final double telescopeGearRatio;
  public int position;


  public ClimberSubsystem(int rotationCanId, double rotationGearRatio, int telescopeCanId, double telescopeGearRatio) {

    // Rotation
    rotationMotor = new TalonFX(rotationCanId);
    rotationMotor.setNeutralMode(NeutralModeValue.Brake);
    this.rotationGearRatio = rotationGearRatio;

    // Telescope
    telescopeMotor = new TalonFX(telescopeCanId);
    telescopeMotor.setNeutralMode(NeutralModeValue.Brake);
    this.telescopeGearRatio = telescopeGearRatio;
  }

  // Gets the angle for the rotation motor
  public double rotationGetAngle() {
    return rotationMotor.getPosition().getValueAsDouble() * 360.0 / rotationGearRatio;
  }
  
  // Gets the angle for the telescope motor
  public double pulleyGetAngle() {
    return telescopeMotor.getPosition().getValueAsDouble() * 360.0 / telescopeGearRatio;
  }

  // Sets the power for the rotation motor
  public void rotationSetPower(double power) {
    rotationMotor.set(power);
  }
  
  // Sets the power for the telescope motor
  public void pulleySetPower(double power) {
    telescopeMotor.set(power);
  }

  public int getPosition() {
    return position;
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    if (Math.abs(rotationGetAngle() - ClimberConstants.kUprightAngleDegrees)
        <= ClimberConstants.kAngleToleranceDegrees) {
      position = 1;
    } else {
      position = 0;
    }

  }

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }
}
// jewdan pascal
