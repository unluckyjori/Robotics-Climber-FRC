// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.RelativeEncoder;

import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ClimberSubsystem extends SubsystemBase {
  /** Creates a new ExampleSubsystem. */

  // Rotation
  private final SparkMax rotationMotor;
  private final RelativeEncoder rotationEncoder;
  private final double rotationGearRatio;

  // Telescope left and right
  private final SparkMax telescopeMotor;
  private final RelativeEncoder telescopeEncoder;
  private final double telescopeGearRatio;


  public ClimberSubsystem(int rotationCanId, double rotationGearRatio, int telescopeCanId, double telescopeGearRatio) {

    // Rotation
    rotationMotor = new SparkMax(rotationCanId, MotorType.kBrushless);
    rotationEncoder = rotationMotor.getEncoder();
    this.rotationGearRatio = rotationGearRatio;

    // Telescope
    telescopeMotor = new SparkMax(telescopeCanId, MotorType.kBrushless);
    telescopeEncoder = telescopeMotor.getEncoder();
    this.telescopeGearRatio = telescopeGearRatio;
  }
// Fix thing here
  public double rotationGetAngle() {
    return rotationEncoder.getPosition() * 360.0 / rotationGearRatio;
  }

  public void rotationSetPower(double power) {
    rotationMotor.set(power);
  }

    public void pulleySetPower(double power) {
    telescopeMotor.set(power);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }
}
