package net.torosamy.torosamyGame.commands;

import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyGame.dropper.DropperGame;
import net.torosamy.torosamyGame.utils.ConfigUtil;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.incendo.cloud.annotations.Argument;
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


    @Command(value = "game dropper location <player> <x> <y> <z> [world] [pitch] [yaw]")
    @Permission("torosamygame.admin")
    public void dropperSetStartLocation(CommandSender commandSender,
                                        @Argument("player") Player player,
                                        @Argument("x") float x,
                                        @Argument("y") float y,
                                        @Argument("z") float z,
                                        @Argument("pitch") Float pitch,
                                        @Argument("yaw") Float yaw,
                                        @Argument(value = "world") World world) {

        DropperGame game = DropperGame.getGame(player.getName());

        if (game == null) {
            commandSender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.dropperGameNotFound));
            return;
        }

        game.startLocation = new Location(
                (world != null) ? world : player.getWorld(),
                x, y, z,
                (yaw != null) ? yaw : player.getLocation().getYaw(),
                (pitch != null) ? pitch : player.getLocation().getPitch()
        );
    }
    @Command(value = "game dropper paused <player>")
    @Permission("torosamygame.admin")
    public void dropperPaused(CommandSender sender, @Argument("player") Player player) {
        DropperGame game = DropperGame.getGame(player.getName());

        if (game == null) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.dropperGameNotFound));
            return;
        }

        game.paused = true;
    }

    @Command(value = "game dropper continue <player>")
    @Permission("torosamygame.admin")
    public void dropperContinue(CommandSender sender, @Argument("player") Player player) {
        DropperGame game = DropperGame.getGame(player.getName());

        if (game == null) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.dropperGameNotFound));
            return;
        }

        game.paused = false;
    }

    @Command(value = "game dropper end <player>")
    @Permission("torosamygame.admin")
    public void dropperEnd(CommandSender sender, @Argument("player") Player player) {
        DropperGame game = DropperGame.getGame(player.getName());

        if (game == null) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.dropperGameNotFound));
            return;
        }

        game.end();

        DropperGame.removeGame(player.getName());
    }
}
