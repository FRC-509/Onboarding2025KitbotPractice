package frc.robot.commands;

import java.util.function.DoubleSupplier;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.DriveSubsystem;

public class DefaultDriveCommand extends Command {

    private DriveSubsystem drive;

    private DoubleSupplier leftSupplier; 
    private DoubleSupplier rightSupplier;

    public DefaultDriveCommand(DriveSubsystem drive, DoubleSupplier leftSupplier, DoubleSupplier rightSupplier) {
        this.drive = drive;
        this.leftSupplier = leftSupplier;
        this.rightSupplier = rightSupplier;

        //SUPER IMPORTANT!!!! ALL COMMANDS NEED THIS!
        addRequirements(drive);
    }

    @Override
    public void execute() {
        drive.drive(leftSupplier.getAsDouble(), rightSupplier.getAsDouble());
        //drive method takes in doubles, not doublesuppliers. must interpret values as doubles
    }


    
}
