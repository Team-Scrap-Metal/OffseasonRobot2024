package frc.robot.Subsystems.Drive;

import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix.motorcontrol.can.VictorSPX;
import com.ctre.phoenix.motorcontrol.can.WPI_VictorSPX;
import com.ctre.phoenix6.hardware.CANcoder;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.util.Units;

public class ModuleIOCim implements ModuleIO {
    private final WPI_VictorSPX VictorSPX;


    private ModuleIOCim () {
        VictorSPX = new WPI_VictorSPX(1);


    }
    
    
}
