package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths.*;
import static com.pedropathing.api.Paths.line;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.PedroPathing.Constants;


@Autonomous
public class AutoOpRed extends TeleOP{
    private Follower follower;
    private final PoseFactory pose_factory = PoseFactory.degrees();
    private final Pose start_pose = pose_factory.of(10, 131, 270);
    private final Pose end_pose = pose_factory.of(10, 116, 270);
    private Path start_to_end(){
        return line(start_pose, end_pose).linear(start_pose, end_pose);
    }

    private Command auto_routine(){
        return sequential(
                follow(follower, start_to_end())
        );
    }
    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        follower.setPose(start_pose);
    }
    @Override
    public void start(){
        schedule(auto_routine());
    }
    @Override
    public void loop(){
        follower.update();
        Scheduler.execute();
    }
}
