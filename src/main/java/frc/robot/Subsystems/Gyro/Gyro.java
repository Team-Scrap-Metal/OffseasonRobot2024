package frc.robot.Subsystems.Gyro;

import org.littletonrobotics.junction.Logger;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Gyro extends SubsystemBase {

    private final GyroIO io;
    private final GyroIOInputsAutoLogged inputs = new GyroIOInputsAutoLogged();

    public Gyro(GyroIO io) {
        System.out.println("[INIT] Making New GYRO");
        this.io = io;
        io.zeroHeading();
    }
    @Override
    public void periodic() {
        gyro.updateInputs(inputs);
        Logger.processInputs("Gyro", inputs);


    }
    
}
