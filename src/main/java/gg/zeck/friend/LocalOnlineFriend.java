package gg.zeck.friend;

import gg.zeck.account.MinecraftSessionWrapper;
import gg.zeck.friend.OnlineFriend;
import gg.zeck.friend.OnlineFriendActivityState;
import gg.zeck.friend.UserModel;
import gg.zeck.friend.ui.OnlineFriendActivityPanel;
import gg.zeck.wrapper.impl.Minecraft;

public class LocalOnlineFriend
extends OnlineFriend {
    private final OnlineFriendActivityState activityState;
    private static final String DEFAULT_DISPLAY_NAME = "Self#1234";
    private final OnlineFriendActivityPanel activityPanel;

    public void setUser(UserModel userModel) {
        this.user = userModel;
    }

    public OnlineFriendActivityState getActivityState() {
        return this.activityState;
    }

    public OnlineFriendActivityPanel getActivityPanel() {
        return this.activityPanel;
    }

    public LocalOnlineFriend() {
        super(DEFAULT_DISPLAY_NAME);
        MinecraftSessionWrapper minecraftSessionWrapper = Minecraft.Q$src$Lgg_zeck_account_MinecraftSessionWrapper_$1ftnn3u();
        this.updateMinecraftProfile(minecraftSessionWrapper.getProfileId(), minecraftSessionWrapper.getUsername());
        this.activityState = new OnlineFriendActivityState(this);
        this.activityPanel = new OnlineFriendActivityPanel(this);
    }
}
