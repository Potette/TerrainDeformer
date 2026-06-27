package com.terrain_deformer;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;

import java.util.Objects;

public class TerrainDeformer extends Item {
    public TerrainDeformer(Properties properties) {
        super(properties);
    }

    @Override
    public @NonNull InteractionResult use(Level level, @NonNull Player player, @NonNull InteractionHand hand) {
        if (level.isClientSide()) {
            return InteractionResult.PASS;
        }

        int xAmount = 15;
        int yAmount = 15;
        int zAmount = 15;

        for(int i = 0; i < xAmount; i++) { //x
            for(int j = 0; j < yAmount; j++) { //y
                for(int k = 0; k < zAmount; k++) { //z

                    //Need to a way to make the point we click on to be the middle point of the hole
                    Target.getTargetBlock(level, player).getBlockPos().offset(5, 0, 0);

                    //Above the target
                    level.removeBlock(Target.getTargetBlock(level, player).getBlockPos().offset(i,-j, k), false);
                    //Below the target
                    level.removeBlock(Target.getTargetBlock(level, player).getBlockPos().offset(i, j, k), false);
                    //Debugging
                    //System.out.println("i = " + i + " j = " + j + " k = " + k);
                }
            }
        }
        return InteractionResult.SUCCESS;
    }
}
