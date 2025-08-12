package com.eatmybrick;

import net.runelite.client.config.Alpha;
import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.Range;

@ConfigGroup("customclientbackground")
public interface CustomClientConfig extends Config
{
    enum ImageMode { STRETCH, FIT, FILL, TILE }

    @ConfigItem(
            keyName = "imagePath",
            name = "Image path",
            description = "Absolute path to a PNG/JPG that appears left of the RuneLite sidebar (behind MiniMap and Inventory UI)"
    )
    default String imagePath() { return ""; }

    @ConfigItem(
            keyName = "imageMode",
            name = "Image mode",
            description = "How the image is placed in the sidebar"
    )
    default ImageMode imageMode() { return ImageMode.FIT; }

    @Range(min = 0, max = 255)
    @ConfigItem(
            keyName = "imageOpacity",
            name = "Image opacity",
            description = "Opacity of the image (0-255)"
    )
    default int imageOpacity() { return 255; }

    @Alpha
    @ConfigItem(
            keyName = "fallbackColor",
            name = "Fallback color",
            description = "Used if the image cannot be loaded"
    )
    default java.awt.Color fallbackColor() { return java.awt.Color.BLACK; }

    @Range(min = -10000, max = 10000)
    @ConfigItem(
            keyName = "imageOffsetX",
            name = "Image offset X",
            description = "Horizontal offset inside the sidebar (px; negative=left, positive=right)"
    )
    default int imageOffsetX() { return 0; }

    @Range(min = -10000, max = 10000)
    @ConfigItem(
            keyName = "imageOffsetY",
            name = "Image offset Y",
            description = "Vertical offset inside the sidebar (px; negative=up, positive=down)"
    )
    default int imageOffsetY() { return 0; }
}
