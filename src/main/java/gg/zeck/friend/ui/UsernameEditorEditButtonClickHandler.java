package gg.zeck.friend.ui;

import gg.zeck.friend.ui.UsernameEditorPanel;
import gg.zeck.ui.click.component.GuiClickListener;

public class UsernameEditorEditButtonClickHandler
implements GuiClickListener {
    private final UsernameEditorPanel editorPanel;

    @Override
    public void onPrimaryClick() {
        UsernameEditorPanel.toggleEditMode(this.editorPanel);
    }

    public UsernameEditorEditButtonClickHandler(UsernameEditorPanel editorPanel) {
        this.editorPanel = editorPanel;
    }
}
