package frc.robot.subsystems.Shooter;

import com.ctre.phoenix6.motorcontrol.can.VictorSPX;
import com.ctre.phoenix6.motorcontrol.can.WPI_VictorSPX;

public class ShooterIOCIM implements ShooterIO{
    private final VictorSPX shooterSPX;


    public ShooterIOCIM () {
        shooterSPX = new WPI_VictorSPX(9);


    }

    public void setShooterVoltage(double volts) {
        shooterSPX.setVoltage(-volts * 12);

    }


}
