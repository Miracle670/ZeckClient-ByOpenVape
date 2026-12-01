package gg.zeck.module.utility.inventory.cleaner;

import gg.zeck.module.utility.inventory.cleaner.ClassInventoryItemMatcher;
import gg.zeck.module.utility.inventory.cleaner.ClassInventoryItemMatcherBuilder;
import gg.zeck.module.utility.inventory.cleaner.CompositeInventoryItemMatcher;
import gg.zeck.module.utility.inventory.cleaner.InventoryItemMatcherBuilderBase;
import gg.zeck.module.utility.inventory.cleaner.InventoryItemMatcherBuilderFoundation;
import gg.zeck.module.utility.inventory.cleaner.StringInventoryItemMatcher;
import gg.zeck.module.utility.inventory.cleaner.StringInventoryItemMatcherBuilder;

public class InventoryItemMatcherBuilder
extends InventoryItemMatcherBuilderBase<InventoryItemMatcherBuilder> {
    public InventoryItemMatcherBuilderFoundation composite() {
        return CompositeInventoryItemMatcher.builderFrom(this);
    }

    public StringInventoryItemMatcherBuilder stringMatcher() {
        return StringInventoryItemMatcher.builderFrom(this);
    }

    public ClassInventoryItemMatcherBuilder classMatcher() {
        return ClassInventoryItemMatcher.builderFrom(this);
    }
}
