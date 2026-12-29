package net.torosamy.torosamyGame.commands;

import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyGame.parkour.ParkourGame;
import net.torosamy.torosamyGame.utils.ConfigUtil;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.incendo.cloud.annotations.Argument;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.Permission;

public class ParkourCommands {
    @Command(value = "game parkour start")
    @Permission("torosamygame.parkour.use")
    public void start(Player player) {
        ParkourGame game = new ParkourGame(player);
        game.start();
    }

    @Command(value = "game parkour cancel")
    @Permission("torosamygame.parkour.use")
    public void cancel(Player player) {
        ParkourGame game = ParkourGame.getGame(player.getName());

        if (game == null) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.parkourGameNotFound));
            return;
        }

        game.cancel();

        ParkourGame.removeGame(player.getName());
    }

    @Command(value = "game parkour retry")
    @Permission("torosamygame.parkour.use")
    public void retry(Player player) {
        ParkourGame game = ParkourGame.getGame(player.getName());

        if (game == null) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.parkourGameNotFound));
            return;
        }

        game.retry();
    }


    @Command(value = "game parkour location <player> <x> <y> <z> [world] [pitch] [yaw]")
    @Permission("torosamygame.admin")
    public void parkourSetStartLocation(CommandSender commandSender,
                                        @Argument("player") Player player,
                                        @Argument("x") float x,
                                        @Argument("y") float y,
                                        @Argument("z") float z,
                                        @Argument("pitch") Float pitch,
                                        @Argument("yaw") Float yaw,
                                        @Argument(value = "world") World world) {

        ParkourGame game = ParkourGame.getGame(player.getName());

        if (game == null) {
            commandSender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.parkourGameNotFound));
            return;
        }

        game.startLocation = new Location(
                (world != null) ? world : player.getWorld(),
                x, y, z,
                (yaw != null) ? yaw : player.getLocation().getYaw(),
                (pitch != null) ? pitch : player.getLocation().getPitch()
        );
    }


    @Command(value = "game parkour end <player>")
    @Permission("torosamygame.admin")
    public void parkourEnd(CommandSender sender, @Argument("player") Player player) {
        ParkourGame game = ParkourGame.getGame(player.getName());

        if (game == null) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.parkourGameNotFound));
            return;
        }

        game.end();

        ParkourGame.removeGame(player.getName());
    }
}
