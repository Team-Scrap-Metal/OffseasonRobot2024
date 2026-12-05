
package frc.robot.Subsystems.Gyro;

import org.littletonrobotics.junction.AutoLog;

import edu.wpi.first.math.geometry.Rotation2d;

public interface GyroIO {

    @AutoLog
    public static class GyroIOInputs {

        public Rotation2d rollPositionRad = new Rotation2d();
        public Rotation2d yawPositionRad = new Rotation2d();
        public Rotation2d pitchPositionRad = new Rotation2d();
        public Rotation2d anglePositionRad = new Rotation2d();

        public double rollVelocityRadPerSec = 0.0;
        public double pitchVelocityRadPerSec = 0.0;
        public double yawVelocityRadPerSec = 0.0;

        public double temperatureCelcius = 0.0;
        public double ratePositionRadPerSec = 0.0;

    }
    public default void updateInputs(GyroIOInputs inputs) {}

    public default void zeroHeading() {}

    
}