package com.github.smain8413.cmsm.network;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.network.ServerPlayerInteractionManager;

import java.io.IOException;
import java.util.UUID;

public class PlayerVoteC2SPacket implements Packet<ServerPlayPacketListener> {
    VoteType voteType;

    public PlayerVoteC2SPacket() {
    }

    @Environment(EnvType.CLIENT)
    public PlayerVoteC2SPacket(VoteType voteType, UUID playerUUID) {
        this.voteType = voteType;

    }

    @Override
    public void read(PacketByteBuf buf) throws IOException {
        buf.readEnumConstant(VoteType.class);
    }

    @Override
    public void write(PacketByteBuf buf) throws IOException {
        buf.writeEnumConstant(this.voteType);
    }

    @Override
    public void apply(ServerPlayPacketListener listener) {

    }


    public static enum VoteType {
        RESET,
        FINISH
    }
}

