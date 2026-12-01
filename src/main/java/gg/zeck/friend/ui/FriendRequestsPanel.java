package gg.zeck.friend.ui;

import gg.zeck.Zeck;
import gg.zeck.friend.FriendRequest;
import gg.zeck.friend.FriendRequestService;
import gg.zeck.friend.IncomingFriendRequest;
import gg.zeck.friend.ui.FriendRequestListPanel;
import gg.zeck.friend.ui.FriendRequestUsernameInputComponent;
import gg.zeck.friend.ui.OnlineFriendUiHelper;
import gg.zeck.friend.ui.UsernameEditorPanel;
import gg.zeck.ui.click.component.PanelComponent;
import gg.zeck.ui.click.component.SpacerComponent;
import gg.zeck.ui.click.component.TextInputComponentBase;
import gg.zeck.ui.click.component.layout.PaddedComponent;
import gg.zeck.ui.notification.NotificationMessage;
import gg.zeck.ui.notification.NotificationType;

public class FriendRequestsPanel
extends PanelComponent {
    private final FriendRequestListPanel requestListPanel;
    private final TextInputComponentBase usernameInput;
    private final UsernameEditorPanel usernameEditor = new UsernameEditorPanel();

    static void submitUsername(FriendRequestsPanel panel, String username) {
        panel.handleUsernameSubmission(username);
    }

    public FriendRequestListPanel getRequestListPanel() {
        return this.requestListPanel;
    }

    public FriendRequestsPanel() {
        super(105.0, 150.0);
        this.usernameInput = new FriendRequestUsernameInputComponent(this, "Add Zeck friend...");
        this.setDisabledOverlayColor(FriendRequestsPanel.J.i);
        this.l$src$Lgg_zeck_ui_click_layout_ComponentLayout_$di1tij().M("wrap");
        this.usernameInput.setVisible(true);
        this.h(this.usernameEditor, new Object[0]);
        this.h(new SpacerComponent(1.0, 2.0), new Object[0]);
        this.h(this.usernameInput, new Object[0]);
        this.requestListPanel = new FriendRequestListPanel();
        this.h(new PaddedComponent(3.0, this.requestListPanel), new Object[0]);
    }

    private void handleUsernameSubmission(String username) {
        String submittedUsername = username;
        if (submittedUsername.isEmpty()) {
            return;
        }
        for (FriendRequest friendRequest : Zeck.INSTANCE.getOnlineManager().getFriendRequestManager().getIncomingRequests()) {
            if (!friendRequest.getFriend().getDisplayName().equals(submittedUsername)) continue;
            OnlineFriendUiHelper.showNotification(new NotificationMessage(NotificationType.SUCCESS, "Added " + submittedUsername + " as a friend"));
            Zeck.INSTANCE.getOnlineManager().getFriendRequestManager().acceptIncomingRequest((IncomingFriendRequest)friendRequest);
            return;
        }
        FriendRequestService.sendFriendRequest(submittedUsername);
    }

    @Override
    public void c() {
        super.c();
    }

}

