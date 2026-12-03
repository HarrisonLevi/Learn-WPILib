package first.robot;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.controls.VoltageOut;

public class indexerSubsystem implements Mechanism{ // Replace `Subsystem` with `Mechanism` if using v3
    public TalonFX idxMotor;
    private VoltageOut voltageCntrl;
    private TalonFXConfiguration idxMotorConf;

    public indexerSubsystem() {
        // Indexer motor and config
        idxMotor = new TalonFX(constants.idxID, constants.idxCANBus);
        idxMotorConf = new TalonFXConfiguration();
        
        // 
        idxMotorConf.MotorOutput.NeutralMode = NeutralModeValue.Brake;
        idxMotorConf.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;

        // Enable current limits to prevent brownouts
        idxMotorConf.CurrentLimits.SupplyCurrentLimitEnable = true;
        idxMotorConf.CurrentLimits.StatorCurrentLimitEnable = true;
        idxMotorConf.CurrentLimits.StatorCurrentLimit = 160.0;
        idxMotorConf.CurrentLimits.SupplyCurrentLimit = 160.0;


        idxMotor.getConfigurator().apply(idxMotorConf);
    }

    public void setVoltage(double volt) {
        idxMotor.setControl(voltageCntrl.withOutput(volt));
    }

    public void runIndexer() {
        setVoltage(3.1415927); // TODO: Replace voltage with real value
    }

    public Command BeginIndexer(double speed) {
        return run(coroutine -> {
            // VelocityVoltage request = new VelocityVoltage(speed).withSlot(0);
            // upper.setControl(request);
            setVoltage(6);
        }).named("Indexer work");
    }
}
