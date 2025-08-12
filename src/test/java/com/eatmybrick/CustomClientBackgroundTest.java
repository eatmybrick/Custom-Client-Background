package com.eatmybrick;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class CustomClientBackgroundTest
{
    public static void main(String[] args) throws Exception
    {
        ExternalPluginManager.loadBuiltin(CustomClientPlugin.class);
        RuneLite.main(args); // picks up flags from the run config
    }
}
