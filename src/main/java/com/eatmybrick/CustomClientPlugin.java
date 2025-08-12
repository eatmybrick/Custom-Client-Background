package com.eatmybrick;

import com.google.inject.Provides;
import javax.inject.Inject;

import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.events.ConfigChanged;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;

@PluginDescriptor(
        name = "Custom Client Background",
        description = "Draw a custom image in the right sidebar (stretch/fit/fill/tile) with offsets. Uses an absolute image path.",
        tags = {"ui", "sidebar", "image", "background"}
)
public class CustomClientPlugin extends Plugin
{
    @Inject private CustomClientOverlay overlay;
    @Inject private OverlayManager overlayManager;

    @Override
    protected void startUp()
    {
        overlay.clearCache();
        overlayManager.add(overlay);
    }

    @Override
    protected void shutDown()
    {
        overlayManager.remove(overlay);
    }

    @Subscribe
    public void onConfigChanged(ConfigChanged e)
    {
        if ("customclientbackground".equals(e.getGroup()))
        {
            overlay.clearCache();
        }
    }

    @Provides
    CustomClientConfig provideConfig(ConfigManager configManager)
    {
        return configManager.getConfig(CustomClientConfig.class);
    }
}
