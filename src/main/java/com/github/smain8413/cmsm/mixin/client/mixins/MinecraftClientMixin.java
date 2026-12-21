package com.github.smain8413.cmsm.mixin.client.mixins;

import com.github.smain8413.cmsm.ui.FinishScreen;
import com.github.smain8413.cmsm.utils.interfaces.GameOptionsMixinExtras;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.WindowEventHandler;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.options.GameOptions;
import net.minecraft.text.LiteralText;
import net.minecraft.util.snooper.SnooperListener;
import net.minecraft.util.thread.ReentrantThreadExecutor;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin extends ReentrantThreadExecutor<Runnable> implements SnooperListener, WindowEventHandler {
    @Shadow @Final public GameOptions options;

    @Shadow public abstract void openScreen(@Nullable Screen screen);

    @Shadow @Nullable public ClientPlayerEntity player;

    public MinecraftClientMixin(String string) {
        super(string);
    }

    @Inject(method = "handleInputEvents", at=@At("RETURN"))
    private void onHandleInputEvents(CallbackInfo ci) {
        while(((GameOptionsMixinExtras)this.options).getKeyCoopsies().wasPressed()) {
            this.openScreen(new FinishScreen(new LiteralText("Configure Coopsies")));
        }
    }
}
