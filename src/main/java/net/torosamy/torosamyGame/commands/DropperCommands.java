package net.torosamy.torosamyGame.commands;

import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyGame.dropper.DropperGame;
import net.torosamy.torosamyGame.utils.ConfigUtil;
import org.bukkit.entity.Player;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.Permission;

public class DropperCommands {
    @Command(value = "game dropper start")
    @Permission("torosamygame.dropper.use")
    public void start(Player player) {
        DropperGame game = new DropperGame(player);
        game.start();
    }

    @Command(value = "game dropper cancel")
    @Permission("torosamygame.dropper.use")
    public void cancel(Player player) {
        DropperGame game = DropperGame.getGame(player.getName());

        if (game == null) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.dropperGameNotFound));
            return;
        }

        game.cancel();

        DropperGame.removeGame(player.getName());
    }

    @Command(value = "game dropper retry")
    @Permission("torosamygame.dropper.use")
    public void retry(Player player) {
        DropperGame game = DropperGame.getGame(player.getName());

        if (game == null) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.dropperGameNotFound));
            return;
        }

        game.retry();
    }
}
