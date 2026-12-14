package com.github.smain8413.cmsm.screen;

import com.github.smain8413.cmsm.network.PlayerVoteC2SPacket;
import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.network.packet.c2s.play.CustomPayloadC2SPacket;
import net.minecraft.text.LiteralText;
import net.minecraft.text.Text;

import java.util.Objects;

public class FinishScreen extends Screen {

    public FinishScreen(Text title) {
        super(title);
    }

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        this.renderBackgroundTexture(0);
//        renderBackground(matrices);
//        this.drawTexture(matrices, 0, 0, 0, 0, 1920, 680);
        super.render(matrices, mouseX, mouseY, delta);
    }

    @Override
    protected void init() {
        super.init();
        addButton(new ButtonWidget(143, 110, 125, 20, new LiteralText("Vote to finish early"), this::doSomething));
    }

    private void doSomething(ButtonWidget buttonWidget) {
        assert client != null;
        assert client.player != null;
        Objects.requireNonNull(client.getNetworkHandler()).sendPacket(PlayerVoteC2SPacket.getPacket(PlayerVoteC2SPacket.VoteType.FINISH));
    }


}
