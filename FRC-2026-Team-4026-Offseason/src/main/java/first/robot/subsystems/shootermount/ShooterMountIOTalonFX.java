package first.robot.subsystems.shootermount;

import org.wpilib.hardware.bus.CANPort;
import org.wpilib.units.measure.Voltage;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;

import first.robot.constants.Ports;

public class ShooterMountIOTalonFX implements ShooterMountIO{
    public TalonFX mountMotor, followerMountMotor;
    private TalonFXConfiguration config;

    private double voltage;

    private VoltageOut voltageRequest;

    private PositionVoltage positionRequest;

    private double position;

    private CANBus mainBus;

    public ShooterMountIOTalonFX(){
        mainBus = new CANBus(CANPort.CAN_D0);
        mountMotor = new TalonFX(Ports.SHOOTER_MOUNT_MOTOR, mainBus);
        followerMountMotor = new TalonFX(Ports.SHOOTER_MOUNT_MOTOR_FOLLOWER, mainBus);

        config = new TalonFXConfiguration().withSlot0(ShooterMountConstants.SHOOTER_MOUNT_CONFIGS);
        mountMotor.getConfigurator().apply(config);
        followerMountMotor.getConfigurator().apply(config);

        position = mountMotor.getPosition().getValueAsDouble();
        voltage = mountMotor.getMotorVoltage().getValueAsDouble();
        voltageRequest = new VoltageOut(voltage);
        positionRequest = new PositionVoltage(position);
    }

    @Override
    public void setPosition(double position){
        this.position = position;
        mountMotor.setControl(positionRequest.withPosition(position));
        followerMountMotor.setControl(positionRequest.withPosition(-position));
    }

    @Override
    public void setVoltage(double voltage){
        this.voltage = voltage;
        mountMotor.setControl(voltageRequest.withOutput(voltage));
        followerMountMotor.setControl(voltageRequest.withOutput(-voltage));
    }

    @Override
    public void periodic(){
        if (mountMotor.hasResetOccurred()) {
            mountMotor.optimizeBusUtilization();
            mountMotor.getVelocity().setUpdateFrequency(40);
        }

        if (followerMountMotor.hasResetOccurred()) {
            followerMountMotor.optimizeBusUtilization();
            followerMountMotor.getVelocity().setUpdateFrequency(40);
        }
    }

    @Override
    public void updateInputs(ShooterMountIOInputs inputs){
        inputs.data = new ShooterMountIOData(
            mountMotor.isConnected(),
            followerMountMotor.isConnected(),
            mountMotor.getVelocity().getValueAsDouble(),
            mountMotor.getPosition().getValueAsDouble(),
            mountMotor.getMotorVoltage().getValueAsDouble(),
            mountMotor.getAcceleration().getValueAsDouble(),
            mountMotor.getSupplyCurrent().getValueAsDouble(),
            mountMotor.getStatorCurrent().getValueAsDouble(),
            mountMotor.getDeviceTemp().getValueAsDouble(),
            followerMountMotor.getVelocity().getValueAsDouble(),
            followerMountMotor.getPosition().getValueAsDouble(),
            followerMountMotor.getMotorVoltage().getValueAsDouble(),
            followerMountMotor.getSupplyCurrent().getValueAsDouble(),
        followerMountMotor.getStatorCurrent().getValueAsDouble(),
            followerMountMotor.getDeviceTemp().getValueAsDouble()
        );
    }
}
