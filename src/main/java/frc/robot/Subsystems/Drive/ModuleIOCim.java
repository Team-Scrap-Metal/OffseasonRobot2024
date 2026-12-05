package frc.robot.subsystems.Drive;

// import com.ctre.phoenix.motorcontrol.NeutralMode ;

import com.ctre.phoenix.motorcontrol.can.WPI_VictorSPX;

/** Runs an Individual Real Module with all Motors as Neos */
public class ModuleIOCIM implements ModuleIO {
  private final WPI_VictorSPX driveVictorSPXR;
  private final WPI_VictorSPX driveVictorSPXL;
  public ModuleIOCIM () {
    System.out.println("[Init] Creating Drivetrain");

    // sets drive & turn spark maxes, turn encoder, and absolute encoder offset
    driveVictorSPXR = new WPI_VictorSPX(DriveConstants.DRIVE_MOTOR.LEFT.CAN_ID);
    driveVictorSPXL = new WPI_VictorSPX(DriveConstants.DRIVE_MOTOR.RIGHT.CAN_ID);
    // driveRelativeEncoder = driveVictorSPX.

    // The left goes forward (with shooter facing us) and right goes backwards 

    /** For each drive motor, update values */
    for (int i = 0; i < DriveConstants.DRIVE_MOTOR.values().length; i++) {

    }

  }

  @Override
  /**
   * updates the inputs to be actual values
   *
   * @param inputs from ModuleIOInputsAutoLogged
   */
  public void updateInputs(ModuleIOInputs inputs) {
  //  inputs.driveAppliedVoltsL = driveVictorSPXL.getMotorOutputVoltage() * driveVictorSPXL.getBusVoltage();
  //  inputs.driveAppliedVoltsR = driveVictorSPXR.getMotorOutputVoltage() * driveVictorSPXR.getBusVoltage();
  //  inputs.driveTempCelsiusL= new double[] {driveVictorSPXL.getTemperature()};
  //  inputs.driveTempCelsiusR= new double[] {driveVictorSPXR.getTemperature()};

  }
  @Override
  public void driveLeft(double volts) {
    driveVictorSPXL.setVoltage(volts);
  }
  
  @Override
  public void driveRight(double volts) {
    driveVictorSPXR.setVoltage(-volts);
  }

  @Override
  public void setDriveVoltage(double volts) {
    driveVictorSPXL.setVoltage(volts);
    driveVictorSPXR.setVoltage(-volts);
  }
  @Override
  public void setTurnBrakeMode(boolean enable) {
    // driveVictorSPXL.setNeutralMode(enable ? NeutralMode.Brake : NeutralMode.Coast);
    // driveVictorSPXR.setNeutralMode(enable ? NeutralMode.Brake : NeutralMode.Coast);
  }
  @Override
  public void stopVoltage() {
    double volts = 0;
    driveVictorSPXL.setVoltage(volts);
    driveVictorSPXR.setVoltage(volts);
  }
}