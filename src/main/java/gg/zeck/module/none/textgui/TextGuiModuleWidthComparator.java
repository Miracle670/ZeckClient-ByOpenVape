package gg.zeck.module.none.textgui;

import gg.zeck.Zeck;
import gg.zeck.module.Mod;
import gg.zeck.module.none.TextGuiSettings;
import gg.zeck.ui.font.SmoothFontRenderer;
import java.util.Comparator;

public class TextGuiModuleWidthComparator
implements Comparator<Mod> {
    @Override
    public int compare(Mod mod, Mod mod2) {
        SmoothFontRenderer smoothFontRenderer = Zeck.INSTANCE.getFontManager().Y();
        return Double.compare(smoothFontRenderer.N(mod2.getName() + mod2.getSuffixForMode(TextGuiSettings.INSTANCE.getSuffixModeIndex())), smoothFontRenderer.N(mod.getName() + mod.getSuffixForMode(TextGuiSettings.INSTANCE.getSuffixModeIndex())));
    }

    public TextGuiModuleWidthComparator() {
    }
}
