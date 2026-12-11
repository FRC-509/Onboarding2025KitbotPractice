package frc.robot.subsystems;
//imports go here

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class DriveSubsystem extends SubsystemBase{
    //variables go here!
    //want to put motors, sensors, HARDWARE!!!!
    
    private final TalonFX leftBackMotor = new TalonFX(0); //put in constants the ID
    private final TalonFX leftFrontMotor = new TalonFX(1);
    private final TalonFX rightBackMotor = new TalonFX(2);
    private final TalonFX rightFrontMotor = new TalonFX(3);

    private final VoltageOut openLoop = new VoltageOut(0).withEnableFOC(true);

    public DriveSubsystem() {
        //constructor code goes here

        TalonFXConfiguration leftBackConfig = new TalonFXConfiguration();
        
        leftBackConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
        leftBackConfig.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
        
        this.leftBackMotor.getConfigurator().apply(leftBackConfig);

        TalonFXConfiguration rightBackConfig = new TalonFXConfiguration();

        rightBackConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
        rightBackConfig.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;

        this.rightBackMotor.getConfigurator().apply(rightBackConfig);

        TalonFXConfiguration leftFrontConfig = new TalonFXConfiguration();

        leftFrontConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
        leftFrontConfig.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;

        this.leftFrontMotor.getConfigurator().apply(leftFrontConfig);

        TalonFXConfiguration rightFrontConfig = new TalonFXConfiguration();

        rightFrontConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
        rightFrontConfig.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;

        this.rightFrontMotor.getConfigurator().apply(rightFrontConfig);

    }

    //methods go here!


    //4 motors

    //left side --> two motors --> same velocity!
    //right side --> two motors --> same velocity!

    private void setLeftSide(double speed) {
        leftBackMotor.setControl(openLoop.withOutput(speed));
        leftFrontMotor.setControl(openLoop.withOutput(speed));
    }

    private void setRightSide(double speed) {
        rightBackMotor.setControl(openLoop.withOutput(speed));
        rightFrontMotor.setControl(openLoop.withOutput(speed));
    }


    public void drive(double leftSpeed, double rightSpeed) {
        setLeftSide(leftSpeed);
        setRightSide(rightSpeed);
    }


    
    
}
