package net.torosamy.torosamyGame.listener;

import io.papermc.paper.event.entity.EntityLandEvent;
import net.torosamy.torosamyGame.dropper.DropperGame;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

public class DropperLandListener implements Listener {
    @EventHandler
    public void onEntityLand(EntityLandEvent event) {
        if (!(event.getEntity() instanceof Player player)) {
            return;
        }

        DropperGame game = DropperGame.getGame(player.getName());

        if (game == null || game.paused) {
            return;
        }

        event.setCancelled(true);
        game.retry();
    }

    @EventHandler
    public void onMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        DropperGame game = DropperGame.getGame(player.getName());
        if (game == null || game.paused) return;

        Location to = event.getTo();
        Material feetType = to.getBlock().getType();

        if (feetType == Material.WATER || feetType == Material.BUBBLE_COLUMN || player.isInWater()) {
            game.paused = true;
        }
    }
}
