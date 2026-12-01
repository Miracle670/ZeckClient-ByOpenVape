package gg.zeck.friend.ui;

import gg.zeck.friend.ui.UsernameEditorPanel;
import gg.zeck.ui.click.component.GuiClickListener;

public class UsernameEditorEditModeToggleClickHandler
implements GuiClickListener {
    private final UsernameEditorPanel editorPanel;

    public UsernameEditorEditModeToggleClickHandler(UsernameEditorPanel editorPanel) {
        this.editorPanel = editorPanel;
    }

    @Override
    public void onPrimaryClick() {
        UsernameEditorPanel.toggleEditMode(this.editorPanel);
    }
}
