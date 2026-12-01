package gg.zeck.module.utility.inventory;

import gg.zeck.module.none.ClientSettings;
import gg.zeck.module.utility.inventory.HotbarSlotRuleItemPickerFrame;
import gg.zeck.module.utility.inventory.HotbarSlotRuleItemSearchComponent;
import gg.zeck.ui.click.component.GuiClickListener;

public class HotbarSlotRuleItemPickerSearchCloseClickHandler
implements GuiClickListener {
    final HotbarSlotRuleItemSearchComponent searchComponent;

    @Override
    public void onPrimaryClick() {
        ClientSettings.getFrame(HotbarSlotRuleItemPickerFrame.class).commitSelection();
        ClientSettings.getFrame(HotbarSlotRuleItemPickerFrame.class).closePicker();
    }

    public HotbarSlotRuleItemPickerSearchCloseClickHandler(HotbarSlotRuleItemSearchComponent hotbarSlotRuleItemSearchComponent) {
        this.searchComponent = hotbarSlotRuleItemSearchComponent;
    }
}
