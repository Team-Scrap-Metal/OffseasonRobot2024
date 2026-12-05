package frc.robot.Subsystems.Gyro;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.util.Units;

import com.studica.frc.AHRS;

import edu.wpi.first.wpilibj.I2C;


public class GyroIONavX implements GyroIO{
    private AHRS gyro;
    public GyroIONavX() {
        System.out.println("[Init] Creating GyroIONavX");
        gyro = new AHRS(AHRS.NavXComType.kMXP_SPI);
    }
    @Override
    public void updateInputs(GyroIOInputs inputs) {
        inputs.rollPositionRad = new Rotation2d(Units.degreesToRadians(gyro.getRoll()));
        inputs.yawPositionRad = new Rotation2d(Units.degreesToRadians(gyro.getYaw()));
        inputs.pitchPositionRad = new Rotation2d(Units.degreesToRadians(gyro.getPitch()));

        inputs.rollVelocityRadPerSec = Units.degreesToRadians(gyro.getVelocityY());
        inputs.pitchVelocityRadPerSec = Units.degreesToRadians(gyro.getVelocityZ());
        inputs.yawVelocityRadPerSec = Units.degreesToRadians(gyro.getVelocityX());

        inputs.temperatureCelcius = gyro.getTempC();
        inputs.ratePositionRadPerSec = gyro.getAngle();
        // TODO: Figure out what ratePosRadPerSec even means?
    }
    @Override
    public void zeroHeading() {
        gyro.zeroYaw();
    }
    
    
}
