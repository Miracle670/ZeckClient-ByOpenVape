package gg.zeck.friend.ui;

import gg.zeck.friend.OnlineFriend;
import gg.zeck.friend.ui.OnlineChatSender;
import gg.zeck.protocol.ZeusConnectionManager;
import gg.zeck.protocol.packet.GroupChatResponsePacket;
import java.util.function.BiConsumer;

public class PartyChatSender
implements OnlineChatSender {
    @Override
    public void sendChatMessage(String message, BiConsumer<OnlineFriend, String> responseConsumer) {
        ZeusConnectionManager.T().u().L(message, PartyChatSender::handleChatResponse);
    }

    private static void handleChatResponse(GroupChatResponsePacket response) {
    }
}
