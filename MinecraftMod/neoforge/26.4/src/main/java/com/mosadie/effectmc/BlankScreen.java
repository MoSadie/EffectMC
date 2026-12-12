package com.mosadie.effectmc;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public class BlankScreen extends Screen {

    protected BlankScreen() {
        super(Component.literal("Loading..."));
    }

    @Override
    public void extractBackground(final @NonNull GuiGraphicsExtractor graphics) {

        this.extractPanorama(graphics);
        this.extractBlurredBackground(graphics);
        this.extractMenuBackground(graphics);

        this.minecraft.gui.hud.extractDeferredSubtitles();
    }
}
