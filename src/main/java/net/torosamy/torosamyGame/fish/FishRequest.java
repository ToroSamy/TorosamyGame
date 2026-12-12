package net.torosamy.torosamyGame.fish;

import net.torosamy.torosamyCore.request.BaseRequest;
import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyGame.utils.ConfigUtil;
import org.bukkit.entity.Player;

public class FishRequest extends BaseRequest {
    public FishRequest(Player sender, Player receiver) {
        super(sender, receiver, ConfigUtil.mainConfig.fishRequestAutoCancelSecond);
    }

    @Override
    public void onSend() {
        String time = String.valueOf(this.timeoutSeconds);

        sender.sendMessage(MessageUtil.component(receiver, ConfigUtil.langConfig.fishSenderMessage.replace("%expired%", time)));
        sender.sendMessage(MessageUtil.component(receiver,
                ConfigUtil.langConfig.fishSenderCancelMessage,
                ConfigUtil.langConfig.fishSenderCancelHover,
                ConfigUtil.langConfig.fishSenderCancelCommand
        ));

        receiver.sendMessage(MessageUtil.component(sender, ConfigUtil.langConfig.fishReceiverMessage.replace("%expired%", time)));
        receiver.sendMessage(MessageUtil.component(sender,
                ConfigUtil.langConfig.fishReceiverAcceptMessage,
                ConfigUtil.langConfig.fishReceiverAcceptHover,
                ConfigUtil.langConfig.fishReceiverAcceptCommand
        ));
        receiver.sendMessage(MessageUtil.component(sender,
                ConfigUtil.langConfig.fishReceiverDenyMessage,
                ConfigUtil.langConfig.fishReceiverDenyHover,
                ConfigUtil.langConfig.fishReceiverDenyCommand
        ));
    }

    @Override
    public void onReverseRequestRefused() {
        sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.fishRepeat));
    }

    @Override
    public void onDuplicateRequestRefused() {
        sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.fishRepeat));
    }

    @Override
    public void onSendSelf() {
        sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.selfError));
    }

    @Override
    public void onAccept() {
        if (FishGame.startFishGame(sender, receiver)) {
            return;
        }
        sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.isGaming));
    }

    @Override
    public void onAutoCancel() {
        if (sender.isOnline()) {
            sender.sendMessage(MessageUtil.component(receiver, ConfigUtil.langConfig.fishSenderExpired));
        }

        if (receiver.isOnline()) {
            receiver.sendMessage(MessageUtil.component(sender, ConfigUtil.langConfig.fishReceiverExpired));
        }
    }

    @Override
    public void onManualCancel() {
        if (sender.isOnline()) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.fishSenderCancel.replace("%player_name%", receiver.getName())));
        }

        if (receiver.isOnline()) {
            receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.fishReceiverCancel.replace("%player_name%", sender.getName())));
        }
    }

    @Override
    public void onDeny() {
        sender.sendMessage(MessageUtil.component(receiver, ConfigUtil.langConfig.fishSenderDeny));
        receiver.sendMessage(MessageUtil.component(sender,ConfigUtil.langConfig.fishReceiverDeny));
    }

    public Player getSender() {
        return sender;
    }


    public Player getReceiver() {
        return receiver;
    }
}
