package net.torosamy.torosamyGame.commands;

import net.torosamy.torosamyCore.request.RequestManager;
import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyGame.snow.SnowRequest;
import net.torosamy.torosamyGame.utils.ConfigUtil;
import org.bukkit.entity.Player;
import org.incendo.cloud.annotations.Argument;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.Permission;

import java.util.List;

public class SnowCommands {
    @Command(value = "game snow send <player>")
    @Permission("torosamygame.snow.use")
    public void send(Player sender, @Argument("player")Player receiver) {
        RequestManager.sendRequest(new SnowRequest(sender, receiver), false, false);
    }

    @Command(value = "game snow cancel")
    @Permission("torosamygame.snow.use")
    public void cancel(Player sender) {
        List<SnowRequest> requests = RequestManager.getRequestsBySender(sender, SnowRequest.class);

        if (requests.isEmpty()) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.snowNotFound));
            return;
        }

        requests.forEach(it->RequestManager.cancelRequest(it.getReceiver().getName(), sender.getName(), SnowRequest.class));
    }

    @Command(value = "game snow accept")
    @Permission("torosamygame.snow.use")
    public void accept(Player receiver) {
        List<SnowRequest> requests = RequestManager.getRequestsByReceiver(receiver, SnowRequest.class);

        if (requests.isEmpty()) {
            receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.snowNotFound));
            return;
        }

        SnowRequest request = requests.getFirst();

        RequestManager.acceptRequest(receiver.getName(), request.getSender().getName(), SnowRequest.class);
    }

    @Command(value = "game snow deny")
    @Permission("torosamygame.snow.use")
    public void deny(Player receiver) {
        List<SnowRequest> requests = RequestManager.getRequestsByReceiver(receiver, SnowRequest.class);

        if (requests.isEmpty()) {
            receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.snowNotFound));
            return;
        }

        SnowRequest request = requests.getFirst();

        RequestManager.denyRequest(receiver.getName(), request.getSender().getName(), SnowRequest.class);
    }
}
