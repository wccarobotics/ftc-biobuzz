package org.firstinspires.ftc.teamcode.krisly;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

@TeleOp()
public class KrislyNumber extends OpMode {
    int launcherspeed=1200;
    boolean launcherOn=false;

    private DcMotorEx launcher = null;
    private CRServo leftFeeder = null;
    private CRServo rightFeeder = null;
    private CRServo leftTransfer = null;
    private CRServo rightTransfer = null;
    @Override
    public void init() {
        launcher = hardwareMap.get(DcMotorEx.class, "launcher");

        launcher.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        launcher.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(40, 0, 0, 12.5));
        leftFeeder = hardwareMap.get(CRServo.class, "left_feeder");
        rightFeeder = hardwareMap.get(CRServo.class, "right_feeder");
        leftFeeder.setPower(0);
        rightFeeder.setPower(0);
        leftFeeder.setDirection(DcMotorSimple.Direction.REVERSE);
        leftTransfer = hardwareMap.get(CRServo.class, "left_transfer");
        rightTransfer = hardwareMap.get(CRServo.class, "right_transfer");
        leftTransfer.setPower(0);
        rightTransfer.setPower(0);
        rightTransfer.setDirection(DcMotorSimple.Direction.REVERSE);



    }
    @Override
    public void loop() {
        telemetry.addData("speed", launcherspeed);
        if (gamepad1.dpadRightWasPressed()) {
            launcherspeed = launcherspeed + 10;
        }

        if (gamepad1.dpadLeftWasPressed()) {
            launcherspeed = launcherspeed - 10;
        }
        if (gamepad1.dpadUpWasPressed()) {
            launcherspeed = launcherspeed + 100;
        }
        if (gamepad1.dpadDownWasPressed()) {
            launcherspeed = launcherspeed - 100;
        }
        if(gamepad1.aWasPressed())
        {
            if(launcherOn==true){
                launcherOn=false;
            }
            else{
                launcherOn=true;
            }
        }

        if(launcherOn==true){
            launcher.setVelocity(launcherspeed);
        }
        else{
            launcher.setVelocity(0);
        }
        if(gamepad1.b){
            leftFeeder.setPower(1);
            rightFeeder.setPower(1);
            leftTransfer.setPower(1);
            rightTransfer.setPower(1);
        }
        else{
            leftFeeder.setPower(0);
            rightFeeder.setPower(0);
            leftTransfer.setPower(0);
            rightTransfer.setPower(0);
        }
    }

}
