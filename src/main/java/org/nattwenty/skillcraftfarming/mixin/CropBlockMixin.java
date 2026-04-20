package org.nattwenty.skillcraftfarming.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.nattwenty.skillcraftfarming.crops.CropManager;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(CropBlock.class)
public class CropBlockMixin {

    @WrapMethod(method = "randomTick")
    private void randomTick(BlockState blockState, ServerLevel serverLevel, BlockPos blockPos, RandomSource randomSource, Operation<Void> original) {
        CropBlock crop_block = (CropBlock) (Object) this;
        int block_max_age = crop_block.getMaxAge();

        String name = blockState.getBlock().getName().getString();
        System.out.println(name);
        if (!CropManager.isCrop(name)) {
            original.call(blockState, serverLevel, blockPos, randomSource);
        }
    }
}
