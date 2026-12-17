// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants.ClimberConstants;
import frc.robot.subsystems.ClimberSubsystem;

/** An example command that uses an example subsystem. */
public class ArmClimb extends Command {
  private final ClimberSubsystem arm;
  double placeHolder = 360;
  boolean finishedExtention = false;
  String type = null;

  /**
   * Creates a new ExampleCommand.
   * 
   * @param subsystem The subsystem used by this command.
   */
  public ArmClimb(ClimberSubsystem armCurrent, String type) {
    arm = armCurrent;
    addRequirements(arm);
    this.type = type;
  }
  
  public void activatePulley(double angle) {
    double error = angle - arm.pulleyGetAngle();
    double power = MathUtil.clamp(
        error * 0.01, -ClimberConstants.kMaxMotorPower, ClimberConstants.kMaxMotorPower);
    arm.pulleySetPower(power);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    finishedExtention = false;
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    if (arm.getPosition() == 0) {
      finishedExtention = true;
      arm.pulleySetPower(0);
      return;
    }

    // Retract to pull up; extend to push down.
    double targetAngle = type.equals("pull") ? 0 : placeHolder;
    if (Math.abs(arm.pulleyGetAngle() - targetAngle)
        <= ClimberConstants.kAngleToleranceDegrees) {
      finishedExtention = true;
      arm.pulleySetPower(0);
    } else {
      activatePulley(targetAngle);
    }
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    arm.pulleySetPower(0);
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return finishedExtention;
  }
}
