package com.github.smain8413.cmsm.mixin.server.mixins.condition;

import com.github.smain8413.cmsm.utils.interfaces.ServerExtras;
import com.github.smain8413.cmsm.utils.object_oriented.ProgressData;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Objects;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity {


    @Shadow protected boolean dead;

    public LivingEntityMixin(EntityType<?> type, World world) {
        super(type, world);
    }

    @Environment(EnvType.SERVER)
    @Inject(method = "onDeath", at = @At("HEAD"))
    private void onDeath(DamageSource source, CallbackInfo ci) {
//        LivingEntity ts = (LivingEntity) (Object) this;

        // assumes standard
        if (this.getType() != EntityType.ENDER_DRAGON
                || this.dead
                || this.removed) return;
        ProgressData progressData = ((ServerExtras) Objects.requireNonNull(getServer())).minecraftCoopMultiplayerSpeedrunMod$getProgressData();
        if(progressData.getProgressionLevel().compareTo(ProgressData.ProgressDataHelper.ProgressionLevel.DRAGON) < 0) {
            progressData.setProgressionLevel(ProgressData.ProgressDataHelper.ProgressionLevel.DRAGON);
            System.out.println(progressData.getProgressionLevel());
        }

    }

}


