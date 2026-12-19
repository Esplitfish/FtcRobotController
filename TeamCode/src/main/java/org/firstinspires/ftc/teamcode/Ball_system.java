package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Ball_system {
    Servo launch_loader;
    DcMotorEx[] motors = new DcMotorEx[2];
    double[] powers = new double[2];
    Ball_system(HardwareMap hm){
        motors[0] = hm.get(DcMotorEx.class, "Collector motor");
        motors[1] = hm.get(DcMotorEx.class, "Launcher motor");
        launch_loader = hm.get(Servo.class, "Loader servo");
        motors[1].setDirection(DcMotorEx.Direction.REVERSE);
    }
    public void accept_input_gamepad(Gamepad gp){
        powers[0] = gp.left_trigger; // Collector
        powers[1] = gp.right_trigger; // Launcher
        if (gp.right_bumper) powers[1] = -1.0;
        if (gp.yWasPressed()){
            launch_loader.setPosition(0.5);
        }
        if (gp.yWasReleased()){
            launch_loader.setPosition(0);
        }
        if (gp.xWasPressed()){
            launch_loader.setPosition(-0.5);
        }
        if (gp.xWasReleased()){
            launch_loader.setPosition(0);
        }
        if (gp.bWasPressed()){
            launch_loader.setPosition(-1);
        }
        if (gp.bWasReleased()){
            launch_loader.setPosition(0);
        }
    }
    public void apply_powers(){
        motors[0].setPower(powers[0]);
        motors[1].setPower(powers[1]);
    }
}
