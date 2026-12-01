package gg.zeck.friend.ui;

import gg.zeck.Zeck;
import gg.zeck.friend.ui.OnlineFriendUiHelper;
import gg.zeck.friend.ui.UsernameEditorPanel;
import gg.zeck.ui.click.component.GuiClickListener;
import gg.zeck.ui.notification.NotificationMessage;
import gg.zeck.ui.notification.NotificationType;
import gg.zeck.utils.ClipboardUtil;

public class UsernameCopyClickHandler
implements GuiClickListener {
    private final UsernameEditorPanel editorPanel;

    @Override
    public void onPrimaryClick() {
        ClipboardUtil.setText(Zeck.INSTANCE.getOnlineManager().getLocalFriend().getDisplayName());
        OnlineFriendUiHelper.showNotification(new NotificationMessage(NotificationType.SUCCESS, "Copied " + Zeck.INSTANCE.getOnlineManager().getLocalFriend().getDisplayName() + " to clipboard"));
    }

    public UsernameCopyClickHandler(UsernameEditorPanel usernameEditorPanel) {
        this.editorPanel = usernameEditorPanel;
    }
}
