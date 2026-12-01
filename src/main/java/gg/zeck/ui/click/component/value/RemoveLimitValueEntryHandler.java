package gg.zeck.ui.click.component.value;

import gg.zeck.ui.click.component.GuiClickListener;
import gg.zeck.ui.click.component.value.ListValueOptionsPanel;
import gg.zeck.unmap.ItemLimitData;
import gg.zeck.value.LimitValue;

public class RemoveLimitValueEntryHandler
implements GuiClickListener {
    final ItemLimitData entry;
    final ListValueOptionsPanel optionsPanel;

    public RemoveLimitValueEntryHandler(ListValueOptionsPanel listValueOptionsPanel, ItemLimitData itemLimitData) {
        this.optionsPanel = listValueOptionsPanel;
        this.entry = itemLimitData;
    }

    @Override
    public void onPrimaryClick() {
        ((LimitValue)ListValueOptionsPanel.getListValueCompat(this.optionsPanel)).removeEntry(this.entry);
        ListValueOptionsPanel.getListValueCompat(this.optionsPanel).notifyChanged();
        this.optionsPanel.refreshEntries();
    }
}
