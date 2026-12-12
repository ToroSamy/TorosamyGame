package net.torosamy.torosamyGame;

import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyGame.utils.CommandUtil;
import net.torosamy.torosamyGame.utils.ConfigUtil;
import net.torosamy.torosamyGame.utils.ListenerUtil;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class TorosamyGame extends JavaPlugin {
    private static TorosamyGame instance;

    @Override
    public void onEnable() {
        instance = this;
        ConfigUtil.initConfig();
        ConfigUtil.reloadConfig();
        CommandUtil.registerCommand();
        ListenerUtil.registerListener();

        Bukkit.getConsoleSender().sendMessage(MessageUtil.component("&b[服务器娘]&a插件 &eTorosamyGame &a成功开启喵~"));
    }

    @Override
    public void onDisable() {
        ConfigUtil.saveConfig();

        Bukkit.getConsoleSender().sendMessage(MessageUtil.component("&b[服务器娘]&c插件 &eTorosamyGame &c成功关闭喵~"));
        Bukkit.getConsoleSender().sendMessage(MessageUtil.component("&b[服务器娘]&c作者 &eTorosamy|yweiyang"));
    }
    

    public static TorosamyGame getInstance() {
        return instance;
    }
}
