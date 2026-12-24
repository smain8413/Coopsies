package com.github.smain8413.cmsm.mixin.server.mixins;

import com.github.smain8413.cmsm.network.*;
import com.github.smain8413.cmsm.utils.interfaces.ServerExtras;
import com.github.smain8413.cmsm.utils.object_oriented.ProgressData;
import com.github.smain8413.cmsm.utils.object_oriented.SerializableServerData;
import io.netty.buffer.Unpooled;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.c2s.play.CustomPayloadC2SPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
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

    @Shadow public abstract void sendPacket(Packet<?> packet);

    /**
     * @author simi
     * @reason implementing custom payloads (really should just inject)
     */
    @Overwrite
    public void onCustomPayload(CustomPayloadC2SPacket packet) {
        System.out.println("received custom payload");
        PacketByteBuf buf = new PacketByteBuf(Unpooled.buffer());
        try {
            packet.write(buf);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Identifier identifier = buf.readIdentifier();
        ProgressData progressData = ((ServerExtras) server).coopsies$getProgressData();
        if (identifier.equals(PlayerVoteC2SPacket.identifier)) {
            System.out.println("type: vote");
            if (buf.readEnumConstant(PlayerVoteC2SPacket.VoteType.class).equals(PlayerVoteC2SPacket.VoteType.FINISH)) {
                progressData.addVoteToFinish(this.player);
            }
        } else if (identifier.equals(PlayerGetPermsRequestC2SPacket.identifier)) {
            System.out.println("type: perms request");
            sendPacket(PlayerGetPermsS2CPacket.getPlayerPermsS2CPacket(progressData.getPlayerPermissions(player)));
        } else if (identifier.equals(ServerDataRequestC2SPacket.identifier)) {
            System.out.println("type: server data request");
//            sendPacket(ServerDataS2CPacket.getServerDataS2CPacket(new SerializableServerData(server, )));
        }
    }
}
