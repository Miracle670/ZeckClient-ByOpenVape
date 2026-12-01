package gg.zeck.module.utility.inventory.cleaner;

import gg.zeck.Zeck;
import gg.zeck.mapping.ItemMappingEntry;
import gg.zeck.module.utility.inventory.cleaner.AbstractInventoryItemMatcher;
import gg.zeck.module.utility.inventory.cleaner.InventoryItemMatcherBuilderBase;
import gg.zeck.module.utility.inventory.cleaner.StringInventoryItemMatcherBuilder;
import gg.zeck.module.utility.inventory.cleaner.StringMatchOperator;
import gg.zeck.wrapper.impl.Item;
import gg.zeck.wrapper.impl.ItemStack;
import java.util.Map;

public class StringInventoryItemMatcher
extends AbstractInventoryItemMatcher {
    private final Map<String, StringMatchOperator> matchOperators;

    @Override
    public boolean matches(ItemStack itemStack, Item item) {
        if (this.matchOperators.isEmpty()) {
            return false;
        }
        ItemMappingEntry mappingEntry = Zeck.INSTANCE.getItemStackResolver().resolve(itemStack);
        if (mappingEntry == null) {
            return false;
        }
        for (Map.Entry<String, StringMatchOperator> entry : this.matchOperators.entrySet()) {
            String pattern = entry.getKey();
            StringMatchOperator operator = entry.getValue();
            if (!operator.getPredicate().test(mappingEntry.getModernId(), pattern)) continue;
            return true;
        }
        return false;
    }

    public static StringInventoryItemMatcherBuilder builderFrom(InventoryItemMatcherBuilderBase<?> baseBuilder) {
        return new StringInventoryItemMatcherBuilder(baseBuilder, null);
    }


    public StringInventoryItemMatcher(StringInventoryItemMatcherBuilder builder) {
        super(builder);
        this.matchOperators = builder.getOperatorsByPattern();
    }
}

