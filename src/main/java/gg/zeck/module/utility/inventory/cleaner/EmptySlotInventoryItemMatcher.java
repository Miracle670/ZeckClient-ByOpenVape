package gg.zeck.module.utility.inventory.cleaner;

import gg.zeck.module.utility.inventory.cleaner.AbstractInventoryItemMatcher;
import gg.zeck.module.utility.inventory.cleaner.InventoryItemMatcher;
import gg.zeck.module.utility.inventory.cleaner.InventoryItemMatcherBuilder;
import gg.zeck.module.utility.inventory.cleaner.InventoryItemMatcherBuilderBase;
import gg.zeck.module.utility.inventory.cleaner.InventoryItemMatcherGroup;
import gg.zeck.wrapper.impl.Item;
import gg.zeck.wrapper.impl.ItemStack;

public class EmptySlotInventoryItemMatcher
extends AbstractInventoryItemMatcher {
    public static final EmptySlotInventoryItemMatcher EMPTY_SLOT = new EmptySlotInventoryItemMatcher();


    EmptySlotInventoryItemMatcher() {
        super((InventoryItemMatcherBuilderBase<?>)((InventoryItemMatcherBuilder)((InventoryItemMatcherBuilder)InventoryItemMatcher.builder().withName("Hand")).withDescription("No item")).withGroup(InventoryItemMatcherGroup.HIDDEN));
    }

    @Override
    public boolean matches(ItemStack itemStack, Item item) {
        return itemStack == null || itemStack.isNull() || item == null || item.isNull();
    }
}

