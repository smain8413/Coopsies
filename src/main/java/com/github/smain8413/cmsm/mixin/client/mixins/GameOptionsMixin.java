package com.github.smain8413.cmsm.mixin.client.mixins;


import com.github.smain8413.cmsm.utils.interfaces.GameOptionsMixinExtras;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.options.GameOptions;
import net.minecraft.client.options.KeyBinding;
import org.apache.commons.lang3.ArrayUtils;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.File;

@Mixin(GameOptions.class)
public abstract class GameOptionsMixin implements GameOptionsMixinExtras {

    @Mutable
    @Shadow @Final public KeyBinding[] keysAll;

    @Override
    public KeyBinding getKeyCoopsies() {
        return keyCoopsies;
    }

    @Unique
    public KeyBinding keyCoopsies;

    @Inject(method = "<init>", at = @At(
            value = "INVOKE",
//            target = "Lorg/apache/commons/lang3/ArrayUtils;addAll([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;",
            target = "Lnet/minecraft/client/MinecraftClient;is64Bit()Z",
            shift = At.Shift.NONE)
    )
    private void onAddKeybinds(MinecraftClient client, File optionsFile, CallbackInfo ci) {
        this.keyCoopsies = new KeyBinding("key.openCoopsiesWorldConfig", GLFW.GLFW_KEY_P, "key.categories.misc"); //TODO why are there two???
        this.keysAll = ArrayUtils.add(keysAll, keyCoopsies);
    }
}
