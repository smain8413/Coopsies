package com.github.smain8413.cmsm.network;

import com.github.smain8413.cmsm.Cmsm;
import com.github.smain8413.cmsm.utils.object_oriented.ProgressData;
import com.github.smain8413.cmsm.utils.object_oriented.SerializableServerData;
import io.netty.buffer.Unpooled;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.packet.c2s.play.CustomPayloadC2SPacket;
import net.minecraft.network.packet.s2c.play.CustomPayloadS2CPacket;
import net.minecraft.util.Identifier;

import java.io.IOException;

public class ServerDataS2CPacket extends CustomPayloadS2CPacket {
    public static final Identifier identifier = new Identifier(Cmsm.MODID, "server_data_packet");
    public static CustomPayloadS2CPacket getServerDataS2CPacket(SerializableServerData data) {
        PacketByteBuf buf = new PacketByteBuf(Unpooled.buffer());
        buf.writeIdentifier(identifier);
        buf.writeBytes(SerializableServerData.serialize(data));
        CustomPayloadS2CPacket packet = new CustomPayloadS2CPacket();
        try {
            packet.read(buf);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return packet;
    }
}
