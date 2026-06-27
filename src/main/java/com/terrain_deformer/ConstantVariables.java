package com.terrain_deformer;

import net.minecraft.world.phys.Vec3;

public class ConstantVariables {

    public static float volume = 0.4F;
    public static float pitch = 1.0F;
    public static double lessThanTheta = Math.PI;
    public static double lessThanPhi = Math.PI * 2;
    public static double incrementPhi;
    //Decrease: Bigger hole
    //Increase: Smaller hole
    public static double incrementTheta = incrementPhi = 0.4;
    public static int increment = 0;
    public static double theta;
    public static double phi;
    //Positive: West
    public static double x;
    //Depth
    public static double y;
    //Positive: South
    public static double z;
    public static double r = 2;
    public static int reachBlock = 512;
}
