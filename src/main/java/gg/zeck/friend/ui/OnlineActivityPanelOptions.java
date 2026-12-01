package gg.zeck.friend.ui;

import gg.zeck.Zeck;
import gg.zeck.event.EventHandler;
import gg.zeck.event.EventListener;
import gg.zeck.event.impl.EventMouseButton;
import gg.zeck.event.impl.EventPreAttack;
import gg.zeck.friend.OnlineFriendActivityState;
import gg.zeck.friend.PartyState;
import gg.zeck.friend.ui.OnlineActivitySettingsFrame;
import gg.zeck.input.MouseClickRateTracker;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.module.none.ClientSettings;
import gg.zeck.value.BooleanValue;
import gg.zeck.wrapper.impl.Minecraft;
import java.util.ArrayList;
import java.util.List;

public class OnlineActivityPanelOptions
implements EventListener {
    public static final OnlineActivityPanelOptions INSTANCE = new OnlineActivityPanelOptions();
    private final BooleanValue cpsDisplay;
    private final BooleanValue renderBackground = BooleanValue.create(this, "Render Background", true);

    public BooleanValue getCpsDisplay() {
        return this.cpsDisplay;
    }

    @EventHandler
    public void onPreAttack(EventPreAttack event) {
        OnlineActivitySettingsFrame settingsFrame = ClientSettings.getFrame(OnlineActivitySettingsFrame.class);
        if (settingsFrame == null) {
            return;
        }
        if (Minecraft.currentScreen().isNotNull()) {
            return;
        }
        if (event.getTarget().isInstance(MappedClasses.zc)) {
            Zeck.INSTANCE.getOnlineManager().getLocalFriend().getActivityState().recordAttack(event.getTarget().S());
        }
    }


    public OnlineActivityPanelOptions() {
        this.cpsDisplay = BooleanValue.create(this, "CPS Display", true);
    }

    public BooleanValue getRenderBackground() {
        return this.renderBackground;
    }

    public List<OnlineFriendActivityState> getPartyActivities() {
        PartyState partyState = Zeck.INSTANCE.getOnlineManager().getPartyManager().getCurrentParty();
        if (partyState == null) {
            return new ArrayList<OnlineFriendActivityState>();
        }
        ArrayList<OnlineFriendActivityState> partyActivities = new ArrayList<OnlineFriendActivityState>();
        for (OnlineFriendActivityState activityState : Zeck.INSTANCE.getOnlineManager().getActivityManager().getActivityStates()) {
            if (!activityState.hasData() || !partyState.getMembers().contains(activityState.getFriend())) continue;
            partyActivities.add(activityState);
        }
        return partyActivities;
    }

    @EventHandler
    public void onMouseButton(EventMouseButton event) {
        OnlineActivitySettingsFrame settingsFrame = ClientSettings.getFrame(OnlineActivitySettingsFrame.class);
        if (settingsFrame == null) {
            return;
        }
        if (event.getButtonState()) {
            Zeck.INSTANCE.getOnlineManager().getLocalFriend().getActivityState().setAfkTicks(0);
            if (event.getButton() == 0 && Minecraft.currentScreen().isNull()) {
                MouseClickRateTracker.recordClick();
            }
        }
    }
}

