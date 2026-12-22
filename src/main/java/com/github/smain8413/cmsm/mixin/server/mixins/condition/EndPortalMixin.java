package com.github.smain8413.cmsm.mixin.server.mixins.condition;

import com.github.smain8413.cmsm.utils.interfaces.ServerExtras;
import com.github.smain8413.cmsm.utils.object_oriented.ProgressData;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.EndPortalBlock;
import net.minecraft.entity.Entity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.GameMode;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Objects;

@Mixin(EndPortalBlock.class)
public abstract class EndPortalMixin extends BlockWithEntity {
    protected EndPortalMixin(Settings settings) {
        super(settings);
    }

    @Inject(method = "onEntityCollision", at = @At("HEAD"))
    private void entityCollide(BlockState state, World world, BlockPos pos, Entity entity, CallbackInfo ci) {
        if (!(entity instanceof ServerPlayerEntity)) return;
        assert entity instanceof ServerPlayerEntity;
        ProgressData progressData = ((ServerExtras) Objects.requireNonNull(world.getServer())).coopsies$getProgressData();
        if (progressData.getProgressionLevel().compareTo(ProgressData.ProgressDataHelper.ProgressionLevel.DRAGON) >= 0) return;
//        System.out.println(world.getRegistryKey());
        if (world.getRegistryKey().equals(World.END)) {
            progressData.setProgressionLevel(ProgressData.ProgressDataHelper.ProgressionLevel.END_PORTAL);
            ((ServerExtras) world.getServer()).coopsies$getProgressData().addPlayerFinish((ServerPlayerEntity) entity,
                    ProgressData.ProgressDataHelper.ProgressionLevel.END_PORTAL);
        }
    }
}
