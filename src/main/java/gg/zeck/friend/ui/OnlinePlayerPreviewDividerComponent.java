package gg.zeck.friend.ui;

import gg.zeck.friend.ui.OnlinePlayerPreviewSettingsFrame;
import gg.zeck.ui.click.component.ColorDividerComponent;
import java.awt.Color;

public class OnlinePlayerPreviewDividerComponent
extends ColorDividerComponent {
    final OnlinePlayerPreviewSettingsFrame settingsFrame;

    @Override
    public void I() {
    }

    public OnlinePlayerPreviewDividerComponent(OnlinePlayerPreviewSettingsFrame onlinePlayerPreviewSettingsFrame, Color color) {
        super(color);
        this.settingsFrame = onlinePlayerPreviewSettingsFrame;
    }
}
