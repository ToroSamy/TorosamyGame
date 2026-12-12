package net.torosamy.torosamyGame.snow;

import net.torosamy.torosamyCore.request.BaseRequest;
import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyGame.utils.ConfigUtil;
import org.bukkit.entity.Player;

public class SnowRequest extends BaseRequest {
    public SnowRequest(Player sender, Player receiver) {
        super(sender, receiver, ConfigUtil.mainConfig.snowRequestAutoCancelSecond);
    }

    @Override
    public void onSend() {
        String time = String.valueOf(this.timeoutSeconds);

        sender.sendMessage(MessageUtil.component(receiver, ConfigUtil.langConfig.snowSenderMessage.replace("%expired%", time)));
        sender.sendMessage(MessageUtil.component(receiver,
                ConfigUtil.langConfig.snowSenderCancelMessage,
                ConfigUtil.langConfig.snowSenderCancelHover,
                ConfigUtil.langConfig.snowSenderCancelCommand
        ));

        receiver.sendMessage(MessageUtil.component(sender, ConfigUtil.langConfig.snowReceiverMessage.replace("%expired%", time)));
        receiver.sendMessage(MessageUtil.component(sender,
                ConfigUtil.langConfig.snowReceiverAcceptMessage,
                ConfigUtil.langConfig.snowReceiverAcceptHover,
                ConfigUtil.langConfig.snowReceiverAcceptCommand
        ));
        receiver.sendMessage(MessageUtil.component(sender,
                ConfigUtil.langConfig.snowReceiverDenyMessage,
                ConfigUtil.langConfig.snowReceiverDenyHover,
                ConfigUtil.langConfig.snowReceiverDenyCommand
        ));
    }

    @Override
    public void onReverseRequestRefused() {
        sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.snowRepeat));
    }

    @Override
    public void onDuplicateRequestRefused() {
        sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.snowRepeat));
    }

    @Override
    public void onSendSelf() {
        sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.selfError));
    }

    @Override
    public void onAccept() {
        if (SnowGame.startSnowGame(sender, receiver)) {
            return;
        }
        sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.isGaming));
    }

    @Override
    public void onAutoCancel() {
        if (sender.isOnline()) {
            sender.sendMessage(MessageUtil.component(receiver, ConfigUtil.langConfig.snowSenderExpired));
        }

        if (receiver.isOnline()) {
            receiver.sendMessage(MessageUtil.component(sender, ConfigUtil.langConfig.snowReceiverExpired));
        }
    }

    @Override
    public void onManualCancel() {
        if (sender.isOnline()) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.snowSenderCancel.replace("%player_name%", receiver.getName())));
        }

        if (receiver.isOnline()) {
            receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.snowReceiverCancel.replace("%player_name%", sender.getName())));
        }
    }

    @Override
    public void onDeny() {
        sender.sendMessage(MessageUtil.component(receiver, ConfigUtil.langConfig.snowSenderDeny));
        receiver.sendMessage(MessageUtil.component(sender,ConfigUtil.langConfig.snowReceiverDeny));
    }

    public Player getSender() {
        return sender;
    }


    public Player getReceiver() {
        return receiver;
    }
}
