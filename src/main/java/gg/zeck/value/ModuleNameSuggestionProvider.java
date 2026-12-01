package gg.zeck.value;

import gg.zeck.Zeck;
import gg.zeck.module.Category;
import gg.zeck.module.Mod;
import gg.zeck.ui.click.component.GuiComponent;
import gg.zeck.value.AbstractListValueSuggestionProvider;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.UnmodifiableView;

public class ModuleNameSuggestionProvider
extends AbstractListValueSuggestionProvider {
    private List<String> cachedModuleNames;
    private boolean excludeOtherCategory;
    private static GuiComponent[] legacyComponents;

    public ModuleNameSuggestionProvider(boolean excludeOtherCategory) {
        this.excludeOtherCategory = excludeOtherCategory;
    }

    public static GuiComponent[] getLegacyComponents() {
        return legacyComponents;
    }

    public static void setLegacyComponents(GuiComponent[] components) {
        legacyComponents = components;
    }

    public ModuleNameSuggestionProvider() {
        this(false);
    }

    @Override
    public @UnmodifiableView List<String> getValues() {
        if (this.cachedModuleNames == null) {
            this.cachedModuleNames = new ArrayList<String>();
            for (Mod module : Zeck.INSTANCE.getModManager().collectMods()) {
                if (module.getCategory() == Category.NONE || this.excludeOtherCategory && module.getCategory() == Category.OTHER) continue;
                this.cachedModuleNames.add(module.getName());
            }
        }
        return this.cachedModuleNames;
    }


    static {
        if (ModuleNameSuggestionProvider.getLegacyComponents() != null) {
            ModuleNameSuggestionProvider.setLegacyComponents(new GuiComponent[3]);
        }
    }
}

