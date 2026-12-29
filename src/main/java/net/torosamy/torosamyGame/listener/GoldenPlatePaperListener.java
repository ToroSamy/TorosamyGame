package net.torosamy.torosamyGame.listener;

import io.papermc.paper.event.entity.EntityInsideBlockEvent;
import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyGame.parkour.ParkourGame;
import net.torosamy.torosamyGame.utils.ConfigUtil;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class GoldenPlatePaperListener implements Listener {
    @EventHandler
    public void onEntityInsideBlock(EntityInsideBlockEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;

        Block block = event.getBlock();

        if (block.getType() != Material.LIGHT_WEIGHTED_PRESSURE_PLATE) return;

        ParkourGame game = ParkourGame.getGame(player.getName());

        if (game == null) {
            return;
        }

        game.startLocation = block.getLocation();

        player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.parkourStartLocationUpdate));
    }
}