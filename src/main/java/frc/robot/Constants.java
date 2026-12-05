package frc.robot;

import edu.wpi.first.wpilibj.RobotBase;

public class Constants {
    public static class RSC {
        public static enum Mode {
            REAL,
            SIM,
            REPLAY
        }
        public static final Mode getMode() {
            if (RobotBase.isReal()) {
                return Mode.REAL;
            } else if (RobotBase.isSimulation()) {
                return Mode.SIM;
            } else {
                return Mode.REPLAY;
            }
        }
    }
    
}
