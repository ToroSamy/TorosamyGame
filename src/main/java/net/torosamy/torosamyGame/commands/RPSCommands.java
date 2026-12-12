package net.torosamy.torosamyGame.commands;

import net.torosamy.torosamyCore.request.RequestManager;
import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyGame.rps.RPSRequest;
import net.torosamy.torosamyGame.utils.ConfigUtil;
import org.bukkit.entity.Player;
import org.incendo.cloud.annotations.Argument;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.Permission;

import java.util.List;

public class RPSCommands {
    @Command(value = "game rps send <player>")
    @Permission("torosamygame.rps.use")
    public void send(Player sender, @Argument("player")Player receiver) {
        RequestManager.sendRequest(new RPSRequest(sender, receiver), false, false);
    }

    @Command(value = "game rps cancel")
    @Permission("torosamygame.rps.use")
    public void cancel(Player sender) {
        List<RPSRequest> requests = RequestManager.getRequestsBySender(sender, RPSRequest.class);

        if (requests.isEmpty()) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.rpsNotFound));
            return;
        }

        requests.forEach(it->RequestManager.cancelRequest(it.getReceiver().getName(), sender.getName(), RPSRequest.class));
    }

    @Command(value = "game rps accept")
    @Permission("torosamygame.rps.use")
    public void accept(Player receiver) {
        List<RPSRequest> requests = RequestManager.getRequestsByReceiver(receiver, RPSRequest.class);

        if (requests.isEmpty()) {
            receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.rpsNotFound));
            return;
        }

        RPSRequest request = requests.getFirst();

        RequestManager.acceptRequest(receiver.getName(), request.getSender().getName(), RPSRequest.class);
    }

    @Command(value = "game rps deny")
    @Permission("torosamygame.rps.use")
    public void deny(Player receiver) {
        List<RPSRequest> requests = RequestManager.getRequestsByReceiver(receiver, RPSRequest.class);

        if (requests.isEmpty()) {
            receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.rpsNotFound));
            return;
        }

        RPSRequest request = requests.getFirst();

        RequestManager.denyRequest(receiver.getName(), request.getSender().getName(), RPSRequest.class);
    }
}
