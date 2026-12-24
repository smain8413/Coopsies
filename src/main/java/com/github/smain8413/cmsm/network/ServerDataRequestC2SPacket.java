package com.github.smain8413.cmsm.network;

import com.github.smain8413.cmsm.Cmsm;
import io.netty.buffer.Unpooled;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.packet.c2s.play.CustomPayloadC2SPacket;
import net.minecraft.network.packet.s2c.play.CustomPayloadS2CPacket;
import net.minecraft.util.Identifier;

import java.io.IOException;

public class ServerDataRequestC2SPacket {
    public static final Identifier identifier = new Identifier(Cmsm.MODID, "server_data_request");

    public static CustomPayloadC2SPacket getPacket() {
        PacketByteBuf buf = new PacketByteBuf(Unpooled.buffer());
        buf.writeIdentifier(identifier);
        CustomPayloadC2SPacket packet = new CustomPayloadC2SPacket();
        try {
            packet.read(buf);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return packet;
    }

}
