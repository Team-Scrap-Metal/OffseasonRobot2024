package frc.robot.subsystems.Drive;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
// import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Drive extends SubsystemBase{

    private static ModuleIOCIM driveGroup = new ModuleIOCIM();


    public Drive () {
        driveGroup = new ModuleIOCIM();

        
    }

    public void runVoltage(Double leftVoltage, Double rightVoltage) {
        double leftOutVoltage = leftVoltage * 3;
        double rightOutVoltage = rightVoltage * 3;
        driveGroup.driveLeft(leftOutVoltage);
        driveGroup.driveRight(rightOutVoltage);
    }

    public void runLeftVoltage(float voltage) {
        driveGroup.driveLeft(voltage);
    }
    public void runRightVoltage(float voltage) {
        driveGroup.driveRight(voltage);
    }
    
    public void stopVoltage() {
        driveGroup.stopVoltage();
    }



    
}
