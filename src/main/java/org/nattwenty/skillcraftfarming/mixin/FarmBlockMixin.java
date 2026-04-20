package org.nattwenty.skillcraftfarming.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import static net.minecraft.world.level.block.FarmBlock.MOISTURE;

@Mixin(FarmBlock.class)
public class FarmBlockMixin {
    @Unique
    private int lastUpdated = 0;

    @WrapMethod(method = "fallOn")
    private void fallOn(Level level, BlockState blockState, BlockPos blockPos, Entity entity, double d, Operation<Void> original) {}

    @WrapMethod(method = "randomTick")
    private void randomTick(BlockState blockState, ServerLevel serverLevel, BlockPos blockPos, RandomSource randomSource, Operation<Void> original) {

    }

    @WrapMethod(method = "tick")
    private void tick(BlockState blockState, ServerLevel serverLevel, BlockPos blockPos, RandomSource randomSource, Operation<Void> original) {
        if (blockState.getValue(MOISTURE) >= 1) {

        }

        original.call(blockState, serverLevel, blockPos, randomSource);
    }
}
