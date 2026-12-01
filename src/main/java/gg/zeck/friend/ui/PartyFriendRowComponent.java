package gg.zeck.friend.ui;

import gg.zeck.Zeck;
import gg.zeck.friend.FriendRequest;
import gg.zeck.friend.FriendRequestService;
import gg.zeck.friend.IncomingFriendRequest;
import gg.zeck.friend.OnlineFriend;
import gg.zeck.friend.OnlineFriendColorUtil;
import gg.zeck.friend.PartyState;
import gg.zeck.friend.ui.OnlineFriendAvatarComponent;
import gg.zeck.friend.ui.OnlineFriendUiHelper;
import gg.zeck.friend.ui.PartyFriendActionLabelComponent;
import gg.zeck.friend.ui.PartyFriendCompactActionLabelComponent;
import gg.zeck.friend.ui.PartyFriendFixedTextLabelComponent;
import gg.zeck.friend.ui.PartyFriendNameLabelComponent;
import gg.zeck.friend.ui.PartyFriendSecondaryActionLabelComponent;
import gg.zeck.friend.ui.PartyFriendTertiaryActionLabelComponent;
import gg.zeck.protocol.ZeusConnectionManager;
import gg.zeck.protocol.packet.ClientGroupLeaderKickResponsePacket;
import gg.zeck.protocol.packet.ClientGroupLeaderKickStatus;
import gg.zeck.protocol.packet.ClientGroupLeaderPromoteResponsePacket;
import gg.zeck.protocol.packet.ClientGroupLeaderPromoteStatus;
import gg.zeck.protocol.packet.GroupUninviteResponsePacket;
import gg.zeck.protocol.packet.GroupUninviteStatus;
import gg.zeck.ui.click.component.FlowLayoutComponent;
import gg.zeck.ui.click.component.PanelComponent;
import gg.zeck.ui.click.component.SpacerComponent;
import gg.zeck.ui.click.component.TextLabelComponent;
import gg.zeck.ui.click.component.TruncatedTextComponent;
import gg.zeck.ui.click.component.gui.AnimatedCenteredTextLabelComponent;
import gg.zeck.ui.notification.NotificationMessage;
import gg.zeck.ui.notification.NotificationType;
import gg.zeck.utils.render.GuiRenderPrimitives;

