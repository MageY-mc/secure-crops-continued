package net.zekk051.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FarmlandBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.zekk051.SecureCrops;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FarmlandBlock.class)
public abstract class FarmlandMixin extends Block {
    protected FarmlandMixin(Properties properties) {
        super(properties);
    }

    @Shadow
    private static boolean shouldMaintainFarmland(BlockGetter level, BlockPos pos) {
        return false;
    }

    @Inject(
        method = "fallOn",
        cancellable = true,
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/level/block/FarmlandBlock;turnToBaseBlock(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)V"
        )
    )
    private void securecrops$cancelTrample(Level level, BlockState state, BlockPos pos, Entity entity, double fallDistance, CallbackInfo ci) {
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }
        if (SecureCrops.SECURE_FARMLAND_AND_CROPS == null
            || SecureCrops.SECURE_FARMLAND_BREAK_CROPS == null
            || SecureCrops.SECURE_FARMLAND_IF_EMPTY == null) {
            return;
        }

        boolean secureFarmlandAndCrops = serverLevel.getGameRules().get(SecureCrops.SECURE_FARMLAND_AND_CROPS);
        boolean secureFarmlandBreakCrops = serverLevel.getGameRules().get(SecureCrops.SECURE_FARMLAND_BREAK_CROPS);
        boolean secureFarmlandIfEmpty = serverLevel.getGameRules().get(SecureCrops.SECURE_FARMLAND_IF_EMPTY);
        boolean hasCrop = shouldMaintainFarmland(level, pos);

        if (hasCrop && secureFarmlandAndCrops) {
            ci.cancel();
            return;
        }

        if (hasCrop && secureFarmlandBreakCrops) {
            ci.cancel();
            securecrops$breakCrop(level, pos, entity);
            return;
        }

        if (!hasCrop && secureFarmlandIfEmpty) {
            ci.cancel();
        }
    }

    @Unique
    private static void securecrops$breakCrop(Level level, BlockPos pos, Entity entity) {
        level.destroyBlock(pos.above(), true, entity);
    }
}
