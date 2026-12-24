package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

/**
 * FTC Software Training — Project 1: Your First Program
 *
 * Combines all Project 1 exercises into a single TeleOp program:
 *  1. "Hello world!" telemetry message
 *  2. Elapsed-time stopwatch (seconds since Start)
 *  3. Gamepad input telemetry (joysticks, triggers, and dpad_up)
 *  4. Rising-edge 'A' button timer (resets once per press, not while held)
 */
@TeleOp(name = "MyTeleOp")
public class MyTeleOp extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {
        // Init stage: create timers before the user presses Start
        ElapsedTime runTimer = new ElapsedTime();
        ElapsedTime buttonTimer = new ElapsedTime();

        // Display a message on the Driver Station while waiting to start
        telemetry.addLine("Hello world! Ready to start.");
        telemetry.update();

        // Wait until the driver presses the Play/Start button on the Driver Station
        waitForStart();

        // Reset both timers right as the OpMode starts
        runTimer.reset();
        buttonTimer.reset();

        // Tracks whether the 'A' button was already pressed on the previous loop iteration
        boolean wasAPressed = false;

        // Main loop: keeps running until the driver presses Stop
        while (opModeIsActive()) {
            // Read current 'A' button state from gamepad1 (User 1: press Start + A)
            boolean isAPressed = gamepad1.a;

            // Rising-edge detection: only reset the timer on the transition from released -> pressed
            if (isAPressed && !wasAPressed) {
                buttonTimer.reset();
            }
            wasAPressed = isAPressed;

            // Round both timers to two decimal places for clean display
            double secondsSinceStart = Math.round(runTimer.seconds() * 100.0) / 100.0;
            double secondsSinceButtonPress = Math.round(buttonTimer.seconds() * 100.0) / 100.0;

            // Hello World & timer telemetry
            telemetry.addLine("hello world!");
            telemetry.addData("Seconds since start", secondsSinceStart);
            telemetry.addData("Seconds since A press", secondsSinceButtonPress);

            // Joystick telemetry: X is -1 (left) to +1 (right); Y is -1 (up) to +1 (down)
            telemetry.addData("Right stick Y (-1=up)", "%.2f", gamepad1.right_stick_y);
            telemetry.addData("Left stick X", "%.2f", gamepad1.left_stick_x);
            telemetry.addData("Left stick Y (-1=up)", "%.2f", gamepad1.left_stick_y);

            // Trigger telemetry: 0.0 (released) to 1.0 (fully pressed)
            telemetry.addData("Left trigger", "%.2f", gamepad1.left_trigger);
            telemetry.addData("Right trigger", "%.2f", gamepad1.right_trigger);

            // D-pad up button state
            telemetry.addData("D-pad up", gamepad1.dpad_up ? "HELD DOWN" : "released");

            // Push all queued telemetry lines to the Driver Station screen
            telemetry.update();
        }
    }
}
