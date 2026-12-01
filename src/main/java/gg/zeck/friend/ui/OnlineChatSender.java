package gg.zeck.friend.ui;

import gg.zeck.friend.OnlineFriend;
import java.util.function.BiConsumer;

public interface OnlineChatSender {
    void sendChatMessage(String message, BiConsumer<OnlineFriend, String> responseConsumer);
}
