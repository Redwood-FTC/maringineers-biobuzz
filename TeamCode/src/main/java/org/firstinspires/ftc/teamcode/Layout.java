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

    boolean kickServoPressed = false;

    /**
     * Returns whether y on gamepad1 is pressed
     *
     * @return whether y on gamepad1 is pressed
     */
    public boolean triggerKickServo() {
        if (gamepad1.y && !kickServoPressed) {
            kickServoPressed = true;
            return true;
        } else if (!gamepad1.y && kickServoPressed) {
            kickServoPressed = false;
        }
        return false;
    }

    boolean flapperServoPressed = false;

    /**
     * Returns whether right bumper on gamepad1 is pressed
     *
     * @return whether y on gamepad1 is pressed
     */
    public boolean triggerFlapperServo() {
        if (gamepad1.right_bumper && !flapperServoPressed) {
            flapperServoPressed = true;
            return true;
        } else if (!gamepad1.right_bumper && flapperServoPressed) {
            flapperServoPressed = false;
        }
        return false;
    }

    /**
     * Returns whether a on gamepad1 is pressed
     *
     * @return whether a on gamepad 1 is pressed
     */
    public boolean intake() {
        return gamepad1.right_bumper;
    }

    public boolean intakeRev() {
        return gamepad1.left_bumper;
    }

    /**
     * Returns whether b on gamepad 1 is pressed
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
     */
    public double driveYawAmount() {
        return gamepad1.left_trigger - gamepad1.right_trigger;
    }

    // public boolean belt() {
    //   return gamepad1.y;
    // }

    boolean feed = false;
    boolean feedPressed = false;
    public boolean feed() {
      //   if (gamepad1.y && !feedPressed) {
      //       feed = !feed;
      //       feedPressed = true;
      //   } else if (!gamepad1.y && feedPressed) {
      //       feedPressed = false;
      //   }

      // return feed;

      return gamepad1.y;
    }

    // TODO
    // DO THE NEEDFUL REFACTOR OF SPECIFIC LOGIC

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

    boolean swapFront = false;
    boolean swapFrontPressed = false;
    public boolean swapFront() {
        // TODO: this button is temporary/to be decided as we figure out our
        // actual layout

        if (gamepad1.a && !swapFrontPressed) {
            swapFront = !swapFront;
            swapFrontPressed = true;
        } else if (!gamepad1.a && swapFrontPressed) {
            swapFrontPressed = false;
        }

      return swapFront;
    }

    /**
     * Increases launch speed
     *
     * @return if launch speed should be increased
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

    boolean decreaseLaunchSpeedPressed = false;

    /**
     * Decreases launch speed
     *
     * @return whether launch speed should be decreased
     */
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
