package org.firstinspires.ftc.team20150;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous(name = "Biobuzz Back Auto")
public class WaitAuto extends BaseAutoOpMode{
        private Shooter shooter;

        private Intake intake;

        @Override
        public void runOpMode() {
            super.runOpMode();
            shooter = new Shooter(hardwareMap,telemetry);
            intake = new Intake(hardwareMap,telemetry);


            waitForStart();
            shooter.nextFlywheelMode();
            intake.run();
            shooter.setCurrentSpeed(0.47);

            driveForwardInches(0.5, -1, 10);


            sleep(7000);


            shooter.openGatekeeper();


            sleep(2000);
            intake.shortReverse();
            sleep(2000);
            intake.shortReverse();
            sleep(2000);
            shooter.closeGatekeeper();

            driveForwardInches(0.5,-8,20);

            strafeRightInches(0.5, -36, 15);




            super.stop();
            shooter.stop();
            intake.stop();



        }
}
