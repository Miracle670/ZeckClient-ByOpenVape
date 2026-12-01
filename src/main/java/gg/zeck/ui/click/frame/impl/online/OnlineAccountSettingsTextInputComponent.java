package gg.zeck.ui.click.frame.impl.online;

import gg.zeck.Zeck;
import gg.zeck.friend.ui.UsernameEditorPanel;
import gg.zeck.notification.NotificationText;
import gg.zeck.notification.NotificationType;
import gg.zeck.ui.click.component.input.DebouncedTextInputComponent;
import gg.zeck.ui.click.frame.impl.online.OnlineAccountSettingsPageComponent;

public class OnlineAccountSettingsTextInputComponent
extends DebouncedTextInputComponent {
    final OnlineAccountSettingsPageComponent settingsPage;

    private static void lambda$enterEvent$1(String string) {
        Zeck.INSTANCE.getNotificationManager().show("Username Change", string, NotificationType.WARNING, 5000L);
    }

    public OnlineAccountSettingsTextInputComponent(OnlineAccountSettingsPageComponent settingsPage, String text, long cooldownMillis) {
        super(text, cooldownMillis);
        this.settingsPage = settingsPage;
    }

    @Override
    public float getVerticalInset() {
        return 0.0f;
    }

    @Override
    public double x() {
        return 82.0;
    }

    @Override
    public float getLeftInset() {
        return 0.0f;
    }

    private void lambda$enterEvent$0(String string) {
        OnlineAccountSettingsPageComponent.H(this.settingsPage);
        Zeck.INSTANCE.getNotificationManager().show("Username Change", NotificationText.localize("Username changed to ") + string, NotificationType.INFO, 5000L);
    }

    @Override
    public void handleSubmitCooldown() {
        Zeck.INSTANCE.getNotificationManager().show("Error", "You are on cooldown!", NotificationType.WARNING, 5000L);
    }

    @Override
    public void handleSubmitReady() {
        UsernameEditorPanel.submitNameChange(this.settingsPage.fe, this.getText(), this::lambda$enterEvent$0, OnlineAccountSettingsTextInputComponent::lambda$enterEvent$1);
    }

    @Override
    public double C() {
        return 12.0;
    }

    @Override
    public float getRightInset() {
        return super.getRightInset();
    }
}
