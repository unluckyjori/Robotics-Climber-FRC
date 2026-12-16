// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.ClimberSubsystem;
import frc.robot.Constants.ClimberConstants;

/** Rotates the arm manually while the command is scheduled. */
public class ArmManual extends Command {
  private static final double kManualPower = ClimberConstants.kMaxMotorPower;
  private final ClimberSubsystem arm;
  private final double power;

  /**
   * Creates a manual rotation command.
   *
   * @param armCurrent The arm to rotate.
   * @param type The rotation direction: "up" or "down".
   */
  public ArmManual(ClimberSubsystem armCurrent, String type) {
    if ("up".equals(type)) {
      power = kManualPower;
    } else {
      power = -kManualPower;
    }
    arm = armCurrent;
    addRequirements(arm);
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    arm.rotationSetPower(power);
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    arm.rotationSetPower(0);
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
