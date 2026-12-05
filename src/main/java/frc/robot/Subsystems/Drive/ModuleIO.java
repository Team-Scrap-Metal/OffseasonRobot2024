package frc.robot.Subsystems.Drive;


public interface ModuleIO {

    public static class ModuleIOInputs {
        public double driveAppliedVolts = 0.0;
        public double drivePositionRads = 0.0;
           }
           public default void updateInputs() {}
           public default void setDriveVoltage() {}
           public default void setTurnVoltage() {}
           public default void setDriveBrakeMode() {}
           public default void setTurnBrakeMode() {}
}
