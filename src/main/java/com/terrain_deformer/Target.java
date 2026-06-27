package com.terrain_deformer;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class Target {

    static int reach = ConstantVariables.reachBlock;

    //When we click on a block
    public static BlockHitResult getTargetBlock(Level level, Player player) {

        Vec3 start = player.getEyePosition();
        Vec3 end = player.getEyePosition().add(player.getLookAngle().scale(reach));
        Vec3 test = player.getEyePosition().add(player.getForward().scale(reach));

        BlockHitResult blockHitResult = level.clip(new ClipContext(
                start,
                end,
                ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE, player));

        return blockHitResult;
    }
}
