package net.torosamy.torosamyGame.rps;

import net.torosamy.torosamyCore.menu.MenuHolder;
import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyGame.config.LangConfig;
import net.torosamy.torosamyGame.utils.ConfigUtil;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jspecify.annotations.NonNull;

import java.util.List;

public class RPSGameGUI extends MenuHolder {
    private static final List<Integer> FRAME_ITEM_SLOTS = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 17, 18, 26, 27, 28, 29, 30, 31, 32, 33, 34);

    public static final int CONFIRM_ITEM_SLOT = 35;

    public static final int CURRENT_OPTION_SLOT = 13;

    public static final int ROCK_SLOT = 21;

    public static final int PAPER_SLOT = 22;

    public static final int SCISSORS_SLOT = 23;

    public final Player owner;

    private Option option = Option.ROCK;

    private boolean isConfirm = false;

    public RPSGameGUI(Player player) {
        super(player.getName(), ConfigUtil.langConfig.rpsMenuTitle, 36, true, FRAME_ITEM_SLOTS);
        this.owner = player;

        inventory.setItem(ROCK_SLOT, getItem(Material.STONE, ConfigUtil.langConfig.rpsStoneDisplay));
        inventory.setItem(PAPER_SLOT, getItem(Material.PAPER, ConfigUtil.langConfig.rpsPaperDisplay));
        inventory.setItem(SCISSORS_SLOT, getItem(Material.SHEARS, ConfigUtil.langConfig.rpsScissorsDisplay));
        inventory.setItem(CURRENT_OPTION_SLOT, getItem(Material.NETHER_STAR, ConfigUtil.langConfig.rpsOptionDisplay.replace("%option%", Option.ROCK.getDisplayName())));
        inventory.setItem(CONFIRM_ITEM_SLOT, getItem(Material.NETHER_STAR, ConfigUtil.langConfig.rpsConfirmDisplay));
    }

    public void close() {
        if (!this.owner.isOnline()) {
            return;
        }
        this.owner.closeInventory();
    }


    private ItemStack getItem(Material material, String name) {
        ItemStack item = new ItemStack(material, 1);
        ItemMeta meta = item.getItemMeta();
        meta.itemName(MessageUtil.component(name));
        item.setItemMeta(meta);
        return item;
    }

    private void updateOption(Option option) {
        this.option = option;
        ItemStack item = new ItemStack(Material.NETHER_STAR);
        ItemMeta meta = item.getItemMeta();
        meta.itemName(MessageUtil.component(ConfigUtil.langConfig.rpsOptionDisplay.replace("%option%", option.getDisplayName())));
        item.setItemMeta(meta);
        this.inventory.setItem(CURRENT_OPTION_SLOT, item);
    }


    public Option getOption() {
        return this.option;
    }


    private void confirm() {
        isConfirm = true;
        ItemStack item = this.inventory.getItem(CONFIRM_ITEM_SLOT);
        if (item == null || item.getType() == Material.AIR) {
            return;
        }

        ItemMeta meta = item.getItemMeta();
        meta.itemName(MessageUtil.component(ConfigUtil.langConfig.rpsFinishDisplay));
        item.setItemMeta(meta);
        
        this.inventory.setItem(CONFIRM_ITEM_SLOT, item);
    }

    @Override
    protected void handleClick(@NonNull InventoryClickEvent event, @NonNull Player player) {
        RPSGame game = RPSGame.getGame(player.getName());

        if (game == null || isConfirm) {
            return;
        }


        if (RPSGameGUI.CONFIRM_ITEM_SLOT == event.getSlot()) {
            confirm();
            return;
        }

        if (RPSGameGUI.PAPER_SLOT == event.getSlot()) {
            updateOption(RPSGameGUI.Option.PAPER);
            return;
        }

        if (RPSGameGUI.ROCK_SLOT == event.getSlot()) {
            updateOption(RPSGameGUI.Option.ROCK);
            return;
        }

        if (RPSGameGUI.SCISSORS_SLOT == event.getSlot()) {
            updateOption(RPSGameGUI.Option.SCISSORS);
            return;
        }
    }

    @Override
    protected void handleCloseGUI(@NonNull InventoryCloseEvent event, @NonNull Player player) {
        RPSGame game = RPSGame.getGame(player.getName());

        if (game == null) {
            return;
        }

        RPSGame.delete(player.getName());

        Player receiver = game.getReceiver();
        receiver.closeInventory();
        receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.rpsCloseMenu));

        Player sender = game.getSender();
        sender.closeInventory();
        sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.rpsCloseMenu));
    }
    public boolean isConfirm() {
        return this.isConfirm;
    }

    public enum Option {
        ROCK,
        PAPER,
        SCISSORS;

        public String getDisplayName() {
            LangConfig config = ConfigUtil.langConfig;
            if (this == SCISSORS) {
                return config.rpsScissorsDisplay;
            }

            if (this == PAPER) {
                return config.rpsPaperDisplay;
            }

            return config.rpsStoneDisplay;
        }

        public enum Result {
            WIN,
            LOSE,
            TIE;
        }

        public Result result(Option other) {
            if (this == other) {
                return Result.TIE;
            }

            return switch (this) {
                case ROCK -> (other == SCISSORS) ? Result.WIN : Result.LOSE;
                case PAPER -> (other == ROCK) ? Result.WIN : Result.LOSE;
                case SCISSORS -> (other == PAPER) ? Result.WIN : Result.LOSE;
            };
        }
    }
}
