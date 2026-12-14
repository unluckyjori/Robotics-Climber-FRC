// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.ClimberSubsystem;

/** An example command that uses an example subsystem. */
public class armRotate extends Command {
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
  public armRotate(ClimberSubsystem armCurrent, String type) {
    arm = armCurrent;
    addRequirements(arm);
    this.type = type;
  }

  public void activateRotation(double angle) {
    double error = angle - arm.rotationGetAngle();
    double power = MathUtil.clamp(error * 0.01, -0.2, 0.2);
    arm.rotationSetPower(power);
  }

  public void activatePulley(double angle) {
    double error = angle - arm.rotationGetAngle();
    double power = MathUtil.clamp(error * 0.01, -0.2, 0.2);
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
        activateRotation(90);
        if (arm.rotationGetAngle() == 90) {
          finishedRotation = true;
          arm.rotationSetPower(0);
        }
      } else if (!finishedExtention) {
        // Extends telescope into the extended position
        activatePulley(placeHolder);
        if (arm.rotationGetAngle() == placeHolder) {
          finishedExtention = true;
        }
      }
    } else {
      if (!finishedExtention) {
        // Contracts the telescope into the contracted position
        activatePulley(0);
        if (arm.rotationGetAngle() == 0) {
          finishedExtention = true;
        }
      } else if (!finishedRotation) {
        activateRotation(0);
        if (arm.rotationGetAngle() == 0) {
          finishedRotation = true;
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
