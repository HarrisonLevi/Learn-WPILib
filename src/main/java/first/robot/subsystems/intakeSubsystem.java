package first.robot.subsystems;
import first.robot.constants;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.controls.VoltageOut;

public class intakeSubsystem implements Mechanism{
    public TalonFX itkMotor;
    public TalonFX uditkMotor;
    private VoltageOut voltageCntrl;
    private TalonFXConfiguration itkMotorConf;
    private TalonFXConfiguration uditkMotorConf;

    public intakeSubsystem() { // Init
        // Intake motor and config
        itkMotor = new TalonFX(constants.itkID, constants.itkCANBus);
        uditkMotor = new TalonFX(constants.uditkID, constants.uditkCANBus);
        itkMotorConf = new TalonFXConfiguration();
        uditkMotorConf = new TalonFXConfiguration();

        itkMotorConf.MotorOutput.NeutralMode = NeutralModeValue.Brake;
        itkMotorConf.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;

        // Enable current limits to prevent brownouts
        itkMotorConf.CurrentLimits.SupplyCurrentLimit = 160.0;
        itkMotorConf.CurrentLimits.StatorCurrentLimit = 160.0;
        itkMotorConf.CurrentLimits.SupplyCurrentLimitEnable = true;
        itkMotorConf.CurrentLimits.StatorCurrentLimitEnable = true;

        uditkMotorConf.CurrentLimits.SupplyCurrentLimit = 160.0;
        uditkMotorConf.CurrentLimits.StatorCurrentLimit = 160.0;
        uditkMotorConf.CurrentLimits.SupplyCurrentLimitEnable = true;
        uditkMotorConf.CurrentLimits.StatorCurrentLimitEnable = true;

        itkMotor.getConfigurator().apply(itkMotorConf);
        uditkMotor.getConfigurator().apply(uditkMotorConf);
    }


    public void setVoltage(double volt) { // Set voltage for intake motor
        itkMotor.setControl(voltageCntrl.withOutput(volt));
    }

    public void setUpDownVoltage(double volt) { // Set voltage for the up/down intake motor
        uditkMotor.setControl(voltageCntrl.withOutput(volt));
    }

    // public void runIntake() {
    //     setVoltage(3.1415927); // Replace voltage with real value
    // }

    public Command BeginIntaker(double speed) { // Run the intake motor
        return run(coroutine -> {
            setVoltage(6);
        }).named("Intaker work");
    }

        public Command BeginUpDownIntaker(double speed) { // Run the intake motor
        return run(coroutine -> {
            setUpDownVoltage(6);
        }).named("Intaker up/down work");
    }



}
