package gg.zeck.friend.ui;

import gg.zeck.Zeck;
import gg.zeck.friend.OnlineFriend;
import gg.zeck.friend.ui.ChatMessagePartyMemberRow;
import gg.zeck.friend.ui.OnlineFriendListEntry;
import gg.zeck.friend.ui.OnlineFriendsFrame;
import gg.zeck.friend.ui.PartyDetailsAndChatPanel;
import gg.zeck.friend.ui.PartyMemberRow;
import gg.zeck.friend.ui.PartyMemberTextStatusComponent;
import gg.zeck.module.none.ClientSettings;
import gg.zeck.ui.click.component.GuiComponent;
import gg.zeck.ui.notification.NotificationMessage;
import gg.zeck.ui.notification.NotificationType;

public final class OnlineFriendUiHelper {
    private static final String MESSAGE_NOTIFICATION_PREFIX;
    private static int obfuscationSeed;

    public static int getObfuscationSeed() {
        return obfuscationSeed;
    }

    public static void showNotification(NotificationType type, String message) {
        OnlineFriendUiHelper.showNotification(new NotificationMessage(type, message));
    }

    public static void setObfuscationSeed(int seed) {
        obfuscationSeed = seed;
    }

    public static void refreshFriendLists() {
        ClientSettings.getFrame(OnlineFriendsFrame.class).getOnlineFriendEntriesPanel().requestRefresh();
        OnlineFriendUiHelper.refreshMinecraftFriends();
    }

    public static OnlineFriendsFrame findOnlineFriendsFrame(GuiComponent component) {
        while (!component.getClass().equals(OnlineFriendsFrame.class)) {
            try {
                component = component.getParentFrameComponent();
            }
            catch (Exception exception) {
                // empty catch block
                break;
            }
        }
        return (OnlineFriendsFrame)component;
    }


    static {
        OnlineFriendUiHelper.setObfuscationSeed(0);
        MESSAGE_NOTIFICATION_PREFIX = "Message from \u00a7f";
    }

    public static int getReservedTwentyOne() {
        int seed = OnlineFriendUiHelper.getObfuscationSeed();
        return 21;
    }

    public static void addPartyChatMessage(PartyMemberRow messageRow) {
        OnlineFriendsFrame frame = ClientSettings.getFrame(OnlineFriendsFrame.class);
        PartyDetailsAndChatPanel detailsPanel = frame.getOnlineFriendsListPanel().getCurrentPartyPanel().getDetailsPanel();
        if (detailsPanel == null) {
            return;
        }
        detailsPanel.getChatPanel().getMessageListPanel().addMessageRow(messageRow);
    }

    public static void showNotification(NotificationMessage notification) {
        ClientSettings.getFrame(OnlineFriendsFrame.class).getNotificationOverlay().C(notification);
    }

    public static void refreshMinecraftFriends() {
        ClientSettings.getFrame(OnlineFriendsFrame.class).getMinecraftFriendEntriesPanel().requestRefresh();
    }

    public static void addFriendChatMessage(OnlineFriend conversationFriend, OnlineFriend sender, String message) {
        OnlineFriendListEntry listEntry = Zeck.INSTANCE.getOnlineManager().getFriendCache().getListEntry(conversationFriend.getUser().getId());
        if (listEntry == null) {
            return;
        }
        conversationFriend.setHasChatHistory(true);
        conversationFriend.setUnreadMessage(true);
        if (sender != null) {
            Zeck.INSTANCE.getNotificationManager().show(MESSAGE_NOTIFICATION_PREFIX + sender.getDisplayName(), message, gg.zeck.notification.NotificationType.FRIENDS_NEW_CHAT, 4000L);
        }
        OnlineFriend messageSender = sender == null ? Zeck.INSTANCE.getOnlineManager().getLocalFriend() : sender;
        ChatMessagePartyMemberRow messageRow = new ChatMessagePartyMemberRow(messageSender, new PartyMemberTextStatusComponent(message));
        listEntry.getFriendCard().getDetailsPanel().getChatPanel().getMessageListPanel().addMessageRow(messageRow);
        listEntry.getFriendCard().getDetailsPanel().getChatPanel().getMessageListPanel().l$src$V$1mibm4x();
        listEntry.getFriendCard().updateDisplayMode();
    }
}

