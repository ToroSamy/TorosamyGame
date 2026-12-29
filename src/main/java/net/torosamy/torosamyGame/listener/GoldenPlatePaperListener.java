package net.torosamy.torosamyGame.listener;

import io.papermc.paper.event.entity.EntityInsideBlockEvent;
import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyGame.parkour.ParkourGame;
import net.torosamy.torosamyGame.utils.ConfigUtil;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

public class GoldenPlatePaperListener implements Listener {
    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        if (!event.hasChangedBlock()) return;

        Block to = event.getTo().getBlock();
        if (to.getType() != Material.LIGHT_WEIGHTED_PRESSURE_PLATE) return;

        Player player = event.getPlayer();
        ParkourGame game = ParkourGame.getGame(player.getName());
        if (game == null) return;

        game.startLocation = to.getLocation().clone().add(0.5, 1, 0.5);
        player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.parkourStartLocationUpdate));
    }
}