package com.github.smain8413.cmsm.mixin.client.mixins;

import com.github.smain8413.cmsm.network.PlayerGetPermsS2CPacket;
import com.github.smain8413.cmsm.ui.FinishScreen;
import com.github.smain8413.cmsm.utils.object_oriented.ProgressData;
import io.netty.buffer.Unpooled;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.s2c.play.CustomPayloadS2CPacket;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.IOException;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPlayNetworkHandlerMixin implements ClientPlayPacketListener {
    @Shadow private MinecraftClient client;
    @Inject(method = "onCustomPayload", at = @At("TAIL"))
    private void customPayload(CustomPayloadS2CPacket packet, CallbackInfo ci) {
        System.out.println("recieved custom payload");
        PacketByteBuf buf = new PacketByteBuf(Unpooled.buffer());
        try {
            packet.write(buf);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Identifier identifier = buf.readIdentifier();
        if (identifier.equals(PlayerGetPermsS2CPacket.identifier)) {
            System.out.println("type: player perms");
            if (client.currentScreen instanceof FinishScreen) {
                ((FinishScreen) client.currentScreen).showHidden(buf.readEnumConstant(ProgressData.ProgressDataHelper.ResetPermissions.class));
            }
        }
    }
}
