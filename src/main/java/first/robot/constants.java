package first.robot;

import com.ctre.phoenix6.CANBus;

public class constants {
    // Constants for the indexer motor
    public final static int idxID = 1;
    public final static CANBus idxCANBus = new CANBus("CANivore");

    // Constants for the intake motor
    public final static int itkID = 2;
    public final static CANBus itkCANBus = new CANBus("CANivore");

    // Constants for the up/down intake motor
    public final static int uditkID = 3;
    public final static CANBus uditkCANBus = new CANBus("CANivore");
}
