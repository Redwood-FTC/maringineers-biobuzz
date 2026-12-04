package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.robotcore.external.Telemetry;

/**
 * Manages the pollen and nectar launch motors
 */
public class Launch {
    private final DcMotorEx pollenMotor;
    private final DcMotorEx nectarMotor;
    private final Layout layout;
    private final Hardware hardware;

    private double pollenSpeed;
    private double nectarSpeed;
    private double pollenTargetSpeed;
    private double nectarTargetSpeed;
    private double pollenTmpSpeed;
    private double nectarTmpSpeed;

    /**
     * Initialises the launch motors
     *
     * @param pollenMotor        pollen motor object
     * @param nectarMotor        nectar motor object
     * @param layout             layout object
     * @param hardware           hardware object
     * @param pollenInitialSpeed initial speed for pollen motor
     * @param nectarInitialSpeed initial speed for nectar motor
     */
    public Launch(DcMotorEx pollenMotor, DcMotorEx nectarMotor, Layout layout, Hardware hardware,
                  double pollenInitialSpeed, double nectarInitialSpeed) {
        this.pollenMotor = pollenMotor;
        this.nectarMotor = nectarMotor;
        this.layout = layout;
        this.hardware = hardware;
        this.pollenSpeed = pollenInitialSpeed;
        this.nectarSpeed = nectarInitialSpeed;
        this.pollenTmpSpeed = pollenInitialSpeed;
        this.nectarTmpSpeed = nectarInitialSpeed;
    }

    /**
     * Updates the launch motor speeds
     */
    private void updateSpeeds() {
        pollenTargetSpeed = pollenSpeed * pollenMotor.getMotorType().getMaxRPM()
                * pollenMotor.getMotorType().getTicksPerRev() / 60.0;
        nectarTargetSpeed = nectarSpeed * nectarMotor.getMotorType().getMaxRPM()
                * nectarMotor.getMotorType().getTicksPerRev() / 60.0;
        pollenTmpSpeed = pollenSpeed;
        nectarTmpSpeed = nectarSpeed;
    }

    /**
     * Lets you control the launch motor speeds via gamepad
     */
    public void runGamepad() {
        if (layout.increaseLaunchSpeed()) {
            pollenSpeed += .02;
            nectarSpeed += .02;
            updateSpeeds();
        } else if (layout.decreaseLaunchSpeed()) {
            pollenSpeed -= .02;
            nectarSpeed -= .02;
            updateSpeeds();
        }

        if (layout.launch()) {
            updateSpeeds();
        } else {
            pollenTargetSpeed = 0;
            nectarTargetSpeed = 0;
            pollenTmpSpeed = 0;
            nectarTmpSpeed = 0;
        }

        pollenMotor.setPower(pollenTmpSpeed);
        nectarMotor.setPower(nectarTmpSpeed);
    }

    /**
     * Stops the launch motors
     */
    public void stop() {
        pollenTargetSpeed = 0;
        nectarTargetSpeed = 0;
        pollenTmpSpeed = 0;
        nectarTmpSpeed = 0;
        pollenMotor.setVelocity(0);
        nectarMotor.setVelocity(0);
        pollenMotor.setPower(0);
        nectarMotor.setPower(0);
        hardware.launchMotorSetStop();
    }

    /**
     * Sends telemetry to the driver station
     *
     * @param telemetry the telemetry object from the Telemetry class
     */
    public void tel(Telemetry telemetry) {
        telemetry.addData("Pollen Launch speed", pollenSpeed);
        telemetry.addData("Pollen Launch target (ticks/s)", pollenTargetSpeed);
        telemetry.addData("Pollen Launch power", pollenTmpSpeed);
        telemetry.addData("Pollen Launch actual (ticks/s)", pollenMotor.getVelocity());
        telemetry.addData("Pollen Launch position (ticks)", pollenMotor.getCurrentPosition());

        telemetry.addData("Nectar Launch speed", nectarSpeed);
        telemetry.addData("Nectar Launch target (ticks/s)", nectarTargetSpeed);
        telemetry.addData("Nectar Launch power", nectarTmpSpeed);
        telemetry.addData("Nectar Launch actual (ticks/s)", nectarMotor.getVelocity());
        telemetry.addData("Nectar Launch position (ticks)", nectarMotor.getCurrentPosition());
    }
}
