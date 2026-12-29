package net.torosamy.torosamyGame.parkour;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyGame.TorosamyGame;
import net.torosamy.torosamyGame.parkour.ParkourGame;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.time.Duration;

public class ParkourHolder extends PlaceholderExpansion {
    @Override
    public @NonNull String getIdentifier() {
        return "game-parkour";
    }

    @Override
    public @NonNull String getAuthor() {
        return "Torosamy";
    }

    @Override
    public @NonNull String getVersion() {
        return TorosamyGame.getInstance().getDescription().getVersion();
    }

    @Override
    public @Nullable String onRequest(OfflinePlayer player, @NonNull String params) {
        if (player == null) {
            return null;
        }

        ParkourGame game = ParkourGame.getGame(player.getName());
        if (game == null) {
            return null;
        }

        if ("start_time".equals(params)) {
            return MessageUtil.pareTimestamp(game.getStartTime());
        }

        if ("duration".equals(params)) {
            Duration duration = Duration.ofMillis(System.currentTimeMillis() - game.getStartTime());

            return String.valueOf(duration.getSeconds());
        }

        return null;
    }

    @Override
    public String onPlaceholderRequest(Player player, @NonNull String identifier) {
        return onRequest(player, identifier);
    }

}

