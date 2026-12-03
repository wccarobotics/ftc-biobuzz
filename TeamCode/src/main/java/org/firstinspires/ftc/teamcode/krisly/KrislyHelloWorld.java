package org.firstinspires.ftc.teamcode.krisly;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

@TeleOp()
public class KrislyHelloWorld extends OpMode {
    int presscount=0;
    int waspressedlasttime=0;
    private DcMotorEx launcher = null;

    @Override
    public void init() {
        launcher = hardwareMap.get(DcMotorEx.class, "launcher");
        telemetry.addData("Hello","ftc");
        launcher.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        launcher.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(40, 0, 0, 12.5));

        launcher.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

    }
    @Override
    public void loop() {
        if (gamepad1.right_bumper) {
            launcher.setVelocity(1500);
        } else {
            launcher.setVelocity(0);
        }
        telemetry.addData("tony","stark");

        telemetry.addData("hello","krisly");

        telemetry.addData("count",presscount);

        if (gamepad1.aWasPressed()){
            telemetry.addData("iron","man");

            if (waspressedlasttime==0){
                presscount=presscount+1;

            }
            waspressedlasttime=1;

        }else{
            waspressedlasttime=0;
        }
    }

}