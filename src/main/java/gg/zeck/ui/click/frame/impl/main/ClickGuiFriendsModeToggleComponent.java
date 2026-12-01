package gg.zeck.ui.click.frame.impl.main;

import gg.zeck.friend.FriendEntry;
import gg.zeck.friend.ui.OnlineFriendUiHelper;
import gg.zeck.ui.click.component.value.BooleanToggleComponent;

public class ClickGuiFriendsModeToggleComponent
extends BooleanToggleComponent {
    final FriendEntry friendEntry;

    public ClickGuiFriendsModeToggleComponent(String label, double width, FriendEntry friendEntry) {
        super(label, width);
        this.friendEntry = friendEntry;
    }

    @Override
    public void synchronizeAnimationsImmediately() {
        if (this.friendEntry.isTargeted()) {
            this.getKnobPositionAnimation().C();
        } else {
            this.getKnobPositionAnimation().O();
        }
    }

    @Override
    public boolean isOn() {
        return this.friendEntry.isTargeted();
    }

    @Override
    public void toggle() {
        this.friendEntry.setTargeted(!this.friendEntry.isTargeted());
        this.synchronizeAnimationsImmediately();
        OnlineFriendUiHelper.refreshMinecraftFriends();
    }

}
