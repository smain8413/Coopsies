package com.github.smain8413.cmsm.mixin.client.mixins;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.WindowEventHandler;
import net.minecraft.util.snooper.SnooperListener;
import net.minecraft.util.thread.ReentrantThreadExecutor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin extends ReentrantThreadExecutor<Runnable> implements SnooperListener, WindowEventHandler {
    public MinecraftClientMixin(String string) {
        super(string);
    }

    @Inject(method = "handleInputEvents", at=@At("RETURN"))
    private void onHandleInputEvents(CallbackInfo ci) {
        //todo coopsies config key handling
    }
}
