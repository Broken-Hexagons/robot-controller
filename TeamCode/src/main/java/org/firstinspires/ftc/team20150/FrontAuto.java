package org.firstinspires.ftc.team20150;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous(name = "Biobuzz Front Auto")
public class FrontAuto extends BaseAutoOpMode{
    private Shooter shooter;

    private Intake intake;

    @Override
    public void runOpMode() {
        super.runOpMode();
        shooter = new Shooter(hardwareMap,telemetry);
        intake = new Intake(hardwareMap,telemetry);



        waitForStart();
        shooter.setCurrentSpeed(0.47);
        intake.run();
        driveForwardInches(0.5, -1, 10);

        sleep(2000);


        shooter.openGatekeeper();

        sleep(2000);
        intake.shortReverse();
        sleep(2000);
        intake.shortReverse();
        sleep(2000);
        shooter.closeGatekeeper();

        driveForwardInches(0.5,-3,10);


        driveForwardInches(0.5, 1, 10);


        strafeRightInches(0.5, 33, 15);

        turnRightDegrees(0.25, 5, 10 );

        driveForwardInches(0.5, -65, 15);

        strafeRightInches(0.2,3,10);


        super.stop();
        shooter.stop();
        intake.stop();



    }




}
