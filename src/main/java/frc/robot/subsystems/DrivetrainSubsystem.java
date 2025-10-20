// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;



import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Constants.RobotConstants.DrivtrainConstants;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;




public class DrivetrainSubsystem extends SubsystemBase{
//Spark object creation
private final SparkMax leftleader= new SparkMax(DrivtrainConstants.frontleftCanid,MotorType.kBrushed);

private final SparkMax leftfFollower= new SparkMax(DrivtrainConstants.backleftCanid,MotorType.kBrushed);

private final SparkMax rightleader= new SparkMax(DrivtrainConstants.frontrightCanid,MotorType.kBrushed);

private final SparkMax rightFollower= new SparkMax(DrivtrainConstants.backrightCanid,MotorType.kBrushed);

//DifferentialDrive object
private final  DifferentialDrive Drivebase=new DifferentialDrive(leftleader::set,rightleader::set);

//method to configure lead Sparks
private final void leadconfigure(SparkMax motor,boolean inverted){
SparkMaxConfig config =new SparkMaxConfig();
config.inverted(inverted);
config.idleMode(IdleMode.kBrake);
motor.configure(config,ResetMode.kResetSafeParameters,PersistMode.kPersistParameters);
}
//method to configure Follower Sparks
private final void followerconfig(SparkMax motor,boolean inverted, SparkMax follows){
    SparkMaxConfig config =new SparkMaxConfig();
    config.inverted(inverted);
    config.idleMode(IdleMode.kBrake);
    config.follow(follows);
    motor.configure(config,ResetMode.kResetSafeParameters,PersistMode.kPersistParameters);
}



//instantiation method
public DrivetrainSubsystem(){
     leadconfigure(leftleader, true);
     followerconfig(leftfFollower, true,leftleader);
     leadconfigure(rightleader, false);
     followerconfig(rightFollower, false,rightleader);
} 
public void arcadedrive(CommandXboxController c){
    Drivebase.arcadeDrive(c.getLeftY(),c.getLeftX());

}
}

