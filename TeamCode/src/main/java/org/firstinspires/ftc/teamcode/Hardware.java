package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.Servo;

// TODO: do we want to have the methods to specifically control the physical
// hardware in here, or in the more specific class?
// determine that once we start doing some of that --- if it's pretty
// painless, leave it in other classes, if it requires lots of code
// just for specifically controlling the hardware, move it here
// also, code reuse, if necessary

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

    public DcMotorEx launchMotor;
    public DcMotorEx intakeMotor;

    // public CRServo leftBeltServo;
    // public CRServo rightBeltServo;
    public Servo mediatorServo;

    public Limelight3A limelight;

    /**
     * Initialise the motors, encoders, servos, and limelight.
     *
     * @param opMode the OpMode object
     */
    public Hardware(OpMode opMode) {
        this.opMode = opMode;

        // MAKE MORE FUNCTIONS AS NEEDED, DO NOT PUT SPECIFIC INITIALIZATION IN
        // THE CONSTRUCTOR ITSELF, OR IN ANY OTHER CLASS
        initServos();
        initEncoders();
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
    }

    /**
     * Initialises the servos.
     */
    private void initServos() {
        // leftBeltServo = opMode.hardwareMap.get(CRServo.class, "leftBeltServo");
        // rightBeltServo = opMode.hardwareMap.get(CRServo.class, "rightBeltServo");

        mediatorServo = opMode.hardwareMap.get(Servo.class, "mediatorServo");

        for (Servo servo : new Servo[]{}) {
            servo.setDirection(Servo.Direction.REVERSE);
        }

        // for (Servo servo : new Servo[]{mediatorServo}) {
        //     servo.setDirection(Servo.Direction.FORWARD);
        // }
    }

    /**
     * Initialises the encoders.
     */
    private void initEncoders() {
    }

    /**
     * Initialises the motors.
     */
    private void initMotors() {
        // keep empty loops; they exist for posterity for easy changing of
        // settings
        leftFrontDriveMotor = opMode.hardwareMap.get(DcMotorEx.class, "leftFrontDriveMotor");
        leftRearDriveMotor = opMode.hardwareMap.get(DcMotorEx.class, "leftRearDriveMotor");
        rightFrontDriveMotor = opMode.hardwareMap.get(DcMotorEx.class, "rightFrontDriveMotor");
        rightRearDriveMotor = opMode.hardwareMap.get(DcMotorEx.class, "rightRearDriveMotor");
        launchMotor = opMode.hardwareMap.get(DcMotorEx.class, "launchMotor");

        intakeMotor = opMode.hardwareMap.get(DcMotorEx.class, "intakeMotor");

        // each side is flipped in comparison to the other, so set the right side to reverse
        // TODO: determine what we want for this
        for (DcMotorEx motor : new DcMotorEx[]{rightRearDriveMotor, rightFrontDriveMotor,
            leftFrontDriveMotor, intakeMotor}) {
            motor.setDirection(DcMotorSimple.Direction.FORWARD);
        }
        for (DcMotorEx motor : new DcMotorEx[]{leftRearDriveMotor}) {
            motor.setDirection(DcMotorSimple.Direction.REVERSE);
        }

        for (DcMotorEx motor : new DcMotorEx[]{leftFrontDriveMotor, leftRearDriveMotor, rightFrontDriveMotor,
                rightRearDriveMotor, intakeMotor}) {
            motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        }
        for (DcMotorEx motor : new DcMotorEx[]{launchMotor}) {
            // temporary, for debugging position
            motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        }
        for (DcMotorEx motor : new DcMotorEx[]{launchMotor}) {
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
     * Stops power to the launch motor
     */
    public void launchMotorSetStop() {
        launchMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        
    }
}
