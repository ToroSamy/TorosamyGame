package net.torosamy.torosamyGame.commands;

import net.torosamy.torosamyCore.request.RequestManager;
import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyGame.fish.FishRequest;
import net.torosamy.torosamyGame.utils.ConfigUtil;
import org.bukkit.entity.Player;
import org.incendo.cloud.annotations.Argument;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.Permission;

import java.util.List;

public class FishCommands {
    @Command(value = "game fish send <player>")
    @Permission("torosamygame.fish.use")
    public void send(Player sender, @Argument("player")Player receiver) {
        RequestManager.sendRequest(new FishRequest(sender, receiver), false, false);
    }

    @Command(value = "game fish cancel")
    @Permission("torosamygame.fish.use")
    public void cancel(Player sender) {
        List<FishRequest> requests = RequestManager.getRequestsBySender(sender, FishRequest.class);

        if (requests.isEmpty()) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.fishNotFound));
            return;
        }

        requests.forEach(it->RequestManager.cancelRequest(it.getReceiver().getName(), sender.getName(), FishRequest.class));
    }

    @Command(value = "game fish accept")
    @Permission("torosamygame.fish.use")
    public void accept(Player receiver) {
        List<FishRequest> requests = RequestManager.getRequestsByReceiver(receiver, FishRequest.class);

        if (requests.isEmpty()) {
            receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.fishNotFound));
            return;
        }

        FishRequest request = requests.getFirst();

        RequestManager.acceptRequest(receiver.getName(), request.getSender().getName(), FishRequest.class);
    }

    @Command(value = "game fish deny")
    @Permission("torosamygame.fish.use")
    public void deny(Player receiver) {
        List<FishRequest> requests = RequestManager.getRequestsByReceiver(receiver, FishRequest.class);

        if (requests.isEmpty()) {
            receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.fishNotFound));
            return;
        }

        FishRequest request = requests.getFirst();

        RequestManager.denyRequest(receiver.getName(), request.getSender().getName(), FishRequest.class);
    }
}
