package net.torosamy.torosamyGame.snow;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import net.torosamy.torosamyGame.TorosamyGame;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class SnowHolder extends PlaceholderExpansion {
    @Override
    public @NonNull String getIdentifier() {
        return "game-snow";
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


        SnowGame game = SnowGame.getSnowGame(player.getName());
        if (game == null) {
            return null;
        }

        switch (params) {
            case "sender_score" -> {
                return String.valueOf(game.senderScore);
            }
            case "receiver_score" -> {
                return String.valueOf(game.receiverScore);
            }
            case "score" -> {
                if (game.isReceiver(player.getName())) {
                    return String.valueOf(game.receiverScore);
                }
                if (game.isSender(player.getName())) {
                    return String.valueOf(game.senderScore);
                }
                return null;
            }
            case "seconds" -> {
                return String.valueOf(game.getSecond());
            }
        }

        return null;
    }

    @Override
    public String onPlaceholderRequest(Player player, @NonNull String identifier) {
        return onRequest(player, identifier);
    }

}
