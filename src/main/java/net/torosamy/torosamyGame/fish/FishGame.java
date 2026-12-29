package net.torosamy.torosamyGame.fish;

import net.torosamy.torosamyCore.api.TorosamyCoreAPI;
import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyGame.TorosamyGame;
import net.torosamy.torosamyGame.utils.ConfigUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.List;

public class FishGame extends BukkitRunnable {
    private static final List<FishGame> TASKS = new ArrayList<>();;
    
    public int senderScore = 0;

    public int receiverScore = 0;

    private final Player receiver;

    private final Player sender;

    private int second = ConfigUtil.mainConfig.fish.gameFinishSecond;

    public static boolean startFishGame(Player receiver, Player sender) {
        for (FishGame task : TASKS) {
            if (task.isMember(receiver.getName()) || task.isMember(sender.getName())) {
                return false;
            }
        }

        FishGame game = new FishGame(receiver, sender);

        game.runTaskTimer(TorosamyGame.getInstance(), 0L, 20L);

        TASKS.add(game);
        return true;
    }

    public static FishGame getFishGame(String username) {
        for (FishGame task : TASKS) {
            if (task.sender.getName().equals(username)) {
                return task;
            }

            if (task.receiver.getName().equals(username)) {
                return task;
            }
        }

        return null;
    }
    
    private FishGame(Player receiver, Player sender) {
        this.receiver = receiver;
        this.sender = sender;
    }
    
    public void addScore(String username) {
        if (this.sender.getName().equals(username)) {
            this.senderScore++;
            return;
        }

        if (this.receiver.getName().equals(username)) {
            this.receiverScore++;
            return;
        }
    }

    public boolean isMember(String username) {
        return this.sender.getName().equals(username) || this.receiver.getName().equals(username);
    }
    
    private void execute() {
        Player winner = getWinner();
        if (winner == null) {
            TorosamyCoreAPI.runScripts(receiver, ConfigUtil.mainConfig.fish.tieCommands);
            TorosamyCoreAPI.runScripts(sender, ConfigUtil.mainConfig.fish.tieCommands);
            return;
        }
        
        if (winner.getName().equals(sender.getName())) {
            TorosamyCoreAPI.runScripts(sender, ConfigUtil.mainConfig.fish.winCommands);
            TorosamyCoreAPI.runScripts(receiver, ConfigUtil.mainConfig.fish.loseCommands);
            return;
        }

        TorosamyCoreAPI.runScripts(receiver, ConfigUtil.mainConfig.fish.winCommands);
        TorosamyCoreAPI.runScripts(sender, ConfigUtil.mainConfig.fish.loseCommands);
    }

    public boolean isReceiver(String name) {
        return receiver.getName().equals(name);
    }

    public boolean isSender(String name) {
        return sender.getName().equals(name);
    }
    
    public int getSecond() {
        return this.second;
    }

    @Override
    public void run() {
        if (!this.sender.isOnline() || !this.receiver.isOnline()) {
            this.cancel();
            TASKS.remove(this);
            
            return;
        }

        if (this.second <= 0) {
            execute();
            
            this.cancel();
            TASKS.remove(this);
            
            return;
        }

        String message = ConfigUtil.langConfig.fishGamingInfo.replace("%duration%", String.valueOf(this.second));

        this.sender.sendActionBar(MessageUtil.component(message.replace("%score%", String.valueOf(senderScore))));
        this.receiver.sendActionBar(MessageUtil.component(message.replace("%score%", String.valueOf(receiverScore))));

        this.second--;
    }



    private Player getWinner() {
        if (this.receiverScore == this.senderScore) {
            return null;
        }
        
        if (this.receiverScore > this.senderScore) {
            return receiver;
        }

        return sender;
    }
}
