package gg.zeck.ui.click.component.value;

import gg.zeck.config.ClientSettings;
import gg.zeck.ui.click.component.value.BooleanToggleComponent;
import gg.zeck.value.BooleanValue;
import java.awt.Color;

public final class ClientSettingsThemeBooleanToggle
extends BooleanToggleComponent {
    final ClientSettings clientSettings;

    public ClientSettingsThemeBooleanToggle(BooleanValue booleanValue, ClientSettings clientSettings) {
        super(booleanValue);
        this.clientSettings = clientSettings;
    }

    @Override
    public boolean V$src$Z$1xhop3l() {
        return this.clientSettings.healthPrediction.getEffectiveValue();
    }

    @Override
    public Color getDisabledOverlayColor() {
        return ClientSettingsThemeBooleanToggle.J.r;
    }
}
