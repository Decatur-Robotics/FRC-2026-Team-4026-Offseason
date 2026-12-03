package first.robot.subsystems.shootermount;

import org.littletonrobotics.junction.AutoLog;

import first.robot.subsystems.shooter.ShooterIO.ShooterIOInputs;

public interface ShooterMountIO {
    @AutoLog
    public class ShooterMountIOInputs{
       public ShooterMountIOData data = new ShooterMountIOData(false, false, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
    }

    public record ShooterMountIOData(
            boolean motorConnected,
            boolean followerMotorConnected,
            double velocity,
            double position,
            double voltage,
            double acceleration,
            double supplyCurrent,
            double statorCurrent,
            double temp,
            double followerVelocity,
            double followerPosition,
            double followerVoltage,
            double followerSupplyCurrent,
            double followerStatorCurrent,
            double followerTemp
    ){}

        default void setPosition(double position) {
    }

    default void setVoltage(double voltage) {
    }

    default void periodic() {
    }

    default void updateInputs(ShooterMountIOInputs inputs) {
    }
}
