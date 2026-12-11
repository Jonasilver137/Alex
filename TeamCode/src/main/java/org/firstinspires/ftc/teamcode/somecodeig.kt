package org.firstinspires.ftc.teamcode.opmodes

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import com.qualcomm.robotcore.hardware.DcMotorEx
import com.qualcomm.robotcore.hardware.Servo
import kotlin.math.abs

@TeleOp(name="muh ops")
class somecodeig: LinearOpMode() {
    override fun runOpMode() {
        val upperleft_motor = hardwareMap.get("UL") as DcMotorEx
        val upperright_motor = hardwareMap.get("UR") as DcMotorEx
        val lowerleft_motor = hardwareMap.get("LL") as DcMotorEx
        val lowerright_motor = hardwareMap.get("LR") as DcMotorEx

        waitForStart()

        if (isStopRequested()) return

        while(opModeIsActive()){
            var y = -gamepad1.left_stick_y.toDouble() // Y is reversed
            var x = gamepad1.left_stick_x.toDouble() * 1.1 // * 1.1 needed to counteract imperfect strafing
            var rotate_x = gamepad1.right_stick_x.toDouble()

            var denominator = maxOf(abs(y), abs(x), abs(rotate_x), 1.0)
            upperleft_motor.setPower((y + x + rotate_x) / denominator)
            lowerright_motor.setPower((y + x - rotate_x) / denominator)
            upperright_motor.setPower((y - x - rotate_x) / denominator)
            lowerleft_motor.setPower((y - x + rotate_x) / denominator)

        }

    }
}