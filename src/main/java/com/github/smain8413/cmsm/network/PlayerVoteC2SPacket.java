package com.github.smain8413.cmsm.network;

import com.github.smain8413.cmsm.Cmsm;
import io.netty.buffer.Unpooled;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.c2s.play.CustomPayloadC2SPacket;
import net.minecraft.util.Identifier;

import java.io.IOException;
import java.util.UUID;

public class PlayerVoteC2SPacket extends CustomPayloadC2SPacket implements Packet<ServerPlayPacketListener> {
    public static final Identifier identifier = new Identifier(Cmsm.MODID, "player_vote_packet");

    public static CustomPayloadC2SPacket getPacket(VoteType voteType) {
        PacketByteBuf buf = new PacketByteBuf(Unpooled.buffer());
        buf.writeIdentifier(identifier);
        buf.writeEnumConstant(voteType);
        CustomPayloadC2SPacket packet = new CustomPayloadC2SPacket();
        try {
            packet.read(buf);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return packet;
    }

    public static enum VoteType {
        RESET,
        FINISH,
        IGNORE
    }
}

