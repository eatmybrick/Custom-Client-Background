package com.eatmybrick;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;
import org.junit.Test;

public class CustomClientPluginTest
{
    @Test
    public void test() throws Exception
    {
        // Load your plugin class from src/main/java
        ExternalPluginManager.loadBuiltin(CustomClientPlugin.class);
        // Optional but handy while developing
        RuneLite.main(new String[] { "--developer-mode" });
    }
}
