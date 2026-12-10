package com.github.smain8413.cmsm.mixin.server.mixins.debug;


import com.github.smain8413.cmsm.Cmsm;
import com.github.smain8413.cmsm.reset.WorldReset;
import com.github.smain8413.cmsm.screen.FinishScreen;
import com.github.smain8413.cmsm.screen.handler.FinishScreenHandler;
import com.google.common.collect.Multimap;
import com.google.common.collect.MultimapBuilder;
import com.mojang.authlib.GameProfile;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerContext;
import net.minecraft.screen.ScreenHandlerListener;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.UUID;

@Mixin(ServerPlayerEntity.class)
public abstract class ServerPlayerEntityMixin extends PlayerEntity implements ScreenHandlerListener {

    @Shadow @Final public MinecraftServer server;

//    @Shadow public abstract void teleport(ServerWorld targetWorld, double x, double y, double z, float yaw, float pitch);

    @Shadow
    public abstract void openHandledScreen(ScreenHandler handler);

    public ServerPlayerEntityMixin(World world, BlockPos blockPos, GameProfile gameProfile) {
        super(world, blockPos, gameProfile);
    }

    @Inject(method = "startRiding", at = @At("HEAD"), cancellable = true)
    public void startRiding(Entity entity, boolean force, CallbackInfoReturnable<Boolean> cir){

        if (!Cmsm.debug) return;
        LOGGER.info("resetting world");
//        openHandledScreen(new FinishScreenHandler(null, 0, ScreenHandlerContext.create(world, new BlockPos(getPos()))));
        //openHandledScreen();
//        WorldReset.Reset(server);
//        this.inventory.insertStack(new ItemStack(Items.DIAMOND_SWORD));
        this.getAttributes().getCustomInstance(EntityAttributes.GENERIC_ATTACK_DAMAGE).addPersistentModifier(new EntityAttributeModifier("hi", 1000d, EntityAttributeModifier.Operation.ADDITION));
        world.setBlockState(new BlockPos(this.getPos()), Blocks.END_PORTAL.getDefaultState());

        cir.cancel();
    }


}
