package frc.robot.subsystems.Intake;

import com.ctre.phoenix.motorcontrol.can.VictorSPX;
import com.ctre.phoenix.motorcontrol.can.WPI_VictorSPX;

import edu.wpi.first.wpilibj.motorcontrol.Talon;

public class IntakeIOCIM implements IntakeIO {
    private final Talon intakeTalon;

    public IntakeIOCIM () {
        intakeTalon = new Talon(0);
    }
    //private final Talon intakeTalon = new Talon(0);

    public void runIntake(double volts){
        intakeTalon.set(volts);
    }
}