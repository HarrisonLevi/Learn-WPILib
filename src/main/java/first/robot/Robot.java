// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import first.robot.subsystems.indexerSubsystem ;

import org.wpilib.command3.Scheduler;
import org.wpilib.command3.button.CommandXboxController;
import org.wpilib.framework.OpModeRobot;


public class Robot extends OpModeRobot {
  public final indexerSubsystem indexerSubsystem = new indexerSubsystem();


  public Robot() {}
  public final CommandXboxController driverController = new CommandXboxController(0);

  @Override
  public void driverStationConnected() {}

  @Override
  public void robotPeriodic() {
    Scheduler.getDefault().run();
  }
}
