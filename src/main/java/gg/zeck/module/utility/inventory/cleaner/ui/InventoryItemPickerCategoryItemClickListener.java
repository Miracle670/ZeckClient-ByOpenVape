package gg.zeck.module.utility.inventory.cleaner.ui;

import gg.zeck.mapping.ItemMappingEntry;
import gg.zeck.module.utility.inventory.cleaner.ui.InventoryItemPickerPanel;
import gg.zeck.module.utility.inventory.cleaner.ui.ItemPickerSelection;
import gg.zeck.ui.click.GuiMouseListener;
import gg.zeck.ui.click.MouseClickButton;
import java.awt.Point;

public class InventoryItemPickerCategoryItemClickListener
implements GuiMouseListener {
    final ItemMappingEntry mappingEntry;
    final InventoryItemPickerPanel panel;

    public InventoryItemPickerCategoryItemClickListener(InventoryItemPickerPanel inventoryItemPickerPanel, ItemMappingEntry itemMappingEntry) {
        this.panel = inventoryItemPickerPanel;
        this.mappingEntry = itemMappingEntry;
    }

    @Override
    public void g(Point point, MouseClickButton mouseClickButton) {
        InventoryItemPickerPanel.select(this.panel, ItemPickerSelection.ofRight(this.mappingEntry));
    }
}
