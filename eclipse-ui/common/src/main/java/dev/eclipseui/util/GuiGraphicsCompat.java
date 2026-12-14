package dev.eclipseui.util;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

public final class GuiGraphicsCompat {

    private static final ResourceLocation WIDGETS_TEXTURE = new ResourceLocation("minecraft", "textures/gui/widgets.png");
    private static final ResourceLocation BUTTON_SPRITE = new ResourceLocation("minecraft", "widget/button");
    private static final ResourceLocation BUTTON_DISABLED_SPRITE = new ResourceLocation("minecraft", "widget/button_disabled");
    private static final ResourceLocation BUTTON_HIGHLIGHTED_SPRITE = new ResourceLocation("minecraft", "widget/button_highlighted");

    private GuiGraphicsCompat() {
    }

    public static void blitSprite(GuiGraphics graphics, ResourceLocation sprite, int x, int y, int width, int height) {
        int textureY;
        if (BUTTON_DISABLED_SPRITE.equals(sprite)) {
            textureY = 46;
        } else if (BUTTON_HIGHLIGHTED_SPRITE.equals(sprite)) {
            textureY = 86;
        } else if (BUTTON_SPRITE.equals(sprite)) {
            textureY = 66;
        } else {
            throw new IllegalArgumentException("Unsupported vanilla widget sprite for Minecraft 1.20.1: " + sprite);
        }

        // Minecraft 1.20.1 stores button states in widgets.png rather than GUI sprite atlases.
        graphics.setColor(1.0F, 1.0F, 1.0F, 1.0F);
        graphics.blitNineSliced(WIDGETS_TEXTURE, x, y, width, height, 20, 4, 200, 20, 0, textureY);
        graphics.setColor(1.0F, 1.0F, 1.0F, 1.0F);
    }
}
