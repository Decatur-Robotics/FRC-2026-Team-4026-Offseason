package first.robot.subsystems.shootermount;

import java.lang.classfile.CodeTransform;

import org.wpilib.command3.Command;
import org.wpilib.command3.Coroutine;
import org.wpilib.command3.Mechanism;
import org.wpilib.command3.Scheduler;

public class ShooterMount implements Mechanism{
    private ShooterMountIO io;
    private ShooterMountIOInputsAutoLogged inputs = new ShooterMountIOInputsAutoLogged();

    public ShooterMount(ShooterMountIO io){
        this.io = io;
        Scheduler.getDefault().addPeriodic(this::periodic);
    }

    public void periodic(){
        io.updateInputs(inputs);
    }

    public double getPosition(){
        return inputs.data.position();
    }

    public double getVoltage(){
        return inputs.data.position();
    }

    public Command setPositionCommand(double position){
        return run(coroutine -> {
            while (true) {
              io.setPosition(position); 
              coroutine.yield(); 
            }
        }).named("Set Shooter Mount Position");
    }

    public Command setVoltageCommand(double voltage){
        return run(corountine -> {
            while(true){
                io.setVoltage(voltage);
                corountine.yield();
            }
        }).named("Set Shooter Mount Voltage");
    }

}
