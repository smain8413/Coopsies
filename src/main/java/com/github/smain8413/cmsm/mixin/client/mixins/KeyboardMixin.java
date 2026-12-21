package com.github.smain8413.cmsm.mixin.client.mixins;

import com.github.smain8413.cmsm.ui.FinishScreen;
import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.LiteralText;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.awt.event.WindowEvent;

@Mixin(Keyboard.class)
public class KeyboardMixin { //TODO make this show up in controls settings

    @Final
    @Shadow
    private MinecraftClient client;

    @Inject(method = "onKey", at=@At("TAIL"))
    private void keypress(long window, int key, int scancode, int i, int j, CallbackInfo ci) {
        if (window != client.getWindow().getHandle()) return;

//        if (InputUtil.isKeyPressed(MinecraftClient.getInstance().getWindow().getHandle(), GLFW.GLFW_KEY_P) || key == GLFW.GLFW_KEY_P) {
//            client.openScreen(new FinishScreen(new LiteralText("keyPress")));
//        }
    }
}
