package com.github.smain8413.cmsm.ui;

import com.github.smain8413.cmsm.network.PlayerVoteC2SPacket;
import com.github.smain8413.cmsm.utils.interfaces.ServerExtras;
import com.github.smain8413.cmsm.utils.object_oriented.ProgressData;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.LiteralText;
import net.minecraft.text.Text;

import java.util.Objects;

public class FinishScreen extends Screen {

    public FinishScreen(Text title) {
        super(title);
    }


    private Text tooltipText;

    public void setTooltipText(String tooltipText) {
        this.tooltipText = new LiteralText(tooltipText);
    }

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        this.renderBackground(matrices,0);
        super.render(matrices, mouseX, mouseY, delta);
    }

    @Override
    protected void init() {
        super.init();
        int commonX = 15;
        int initialY = 15;
        int commonH = 20;
        int commonSpacing = 5 + commonH;
        int commonW = 125;

        setTooltipText("Change seed filter settings for next run");
        addButtonWithTooltipPf2(commonX, initialY, commonW, commonH, "Open Server Filters", (buttonWidget) -> {
            assert client != null;
            client.openScreen(new StructurePreferenceScreen(this));
        });

        setTooltipText("Cast your vote to reset the world early");
        addButtonWithTooltipPf2(commonX, initialY + commonSpacing, commonW, commonH, "Vote to Finish Early", this::doSomething);

    }

    private void doSomething(ButtonWidget buttonWidget) {
        assert client != null;
        assert client.player != null;
        Objects.requireNonNull(client.getNetworkHandler()).sendPacket(PlayerVoteC2SPacket.getPacket(PlayerVoteC2SPacket.VoteType.FINISH));
    }

    private void addButtonWithTooltip(int x, int y, int width, int height, Text message, ButtonWidget.PressAction onPress) {
        Text text = tooltipText.copy();
        addButton(new ButtonWidget(x, y, width, height, message, onPress, ((button, matrices, mouseX, mouseY) -> renderTooltip(matrices, client.textRenderer.wrapLines(text, Math.max(this.width / 2 - 43, 100)), mouseX, mouseY))));
    }
    private void addButtonWithTooltipPf2(int x, int y, int w, int h, String message, ButtonWidget.PressAction onPress) {
        Text text = tooltipText.copy();
        addButton(new ButtonWidget(x, y, w, h, new LiteralText(message), onPress, ((button, matrices, mouseX, mouseY) -> {
            assert client != null;
            renderTooltip(matrices, client.textRenderer.wrapLines(text, Math.min(this.width / 2 - 43, 150)), x+w, y+h/2);
        })));
    }
}
