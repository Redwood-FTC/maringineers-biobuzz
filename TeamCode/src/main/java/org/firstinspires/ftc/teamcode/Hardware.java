package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

// TODO: do we want to have the methods to specifically control the physical hardware in here, or in
//  the more specific class? Determine that once we start doing some of that - if it's pretty
//  painless, leave it in other classes, if it requires lots of code just for specifically controlling
//  the hardware, move it here. Also, code reuse, if necessary.

/**
 * Initiates the hardware, holds the references to it, and has constants for various positions to
 * move to.
 */
public class Hardware {
    private OpMode opMode;
    public DcMotorEx leftFrontDriveMotor;
    public DcMotorEx leftRearDriveMotor;
    public DcMotorEx rightFrontDriveMotor;
    public DcMotorEx rightRearDriveMotor;

    public DcMotorEx pollenLaunchMotor;
    public DcMotorEx nectarLaunchMotor;
    public DcMotorEx intakeMotor;

    // public CRServo leftBeltServo;
    // public CRServo rightBeltServo;
    public Servo mediatorServo;

    public Limelight3A limelight;

    public GoBildaPinpointDriver odom;

    /**
     * Initialise the motors, encoders, servos, and limelight.
     *
     * @param opMode the OpMode object
     */
    public Hardware(OpMode opMode) {
        this.opMode = opMode;

        // MAKE MORE FUNCTIONS AS NEEDED, DO NOT PUT SPECIFIC INITIALIZATION IN
        // THE CONSTRUCTOR ITSELF, OR IN ANY OTHER CLASS
        initEncoders();
        initServos();
        initMotors();
        initLimelight();
        initDigitalDevices();
    }

    /**
     * Initialises the limelight.
     */
    private void initLimelight() {
        limelight = opMode.hardwareMap.get(Limelight3A.class, "limelight");
    }

    private void initDigitalDevices() {
        odom = hardwareMap.get(GoBildaPinpointDriver.class,"odom");
        // TODO
        odom.setOffsets(-84.0, -168.0, DistanceUnit.MM); //these are tuned for 3110-0002-0001 Product Insight #1
        odom.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        odom.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.FORWARD, GoBildaPinpointDriver.EncoderDirection.FORWARD);
        odom.resetPosAndIMU();
    }

    /**
     * Initialises the servos.
     */
    private void initServos() {
        mediatorServo = opMode.hardwareMap.get(Servo.class, "mediatorServo");

        for (Servo servo : new Servo[]{}) {
            servo.setDirection(Servo.Direction.REVERSE);
        }

        for (Servo servo : new Servo[]{}) {
            servo.setDirection(Servo.Direction.FORWARD);
        }
    }

    /**
     * Initialises the encoders.
     */
    private void initEncoders() {
    }

    /**
     * Initialises the servos.
     */
    private void initMotors() {
        // Keep empty loops; they exist for posterity for easy setting changes
        leftFrontDriveMotor = opMode.hardwareMap.get(DcMotorEx.class, "leftFrontDriveMotor");
        leftRearDriveMotor = opMode.hardwareMap.get(DcMotorEx.class, "leftRearDriveMotor");
        rightFrontDriveMotor = opMode.hardwareMap.get(DcMotorEx.class, "rightFrontDriveMotor");
        rightRearDriveMotor = opMode.hardwareMap.get(DcMotorEx.class, "rightRearDriveMotor");

        nectarLaunchMotor = opMode.hardwareMap.get(DcMotorEx.class, "nectarLaunchMotor");
        pollenLaunchMotor = opMode.hardwareMap.get(DcMotorEx.class, "pollenLaunchMotor");

        intakeMotor = opMode.hardwareMap.get(DcMotorEx.class, "intakeMotor");

        // custom pidf config
        PIDFCoefficients pidf = new PIDFCoefficients(100, 0, 0, 13);

        for (DcMotorEx motor : new DcMotorEx[]{nectarLaunchMotor, pollenLaunchMotor}) {
            motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            motor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidf);
        }

        // TODO: print these coefficients

        // normal motor config
        for (DcMotorEx motor : new DcMotorEx[]{rightRearDriveMotor, rightFrontDriveMotor,
                leftFrontDriveMotor, nectarLaunchMotor}) {
            motor.setDirection(DcMotorSimple.Direction.FORWARD);
        }
        for (DcMotorEx motor : new DcMotorEx[]{leftRearDriveMotor, intakeMotor, pollenLaunchMotor}) {
            motor.setDirection(DcMotorSimple.Direction.REVERSE);
        }

        for (DcMotorEx motor : new DcMotorEx[]{leftFrontDriveMotor, leftRearDriveMotor, rightFrontDriveMotor,
                rightRearDriveMotor, intakeMotor}) {
            motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        }
        for (DcMotorEx motor : new DcMotorEx[]{nectarLaunchMotor, pollenLaunchMotor}) {
            // temporary, for debugging position
            motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        }
        for (DcMotorEx motor : new DcMotorEx[]{}) {
            motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        }
        for (DcMotorEx motor : new DcMotorEx[]{leftFrontDriveMotor, leftRearDriveMotor,
                rightFrontDriveMotor, rightRearDriveMotor, intakeMotor}) {
            motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        }
        for (DcMotorEx motor : new DcMotorEx[]{}) {
            motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        }

        for (DcMotorEx motor : new DcMotorEx[]{}) {
            motor.setTargetPosition(0);
        }
        for (DcMotorEx motor : new DcMotorEx[]{}) {
            motor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            // temp, for debugging position
            // motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        }
        for (DcMotorEx motor : new DcMotorEx[]{}) {
            // motor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            // temp, for debugging position
            // motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        }
    }

    /**
     * Stops power to the launch motors
     */
    public void launchMotorSetStop() {
        // nectarLaunchMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        // pollenLaunchMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }
}
