package net.torosamy.torosamyGame.utils;


import net.torosamy.torosamyGame.TorosamyGame;
import net.torosamy.torosamyGame.listener.*;


public class ListenerUtil {
    public static void registerListener() {
        TorosamyGame.getInstance().getServer().getPluginManager().registerEvents(new QuitListener(), TorosamyGame.getInstance());
        TorosamyGame.getInstance().getServer().getPluginManager().registerEvents(new FishingListener(), TorosamyGame.getInstance());
        TorosamyGame.getInstance().getServer().getPluginManager().registerEvents(new SnowballListener(), TorosamyGame.getInstance());
        TorosamyGame.getInstance().getServer().getPluginManager().registerEvents(new DropperLandListener(), TorosamyGame.getInstance());
        TorosamyGame.getInstance().getServer().getPluginManager().registerEvents(new GoldenPlatePaperListener(), TorosamyGame.getInstance());
     }
}
