package com.corewars.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

public final class CoreWarsScreen extends Screen {
    public CoreWarsScreen() { super(Component.literal("CORE WARS")); }

    @Override
    protected void init() {
        int left = width / 2 - 108;
        int y = height / 2 - 62;
        addRenderableWidget(Button.builder(Component.literal("JOIN RED"), b -> CoreWarsClient.command("team red"))
            .bounds(left, y, 104, 22).build());
        addRenderableWidget(Button.builder(Component.literal("JOIN BLUE"), b -> CoreWarsClient.command("team blue"))
            .bounds(left + 112, y, 104, 22).build());
        addRenderableWidget(Button.builder(Component.literal("START MATCH"), b -> CoreWarsClient.command("start"))
            .bounds(left, y + 28, 216, 22).build());
        addRenderableWidget(Button.builder(Component.literal("ARMOURY"), b -> CoreWarsClient.command("shop"))
            .bounds(left, y + 56, 104, 22).build());
        addRenderableWidget(Button.builder(Component.literal("MATCH STATUS"), b -> CoreWarsClient.command("stats"))
            .bounds(left + 112, y + 56, 104, 22).build());
        addRenderableWidget(Button.builder(Component.literal("VOID REAPER · 40"), b -> CoreWarsClient.command("buy void_reaper"))
            .bounds(left, y + 84, 104, 22).build());
        addRenderableWidget(Button.builder(Component.literal("CORE BREAKER · 60"), b -> CoreWarsClient.command("buy core_breaker"))
            .bounds(left + 112, y + 84, 104, 22).build());
        addRenderableWidget(Button.builder(Component.literal("HELP"), b -> CoreWarsClient.command("help"))
            .bounds(left, y + 112, 104, 20).build());
        addRenderableWidget(Button.builder(Component.literal("CLOSE"), b -> onClose())
            .bounds(left + 112, y + 112, 104, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics, mouseX, mouseY, partialTick);
        graphics.fill(0, 0, width, height, 0x99081320);
        int center = width / 2;
        graphics.fill(center - 124, height / 2 - 112, center + 124, height / 2 + 92, 0xFF111C2C);
        graphics.fill(center - 124, height / 2 - 112, center + 124, height / 2 - 109, 0xFF35D1DA);
        graphics.fill(center - 124, height / 2 + 88, center + 124, height / 2 + 92, 0xFF35D1DA);
        graphics.drawCenteredString(font, Component.literal("CORE WARS"), center, height / 2 - 99, 0xFF7DF4F2);
        graphics.drawCenteredString(font, Component.literal("BUILD · DEFEND · RAID"), center, height / 2 - 84, 0xFFB4C6D8);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override public boolean isPauseScreen() { return false; }
}
