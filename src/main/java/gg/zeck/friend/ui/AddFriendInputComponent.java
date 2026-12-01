package gg.zeck.friend.ui;

import gg.zeck.friend.ui.AddFriendInputPanel;
import gg.zeck.ui.click.component.input.CompactTextInputComponent;

class AddFriendInputComponent
extends CompactTextInputComponent {
    private final AddFriendInputPanel panel;

    @Override
    public void submit() {
        super.submit();
        AddFriendInputPanel.submitInput(this.panel);
    }

    AddFriendInputComponent(AddFriendInputPanel panel, String placeholder) {
        super(placeholder);
        this.panel = panel;
    }
}
