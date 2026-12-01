package gg.zeck.ui.click.component.value;

import gg.zeck.Zeck;
import gg.zeck.ui.click.component.DropdownSelectComponent;
import gg.zeck.ui.font.FontOption;
import gg.zeck.value.ModeValue;

public final class PublicProfileModeDropdownComponent
extends DropdownSelectComponent<FontOption> {
    public PublicProfileModeDropdownComponent(ModeValue modeValue) {
        super(modeValue);
    }

    @Override
    public void onSelectionChanged() {
        Zeck.INSTANCE.getFontSelector().N(this.getSelectedValue());
    }
}
