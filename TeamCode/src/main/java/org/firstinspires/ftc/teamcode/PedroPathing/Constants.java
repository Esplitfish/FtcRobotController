package org.firstinspires.ftc.teamcode.PedroPathing;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("Front Left Motor");
        c.frontRightName.set("Front Right Motor");
        c.backLeftName.set("Back Left Motor");
        c.backRightName.set("Back Right Motor");
        c.frontLeftDirection.set(DcMotorEx.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorEx.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorEx.Direction.REVERSE);
        c.backRightDirection.set(DcMotorEx.Direction.FORWARD);
    });
    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("imu");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(-2.2553042886521704);
        c.yPodOffset.set(6.7531547080155665);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });
    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.22891406353119975);
                Controller secondaryTranslationalForward = Controller.proportional(0.08457762977834793);
                Controller primaryTranslationalLateral = Controller.proportional(0.28919309359431217);
                Controller secondaryTranslationalLateral = Controller.proportional(0.10684912070132029);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.017073218042921664));
                c.brake.set(Controller.proportionalFeedforward(0.014512235336483414));

                c.headingFeedback.set(Controller.proportional(1.8244856727389667));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.04647299121791613, 0.005473868972261597));

                c.linearBrakeCoefficients.set(Matrix.diag(0.056703081569743456, 0.05491227481055308));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0015067634908350366, 0.0016222483584628921));

                c.maxAchievableForwardVelocity.set(61.66139320697077);
                c.maxAchievableStrafeVelocity.set(51.99800062005105);
                c.naturalForwardDeceleration.set(30.52271598187269);
                c.naturalStrafeDeceleration.set(57.38067340209761);
            }
    );
    public static Follower create(HardwareMap h) {
        return new Follower(
            new PinpointLocalizer(h, localizerConfig),
            new Mecanum(h, drivetrainConfig),
            new Foresight(foresightConfig)
        );
    }
}