package first.robot.subsystems;

import org.wpilib.command3.Command;
import org.wpilib.command3.StateMachine;
import org.wpilib.command3.StateMachine.State;

import first.robot.subsystems.shooter.Shooter;
import first.robot.subsystems.shootermount.ShooterMount;

public class CombinedSystem {
    private Shooter shooter;
    private ShooterMount shooterMount;

    StateMachine shoot = new StateMachine("Shooter");
    StateMachine mount = new StateMachine("Shooter Mount");

    State shootState = shoot.addState(shooter.setVelocityCommand(5));
    State offState = shoot.addState(shooter.setVoltageCommand(0));
    State ampVelState = shoot.addState(shooter.setVelocityCommand(1.5));


    public CombinedSystem(Shooter shooter, ShooterMount shooterMount){
        this.shooter = shooter;
        this.shooterMount = shooterMount;
    }

    public Command aimShootCommand(){
        return Command.sequence(
            shooterMount.setPositionCommand(3),
            shooter.setVelocityCommand(5)
        ).named("Aiming Command");
    }
}
