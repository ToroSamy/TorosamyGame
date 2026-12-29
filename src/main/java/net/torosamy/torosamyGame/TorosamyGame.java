package net.torosamy.torosamyGame;

import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyGame.dropper.DropperHolder;
import net.torosamy.torosamyGame.fish.FishHolder;
import net.torosamy.torosamyGame.parkour.ParkourHolder;
import net.torosamy.torosamyGame.snow.SnowHolder;
import net.torosamy.torosamyGame.utils.CommandUtil;
import net.torosamy.torosamyGame.utils.ConfigUtil;
import net.torosamy.torosamyGame.utils.ListenerUtil;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class TorosamyGame extends JavaPlugin {
    private static TorosamyGame instance;

    public static final SnowHolder SNOW_HOLDER = new SnowHolder();

    public static final FishHolder FISH_HOLDER = new FishHolder();

    public static final DropperHolder DROPPER_HOLDER = new DropperHolder();

    public static final ParkourHolder PARKOUR_HOLDER = new ParkourHolder();

    @Override
    public void onEnable() {
        instance = this;
        ConfigUtil.initConfig();
        ConfigUtil.reloadConfig();
        CommandUtil.registerCommand();
        ListenerUtil.registerListener();

        SNOW_HOLDER.register();
        FISH_HOLDER.register();
        DROPPER_HOLDER.register();
        PARKOUR_HOLDER.register();

        Bukkit.getConsoleSender().sendMessage(MessageUtil.component("&b[服务器娘]&a插件 &eTorosamyGame &a成功开启喵~"));
    }

    @Override
    public void onDisable() {
        ConfigUtil.saveConfig();

        SNOW_HOLDER.unregister();
        FISH_HOLDER.unregister();
        DROPPER_HOLDER.unregister();
        PARKOUR_HOLDER.unregister();
        instance = null;

        Bukkit.getConsoleSender().sendMessage(MessageUtil.component("&b[服务器娘]&c插件 &eTorosamyGame &c成功关闭喵~"));
        Bukkit.getConsoleSender().sendMessage(MessageUtil.component("&b[服务器娘]&c作者 &eTorosamy|yweiyang"));
    }
    

    public static TorosamyGame getInstance() {
        return instance;
    }
}
