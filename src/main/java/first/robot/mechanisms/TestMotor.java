package first.robot.mechanisms;

import org.wpilib.command3.Mechanism;
import org.wpilib.command3.button.CommandGamepad;
import org.wpilib.hardware.bus.CANPort;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.configs.MotorOutputConfigs;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

/**
 * A simple mechanism to test controlling a motor with a gamepad.
 */
public class TestMotor implements Mechanism
{
    private final TalonFX motor = new TalonFX(2, new CANBus(CANPort.CAN_S0));

    public TestMotor(CommandGamepad gamepad)
    {
        var configs = new MotorOutputConfigs()
            .withNeutralMode(NeutralModeValue.Coast);

        motor.getConfigurator().apply(configs);

        setDefaultCommand(
            run(coroutine ->
            {
                while (true)
                {
                    motor.setThrottle(gamepad.getLeftY());
                    coroutine.yield();
                }
            })
                .named("Default Motor Command")
        );
    }
}
