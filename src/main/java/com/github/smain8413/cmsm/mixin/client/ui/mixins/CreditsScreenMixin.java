package com.github.smain8413.cmsm.mixin.client.ui.mixins;


import com.github.smain8413.cmsm.screen.FinishScreen;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.CreditsScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.LiteralText;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(CreditsScreen.class)
public abstract class CreditsScreenMixin extends Screen {

    @Shadow
    protected abstract void close();

    protected CreditsScreenMixin(Text title) {
        super(title);
    }

    @Inject(method = "close", at = @At("TAIL"))
    public void closed(CallbackInfo ci) {
        assert this.client != null;
        this.client.openScreen(new FinishScreen(new LiteralText("You've finished the run")));
        this.client.send(() -> client.openScreen(new FinishScreen(new LiteralText("congrats!"))));
    }
}
