package org.firstinspires.ftc.teamcode;

import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.Gamepad;

/**
 * Manages the controller layout.
 * If we have a fancy control scheme, multiple modes, etc., ENCAPSULATE
 * THAT HERE, don't stick that in Control or whatever.
 */
public class Layout {
    private OpMode opMode;
    private Gamepad gamepad1;
    private Gamepad gamepad2;

    /**
     * Initialises the OpMode and gamepad objects.
     *
     * @param opMode the OpMode object
     */
    public Layout(OpMode opMode) {
        this.opMode = opMode;
        gamepad1 = opMode.gamepad1;
        gamepad2 = opMode.gamepad2;
    }

    // shouldn't be on same button as intake
    // boolean pinwheelServoPressed = false;

    // /**
    //  * Runs the pinwheel servo
    //  *
    //  * @return whether right bumper on gamepad1 is pressed
    //  */
    // public boolean pinwheelFlapperServo() {
    //     if (gamepad1.right_bumper && !pinwheelServoPressed) {
    //         pinwheelServoPressed = true;
    //         return true;
    //     } else if (!gamepad1.right_bumper && pinwheelServoPressed) {
    //         pinwheelServoPressed = false;
    //     }
    //     return false;
    // }

    boolean intakePressed = false;

    /**
     * Run the intake
     *
     * @return whether right bumper on gamepad 1 is pressed
     */
    public boolean intake() {
        if (gamepad1.right_bumper && !intakePressed) {
            intakePressed = true;
            return true;
        } else if (!gamepad1.right_bumper && pinwheelServoPressed) {
            intakePressed = false;
        }
        return false;
    }

    /**
     * Reverse the intake
     *
     * @return whether left bumper on gamepad 1 is pressed
     */
    public boolean reverseIntake() {
        return gamepad1.left_bumper;
    }

    /**
     * Run temporary aim (what's the point of this?)
     *
     * @return whether b on gamepad 1 is pressed
     */
    public boolean tmpAim() {
        return gamepad1.b;
    }

    /**
     * Controls driving the robot forward/back.
     *
     * @return how far forward/back
     */
    public double driveForwardAmount() {
        return Math.pow(gamepad1.left_stick_y, 3);
    }

     // TODO
-    // DO THE NEEDFUL REFACTOR OF SPECIFIC LOGIC

    /**
     * Controls strafing the robot.
     *
     * @return how far lef/right
     */
    public double driveStrafeAmount() {
        return Math.pow(gamepad1.left_stick_x, 3);
    }

    /**
     * Controls turning the robot. Use triggers for rotation so controls are simpler.
     *
     * @return how far to turn
     */
    public double driveYawAmount() {
        return gamepad1.left_trigger - gamepad1.right_trigger;
    }

    boolean feedPressed = false;

    /**
     * Runs the feed servo
     *
     * @return whether Y is pressed
     */
    public boolean feed() {
        if (gamepad1.y && !feedPressed) {
            feedPressed = true;
            return true;
        } else if (!gamepad1.y && feedPressed) {
            feedPressed = false;
        }
        return false;
    }

    /**
     * Runs the launch motor.
     *
     * @return whether X is pressed
     */
    boolean launch = false;
    boolean launchPressed = false;
    public boolean launch() {
        if (gamepad1.x && !launchPressed) {
            launch = !launch;
            launchPressed = true;
        } else if (!gamepad1.x && launchPressed) {
            launchPressed = false;
        }
        return launch;
    }

  
    /**
     * Swap the front of the robot
     *
     * @return whether A on gamepad 1 is pressed
     */
    boolean swapFrontPressed = false;
    boolean swapFront = false;
    public boolean swapFront() {
        if (gamepad1.a && !swapFrontPressed) {
            swapFrontPressed = true;
            swapFront = !swapFront;
        } else if (!gamepad1.a && swapFrontPressed) {
            swapFrontPressed = false;
        }

        return swapFront;
    }



    /**
     * Increases launch speed
     *
     * @return if dpad up is pressed
     */
    boolean increaseLaunchSpeedPressed = false;
    public boolean increaseLaunchSpeed() {
        if (gamepad1.dpad_up && !increaseLaunchSpeedPressed) {
            increaseLaunchSpeedPressed = true;
            return true;
        } else if (!gamepad1.dpad_up && increaseLaunchSpeedPressed) {
            increaseLaunchSpeedPressed = false;
        }
        return false;
    }


    /**
     * Decreases launch speed
     *
     * @return if dpad down is pressed
     */
    boolean decreaseLaunchSpeedPressed = false;
    public boolean decreaseLaunchSpeed() {
        if (gamepad1.dpad_down && !decreaseLaunchSpeedPressed) {
            decreaseLaunchSpeedPressed = true;
            return true;
        } else if (!gamepad1.dpad_down && decreaseLaunchSpeedPressed) {
            decreaseLaunchSpeedPressed = false;
        }
        return false;
    }

    /**
     * Sends telemetry to the driver station
     *
     * @param telemetry object from the Telemetry class
     */
    public void tel(TelemetryManager telemetry) {
        telemetry.debug("right stick x amount", gamepad1.right_stick_x);
        telemetry.debug("right stick y amount", gamepad1.right_stick_y);
        telemetry.debug("driveForwardAmount", driveForwardAmount());
        telemetry.debug("driveStrafeAmount", driveStrafeAmount());
        telemetry.debug("driveYawAmount", driveYawAmount());
        telemetry.debug("Launch button", launch());
    }
}
