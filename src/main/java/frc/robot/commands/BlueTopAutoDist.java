// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.Drivetrain;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;

public class BlueTopAutoDist extends SequentialCommandGroup {
  /**
   * Creates a new Autonomous Drive based on distance. This will drive out for a specified distance,
   * turn around and drive back.
   *
   * @param drivetrain The drivetrain subsystem on which this command will run
   */
  public BlueTopAutoDist(Drivetrain drivetrain) {
    addCommands(
        new DriveDistance(1, 3.5, drivetrain),
        new TurnDegrees(-1, 90, drivetrain),
        new DriveDistance(1, 38.7, drivetrain),
        new TurnDegrees(1, 90, drivetrain),
        new DriveDistance(1, 18.5, drivetrain));
  }
}
