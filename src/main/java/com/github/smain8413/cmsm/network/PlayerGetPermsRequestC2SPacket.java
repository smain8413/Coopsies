package com.github.smain8413.cmsm.network;

import com.github.smain8413.cmsm.Cmsm;
import io.netty.buffer.Unpooled;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.packet.c2s.play.CustomPayloadC2SPacket;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;

public class PlayerGetPermsRequestC2SPacket {
    public static final Identifier identifier = new Identifier(Cmsm.MODID, "player_perms_request_packet");

    public static @NotNull CustomPayloadC2SPacket getPacket() {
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
