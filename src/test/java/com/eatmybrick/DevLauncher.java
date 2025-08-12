package com.eatmybrick;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class DevLauncher
{
    public static void main(String[] args) throws Exception
    {
        ExternalPluginManager.loadBuiltin(CustomClientPlugin.class);
        RuneLite.main(new String[] { "--developer-mode", "--debug" });
    }
}
