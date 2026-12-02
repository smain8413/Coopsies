package com.github.smain8413.cmsm.screen.handler;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerContext;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.function.BiConsumer;

public class FinishScreenHandler extends ScreenHandler {
    public FinishScreenHandler(@Nullable ScreenHandlerType<?> type, int syncId, ScreenHandlerContext context) {
        super(type, syncId);
        context.run((BiConsumer<World, BlockPos>) (world, pos) -> Objects.requireNonNull(world.getServer()).close());
    }


    @Override
    public boolean canUse(PlayerEntity player) {
        return false;
    }
}
