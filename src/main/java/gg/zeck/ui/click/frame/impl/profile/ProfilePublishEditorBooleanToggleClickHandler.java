package gg.zeck.ui.click.frame.impl.profile;

import gg.zeck.ui.click.GuiMouseListener;
import gg.zeck.ui.click.MouseClickButton;
import gg.zeck.ui.click.frame.impl.profile.ProfilePublishEditorPanel;
import java.awt.Point;

public class ProfilePublishEditorBooleanToggleClickHandler
implements GuiMouseListener {
    private final ProfilePublishEditorPanel editorPanel;

    @Override
    public void g(Point point, MouseClickButton mouseClickButton) {
        this.editorPanel.toggleFriendsOnlyVisibility();
    }


    public ProfilePublishEditorBooleanToggleClickHandler(ProfilePublishEditorPanel profilePublishEditorPanel) {
        this.editorPanel = profilePublishEditorPanel;
    }
}

