package gg.zeck.friend.ui;

import gg.zeck.friend.ui.OnlineModeToggleComponent;
import gg.zeck.ui.click.component.GuiClickListener;

public class OnlineModeToggleInactiveClickHandler
implements GuiClickListener {
    private final OnlineModeToggleComponent toggle;


    @Override
    public void onPrimaryClick() {
        if (!this.toggle.isLeftSelected().booleanValue()) {
            OnlineModeToggleComponent.toggleSelection(this.toggle);
        }
    }

    public OnlineModeToggleInactiveClickHandler(OnlineModeToggleComponent onlineModeToggleComponent) {
        this.toggle = onlineModeToggleComponent;
    }
}

