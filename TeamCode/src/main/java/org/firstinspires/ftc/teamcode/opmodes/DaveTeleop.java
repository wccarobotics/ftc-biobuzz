package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.mechanisms.DaveBase;

@TeleOp
public class DaveTeleop extends DaveBase {
    @Override
    public void init() {
        super.init();
    }

    @Override
    public void loop() {
        super.loop();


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

        telemetry.addData("launcher speed", launcherspeed);

        // Driving code
        if (gamepad1.yWasPressed()) {
            fieldRelative = !fieldRelative;
            if (fieldRelative) {
                imu.resetYaw();
            }
        }

        double heading = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
        if (fieldRelative) {
            fieldRelativeDrive(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x, heading);
        } else {
            mecanumDrive(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        }
        intakePower = gamepad1.right_trigger - gamepad1.left_trigger;

        launch();

        intake.setPower(intakePower);
        leftIntakeServo.setPower(intakePower);
        rightIntakeServo.setPower(intakePower);

        telemetry.addData("Drive Mode", fieldRelative
                ? "Field relative (DPad down for robot relative)"
                : "Robot relative (DPad up for field relative)");
        telemetry.addData("Heading", "%.1f deg", Math.toDegrees(heading));
        //telemetry.addData("Motors", "left (%.2f), right (%.2f)", leftFrontPower, rightFrontPower);
        telemetry.addData("Triggers", "left (%.2f, right (%.2f)", gamepad1.left_trigger, gamepad1.right_trigger);
    }

    void fieldRelativeDrive(double forward, double strafe, double rotate, double heading) {
        /*
         * The joystick tells us which way to go relative to the field, but the wheels can only push
         * relative to the robot. So we rotate the joystick direction by the opposite of the robot's
         * heading to turn it into robot-relative forward and strafe amounts. For example, if the
         * robot has turned 90 degrees to the left and the driver pushes the stick forward, the
         * robot needs to strafe to its right.
         */
        double robotForward = forward * Math.cos(heading) - strafe * Math.sin(heading);
        double robotStrafe = forward * Math.sin(heading) + strafe * Math.cos(heading);

        mecanumDrive(robotForward, robotStrafe, rotate);
    }

    void mecanumDrive(double forward, double strafe, double rotate) {
        double leftFrontPower = forward + strafe + rotate;
        double rightFrontPower = forward - strafe - rotate;
        double leftBackPower = forward - strafe + rotate;
        double rightBackPower = forward + strafe - rotate;

        double max = Math.max(Math.abs(leftFrontPower), Math.abs(rightFrontPower));
        max = Math.max(max, Math.abs(leftBackPower));
        max = Math.max(max, Math.abs(rightBackPower));

        if (max > 1.0) {
            leftFrontPower /= max;
            rightFrontPower /= max;
            leftBackPower /= max;
            rightBackPower /= max;
        }

        /*
         * Send calculated power to wheels
         */
        leftFrontDrive.setPower(leftFrontPower);
        rightFrontDrive.setPower(rightFrontPower);
        leftBackDrive.setPower(leftBackPower);
        rightBackDrive.setPower(rightBackPower);
    }

    void launch() {
        /*
         * Calling gamepad1.right_bumper returns a boolean which will be true if the bumper is
         * held down, and false if it is not. Notably, this will continue to be true for every
         * cycle of our code that the driver holds down that bumper.
         * The first step of our launch() function is checking to see if the user is currently
         * holding down the right gamepad. If they are, then we want to start spinning up the launcher.
         * Otherwise, we start spinning the launcher down.
         */
        if (gamepad1.right_bumper) {
            launcher.setVelocity(launcherspeed);
        } else {
            launcher.setVelocity(0);
        }

        /*
         * Here we ask if the driver is currently pressing the right bumper, AND the launcher is
         * spinning fast enough to make a successful shot. If it is, then we will turn on the
         * windmill servo to start feeding the elements into the launcher motor. We also
         * add some power to the intake power. This can sometimes help dislodge stuck elements from
         * inside the hopper.
         */
        if (gamepad1.right_bumper && launcher.getVelocity() > launcherspeed - 50) {
            //windmillServo.setPower(1);
            //intakePower += 0.5;
            leftFeeder.setPower(1);
            rightFeeder.setPower(1);
            leftTransfer.setPower(1);
            rightTransfer.setPower(1);
        } else {
            //windmillServo.setPower(0);
            leftFeeder.setPower(0);
            rightFeeder.setPower(0);
            leftTransfer.setPower(0);
            rightTransfer.setPower(0);
        }
    }
}