public class PartyFriendRowComponent
extends PanelComponent {
    private boolean actionPending;
    protected final FlowLayoutComponent actionPanel;
    protected TextLabelComponent usernameLabel;
    private final AnimatedCenteredTextLabelComponent kickAction;
    protected final AnimatedCenteredTextLabelComponent revokeAction;
    private boolean reservedState;
    protected final OnlineFriend friend;
    private final AnimatedCenteredTextLabelComponent promoteAction;
    private final AnimatedCenteredTextLabelComponent addFriendAction;
    private final FlowLayoutComponent contentPanel = new FlowLayoutComponent(70.0);
    private final boolean limitedActions;
    private final boolean invitedUser;
    private static String obfuscationName;
    private final TruncatedTextComponent nameLabel;

    private void handlePromoteResponse(PartyState partyState, ClientGroupLeaderPromoteResponsePacket response) {
        if (response.M() == ClientGroupLeaderPromoteStatus.SUCCESS) {
            partyState.setLeader(this.friend);
        }
    }


    @Override
    public void H() {
        super.H();
    }

    public PartyFriendRowComponent(OnlineFriend friend, boolean invitedUser, boolean limitedActions) {
        super(99.0, 20.0);
        this.promoteAction = new PartyFriendCompactActionLabelComponent(this, "PROMOTE", PartyFriendRowComponent.J.l);
        this.kickAction = new PartyFriendSecondaryActionLabelComponent(this, "KICK", PartyFriendRowComponent.J.l);
        this.revokeAction = new PartyFriendActionLabelComponent(this, "REVOKE", PartyFriendRowComponent.J.l);
        this.addFriendAction = new PartyFriendTertiaryActionLabelComponent(this, "ADD", PartyFriendRowComponent.J.l);
        this.actionPanel = new FlowLayoutComponent(70.0);
        this.actionPending = false;
        this.friend = friend;
        this.invitedUser = invitedUser;
        this.limitedActions = limitedActions;
        this.nameLabel = new PartyFriendNameLabelComponent(this, friend.getDisplayName(), "...", 72.0, 0.75, PartyFriendRowComponent.J.A, false);
        this.usernameLabel = new PartyFriendFixedTextLabelComponent(this, friend.getMinecraftUsername(), 0.55, 0.75, 0.1, 72.0, false, false, PartyFriendRowComponent.J.h);
        this.contentPanel.h(this.nameLabel, new Object[0]);
        this.actionPanel.h(this.usernameLabel, new Object[0]);
        if (invitedUser) {
            this.actionPanel.addChildren(this.revokeAction);
        } else {
            this.actionPanel.addChildren(this.addFriendAction, this.promoteAction, new SpacerComponent(2.0, 1.0), this.kickAction);
        }
        this.contentPanel.l$src$Lgg_zeck_ui_click_layout_ComponentLayout_$di1tij().M("wrap");
        this.contentPanel.addChildren(new SpacerComponent(0.0, 9.0));
        this.contentPanel.addChildren(this.actionPanel);
        this.addChildren(new SpacerComponent(4.0, 1.0), new OnlineFriendAvatarComponent(friend, 8.0, 8.0), new SpacerComponent(4.0, 1.0), this.contentPanel);
        this.promoteAction.addClickListener(this::promoteToLeader);
        this.kickAction.addClickListener(this::kickFromParty);
        this.revokeAction.addClickListener(this::revokeInvite);
        this.addFriendAction.addClickListener(this::addAsFriend);
    }

    public static String getName() {
        return obfuscationName;
    }

    private void handleRevokeResponse(PartyState partyState, GroupUninviteResponsePacket response) {
        if (response.getStatus() == GroupUninviteStatus.SUCCESS) {
            partyState.removeMember(this.friend);
        }
    }

    protected void renderRoleIndicator() {
        if (!this.invitedUser) {
            GuiRenderPrimitives.V(this.usernameLabel.G$src$D$1b2f02a(), this.usernameLabel.n() + 2.0, 2.0, 1.0, OnlineFriendColorUtil.getGroupRoleColor(this.friend.getGroupRole()));
        }
    }

    static {
        PartyFriendRowComponent.setObfuscationName("yJCYxb");
    }

    private void promoteToLeader() {
        if (this.actionPending) {
            return;
        }
        PartyState partyState = Zeck.INSTANCE.getOnlineManager().getPartyManager().getCurrentParty();
        if (partyState == null) {
            return;
        }
        this.actionPending = true;
        ZeusConnectionManager.T().u().s(this.friend.getUser(), response -> this.handlePromoteResponse(partyState, response), this::handlePromoteFailure);
    }

    @Override
    public void c() {
        boolean alreadyFriendOrRequested = Zeck.INSTANCE.getOnlineFriendManager().getFriends().contains(this.friend) || Zeck.INSTANCE.getOnlineManager().getFriendRequestManager().hasOutgoingRequest(this.friend);
        boolean localUser = Zeck.INSTANCE.getOnlineManager().getLocalFriend().equals(this.friend);
        boolean canAddFriend = !alreadyFriendOrRequested && !localUser;
        if (this.w$src$Z$e457mb()) {
            if (this.limitedActions) {
                this.addFriendAction.setVisible(canAddFriend);
                this.promoteAction.setVisible(false);
                this.kickAction.setVisible(false);
                this.revokeAction.setVisible(false);
            } else {
                this.addFriendAction.setVisible(canAddFriend);
                this.promoteAction.setVisible(true);
                this.kickAction.setVisible(true);
                this.revokeAction.setVisible(true);
            }
        } else {
            this.addFriendAction.setVisible(false);
            this.promoteAction.setVisible(false);
            this.kickAction.setVisible(false);
            this.revokeAction.setVisible(false);
        }
        this.usernameLabel.setVisible(!this.w$src$Z$e457mb() || this.limitedActions && !canAddFriend);
        this.l$src$V$1mibm4x();
        this.nameLabel.setText(this.friend.getDisplayName());
        if (this.invitedUser) {
            this.usernameLabel.setText(this.friend.getMinecraftUsername());
        } else {
            this.usernameLabel.setText("   " + this.friend.getMinecraftUsername());
        }
        super.c();
        this.renderRoleIndicator();
        this.promoteAction.setFontScale((double)0.65f);
        this.kickAction.setFontScale((double)0.65f);
        this.revokeAction.setFontScale((double)0.65f);
        this.addFriendAction.setFontScale((double)0.65f);
        this.promoteAction.setBorderAlpha(1.0f);
        this.kickAction.setBorderAlpha(1.0f);
        this.revokeAction.setBorderAlpha(1.0f);
        this.addFriendAction.setBorderAlpha(1.0f);
        this.contentPanel.setShowDisabledOverlay(false);
        this.setShowDisabledOverlay(false);
    }

    private void handlePromoteFailure() {
        this.actionPending = false;
    }

    private void handleKickFailure() {
        this.actionPending = false;
    }

    private void handleRevokeFailure() {
        this.actionPending = false;
    }

    public OnlineFriend getFriend() {
        return this.friend;
    }

    private void kickFromParty() {
        if (this.actionPending) {
            return;
        }
        PartyState partyState = Zeck.INSTANCE.getOnlineManager().getPartyManager().getCurrentParty();
        if (partyState == null) {
            return;
        }
        this.actionPending = true;
        ZeusConnectionManager.T().u().c(this.friend.getUser(), response -> this.handleKickResponse(partyState, response), this::handleKickFailure);
    }

    private void handleKickResponse(PartyState partyState, ClientGroupLeaderKickResponsePacket response) {
        if (response.P() == ClientGroupLeaderKickStatus.SUCCESS) {
            partyState.removeMember(this.friend);
        }
    }

    private void addAsFriend() {
        if (this.actionPending) {
            return;
        }
        PartyState partyState = Zeck.INSTANCE.getOnlineManager().getPartyManager().getCurrentParty();
        if (partyState == null) {
            return;
        }
        for (FriendRequest friendRequest : Zeck.INSTANCE.getOnlineManager().getFriendRequestManager().getIncomingRequests()) {
            if (!friendRequest.getFriend().getDisplayName().equals(this.friend.getDisplayName())) continue;
            OnlineFriendUiHelper.showNotification(new NotificationMessage(NotificationType.SUCCESS, "Added " + this.friend.getDisplayName() + " as a friend"));
            Zeck.INSTANCE.getOnlineManager().getFriendRequestManager().acceptIncomingRequest((IncomingFriendRequest)friendRequest);
            return;
        }
        this.actionPending = true;
        FriendRequestService.sendFriendRequest(this.friend.getDisplayName());
        this.actionPending = false;
    }

    public static void setObfuscationName(String name) {
        obfuscationName = name;
    }

    private void revokeInvite() {
        if (this.actionPending) {
            return;
        }
        PartyState partyState = Zeck.INSTANCE.getOnlineManager().getPartyManager().getCurrentParty();
        if (partyState == null) {
            return;
        }
        this.actionPending = true;
        ZeusConnectionManager.T().u().V(this.friend.getUser(), response -> this.handleRevokeResponse(partyState, response), this::handleRevokeFailure);
    }
}

