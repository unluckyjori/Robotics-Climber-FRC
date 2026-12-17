// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.ClimberSubsystem;
import frc.robot.Constants.ClimberConstants;

/** An example command that uses an example subsystem. */
public class ArmRotate extends Command {
  private final ClimberSubsystem arm;
  boolean finishedRotation = false;
  double placeHolder = 360;
  boolean finishedExtention = false;
  String type = null;

  /**
   * Creates a new ExampleCommand.
   *
   * @param subsystem The subsystem used by this command.
   */
  public ArmRotate(ClimberSubsystem armCurrent, String type) {
    arm = armCurrent;
    addRequirements(arm);
    this.type = type;
  }

  // Activates rotation motor to move it torwards a angle
  public void activateRotation(double angle) {
    double error = angle - arm.rotationGetAngle();
    double power = MathUtil.clamp(
        error * 0.01, -ClimberConstants.kMaxMotorPower, ClimberConstants.kMaxMotorPower);
    arm.rotationSetPower(power);
  }

  // Activates the pulley motor to move it torwards a angle
  public void activatePulley(double angle) {
    double error = angle - arm.pulleyGetAngle();
    double power = MathUtil.clamp(
        error * 0.01, -ClimberConstants.kMaxMotorPower, ClimberConstants.kMaxMotorPower);
    arm.pulleySetPower(power);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    finishedRotation = false;
    finishedExtention = false;
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    if (type.equals("up")) {
      if (!finishedRotation) {
        activateRotation(ClimberConstants.kUprightAngleDegrees);
        if (Math.abs(arm.rotationGetAngle() - ClimberConstants.kUprightAngleDegrees)
            <= ClimberConstants.kAngleToleranceDegrees) {
          finishedRotation = true;
          arm.rotationSetPower(0);
        }
      } else if (!finishedExtention) {
        // Extends telescope into the extended position
        activatePulley(placeHolder);
        if (Math.abs(arm.pulleyGetAngle() - placeHolder) <= ClimberConstants.kAngleToleranceDegrees) {
          finishedExtention = true;
          arm.pulleySetPower(0);
        }
      }
    } else {
      if (!finishedExtention) {
        // Contracts the telescope into the contracted position
        activatePulley(0);
        if (Math.abs(arm.pulleyGetAngle()) <= ClimberConstants.kAngleToleranceDegrees) {
          finishedExtention = true;
          arm.pulleySetPower(0);
        }
      } else if (!finishedRotation) {
        activateRotation(0);
        if (Math.abs(arm.rotationGetAngle()) <= ClimberConstants.kAngleToleranceDegrees) {
          finishedRotation = true;
          arm.rotationSetPower(0);
        }
      }
    }
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    arm.rotationSetPower(0);
    arm.pulleySetPower(0);
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    if (finishedExtention && finishedRotation) {
      return true;
    } 
    else {
      return false;
    }
  }
}
