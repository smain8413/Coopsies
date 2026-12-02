package com.github.smain8413.cmsm.screen;

import com.github.smain8413.cmsm.network.PlayerVoteC2SPacket;
import com.github.smain8413.cmsm.screen.handler.FinishScreenHandler;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.network.Packet;
import net.minecraft.text.LiteralText;
import net.minecraft.text.Text;

import java.util.Objects;

public class FinishScreen extends Screen{

    protected FinishScreen(Text title) {
        super(title);
    }

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        super.render(matrices, mouseX, mouseY, delta);
    }

    @Override
    protected void init() {
        super.init();
        addButton(new ButtonWidget(0, 0, 125, 125, new LiteralText("Vote to finish early"), this::doSomething));
    }

    private void doSomething(ButtonWidget buttonWidget) {
        assert client != null;
        assert client.player != null;
        Objects.requireNonNull(client.getNetworkHandler()).sendPacket(new PlayerVoteC2SPacket(PlayerVoteC2SPacket.VoteType.FINISH, client.player.getUuid()));
    }


}
