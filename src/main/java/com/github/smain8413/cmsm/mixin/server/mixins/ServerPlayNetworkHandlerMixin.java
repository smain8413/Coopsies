package com.github.smain8413.cmsm.mixin.server.mixins;

import com.github.smain8413.cmsm.network.PlayerVoteC2SPacket;
import com.github.smain8413.cmsm.utils.interfaces.ServerExtras;
import com.github.smain8413.cmsm.utils.object_oriented.ProgressData;
import io.netty.buffer.Unpooled;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.c2s.play.CustomPayloadC2SPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

import java.io.IOException;

@Mixin(ServerPlayNetworkHandler.class)
public abstract class ServerPlayNetworkHandlerMixin implements ServerPlayPacketListener {
    @Shadow
    @Final
    private MinecraftServer server;

    @Shadow
    public ServerPlayerEntity player;

    /**
     * @author simi
     * @reason adding custom payloads
     */
    @Overwrite
    public void onCustomPayload(CustomPayloadC2SPacket packet) {
        System.out.println("recieved custom payload");
        PacketByteBuf buf = new PacketByteBuf(Unpooled.buffer());
        try {
            packet.write(buf);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        if (buf.readIdentifier().equals(PlayerVoteC2SPacket.identifier)) {
            System.out.println("type: vote");
            ProgressData progressData = ((ServerExtras) server).minecraftCoopMultiplayerSpeedrunMod$getProgressData();
            if (buf.readEnumConstant(PlayerVoteC2SPacket.VoteType.class).equals(PlayerVoteC2SPacket.VoteType.FINISH)) {
                progressData.addVoteToFinish(this.player);
            }
        }
    }
}
