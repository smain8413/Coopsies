package com.github.smain8413.cmsm.ui;

import com.github.smain8413.cmsm.network.PlayerGetPermsRequestC2SPacket;
import com.github.smain8413.cmsm.network.PlayerVoteC2SPacket;
import com.github.smain8413.cmsm.utils.object_oriented.ProgressData;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonListWidget;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.options.CyclingOption;
import net.minecraft.client.options.Option;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.server.PlayerManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.LiteralText;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.util.Formatting;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class
FinishScreen extends Screen {
    private static final int commonX = 15;
    private static final int initialY = 15;
    private static final int commonH = 20;
    private static final int commonSpacing = 5 + commonH;
    private static final int commonW = 125;
    private boolean loadingPerms = true;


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
        drawCenteredString(matrices, textRenderer, "ADMIN Panel", commonX + commonW/2, initialY + (int)(commonSpacing * 2.25), Objects.requireNonNull(TextColor.fromFormatting(Formatting.WHITE)).getRgb());
        if (loadingPerms) {
            drawStringWithShadow(matrices, textRenderer, "Loading...", commonX + 5, commonH+commonSpacing*3, Objects.requireNonNull(TextColor.parse("#4BB3D2")).getRgb());
        } else {
        }
        super.render(matrices, mouseX, mouseY, delta);
    }

    @Override
    protected void init() {
        super.init();

        setTooltipText("Change seed filter settings for next run");
        addButtonWithTooltipPf2(commonX, initialY, commonW, commonH, "Open Server Filters", (buttonWidget) -> {
            assert client != null;
            client.openScreen(new StructurePreferenceScreen(this));
        });

        setTooltipText("Cast your vote to reset the world early");
        addButtonWithTooltipPf2(commonX, initialY + commonSpacing, commonW, commonH, "Vote to Finish Early", this::doSomething);

        assert client != null;
        Objects.requireNonNull(client.getNetworkHandler()).sendPacket(PlayerGetPermsRequestC2SPacket.getPacket());
    }

    public void showHidden(ProgressData.ProgressDataHelper.ResetPermissions permissions) {
        loadingPerms = false;
        if (Objects.requireNonNull(permissions).compareTo(ProgressData.ProgressDataHelper.ResetPermissions.ADMIN) >= 0) {

//            setTooltipText("cycle player left");
//            addButtonWithTooltipPf2(commonX, initialY + commonSpacing * 3, 18, commonH, "<", button -> {});
//            setTooltipText("cycle player right");
//            addButtonWithTooltipPf2(commonX+commonW-18, initialY + commonSpacing * 3, 18, commonH, ">", button -> {});
//            setTooltipText("player to affect");
//            addButtonWithTooltipPf2(commonX+20, initialY + commonSpacing * 3, commonW - 40, commonH, "[Placeholder]", (buttonWidget) -> {});
            //MinecraftClient client, int width, int height, int top, int bottom, int itemHeight
            CycleButton<UUID> players = new CycleButton<UUID>(commonX, initialY+commonSpacing*3, commonW, commonH, new LiteralText("placeholder"));
            addButton(players);
            assert client != null; //TODO fix server call here
            for (ServerPlayerEntity entry : Objects.requireNonNull(client.getServer()).getPlayerManager().getPlayerList()) {
                if(entry == null) continue;
                players.addOption(entry.getDisplayName(), entry.getUuid());
            }
        }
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
