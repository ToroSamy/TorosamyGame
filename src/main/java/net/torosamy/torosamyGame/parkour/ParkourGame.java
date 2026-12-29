package net.torosamy.torosamyGame.parkour;

import net.torosamy.torosamyGame.utils.ConfigUtil;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

public class ParkourGame {
    private static final Map<String, ParkourGame> GAMES = new HashMap<>();

    private final Player player;

    private final long startTime;

    public Location startLocation;

    public boolean paused = false;

    public ParkourGame(Player player) {
        this.player = player;
        this.startTime = System.currentTimeMillis();
        this.startLocation = ConfigUtil.mainConfig.parkour.startLocation;
        GAMES.put(player.getName(), this);
    }

    public boolean start() {
        return ConfigUtil.mainConfig.parkour.startCommands.run(player);
    }

    public boolean retry() {
        player.teleport(startLocation);

        return ConfigUtil.mainConfig.parkour.retryCommands.run(player);
    }

    public boolean end() {
        return ConfigUtil.mainConfig.parkour.endCommands.run(player);
    }

    public boolean cancel() {
        return ConfigUtil.mainConfig.parkour.cancelCommands.run(player);
    }

    public long getStartTime() {
        return this.startTime;
    }

    public static ParkourGame getGame(String username) {
        return GAMES.get(username);
    }
    public static ParkourGame removeGame(String username) {
        return GAMES.remove(username);
    }


}
