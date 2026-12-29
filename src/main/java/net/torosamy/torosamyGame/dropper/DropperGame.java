package net.torosamy.torosamyGame.dropper;

import net.torosamy.torosamyGame.utils.ConfigUtil;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

public class DropperGame {
    private static final Map<String, DropperGame> GAMES = new HashMap<>();

    private final Player player;

    private final long startTime;

    public Location startLocation;

    public boolean paused = false;

    public DropperGame(Player player) {
        this.player = player;
        this.startTime = System.currentTimeMillis();
        this.startLocation = ConfigUtil.mainConfig.dropper.startLocation;
        GAMES.put(player.getName(), this);
    }

    public boolean start() {
        return ConfigUtil.mainConfig.dropper.startCommands.run(player);
    }

    public boolean retry() {
        player.teleport(startLocation);

        return ConfigUtil.mainConfig.dropper.retryCommands.run(player);
    }

    public boolean end() {
        return ConfigUtil.mainConfig.dropper.endCommands.run(player);
    }

    public boolean cancel() {
        return ConfigUtil.mainConfig.dropper.cancelCommands.run(player);
    }

    public long getStartTime() {
        return this.startTime;
    }

    public static DropperGame getGame(String username) {
        return GAMES.get(username);
    }
    public static DropperGame removeGame(String username) {
        return GAMES.remove(username);
    }


}
