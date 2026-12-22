package com.github.smain8413.cmsm.network;

import com.github.smain8413.cmsm.Cmsm;
import com.github.smain8413.cmsm.utils.object_oriented.ProgressData;
import io.netty.buffer.Unpooled;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.packet.s2c.play.CustomPayloadS2CPacket;
import net.minecraft.util.Identifier;

import java.io.IOException;

public class PlayerGetPermsS2CPacket  {
    public static final Identifier identifier = new Identifier(Cmsm.MODID, "player_perms_packet");
    public static CustomPayloadS2CPacket getPlayerPermsS2CPacket(ProgressData.ProgressDataHelper.ResetPermissions permissions) {
        PacketByteBuf buf = new PacketByteBuf(Unpooled.buffer());
        buf.writeIdentifier(identifier);
        buf.writeEnumConstant(permissions);
        CustomPayloadS2CPacket packet = new CustomPayloadS2CPacket();
        try {
            packet.read(buf);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return packet;
    }
}
