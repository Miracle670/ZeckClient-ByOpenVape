package gg.zeck.ui.font;

import gg.zeck.module.none.ClientSettings;
import gg.zeck.ui.font.BaseFontOption;
import gg.zeck.ui.font.FontOption;
import gg.zeck.ui.font.FontOptionVariantA;
import gg.zeck.ui.font.FontOptionVariantB;
import gg.zeck.ui.font.FontOptionVariantC;
import gg.zeck.ui.font.IdentityFontOption;
import gg.zeck.ui.font.NotoFontOption;

public class FontSelector {
    private FontOption r = j;
    public static final FontOption S;
    public static final FontOption a;
    public static final FontOption P;
    public static final FontOption c;
    public static final BaseFontOption j;

    public FontOption W() {
        return this.r;
    }

    public void N(FontOption fontOption) {
        this.r = fontOption;
        // ClientSettings may not be initialized yet when the language is
        // applied early during Zeck.initializeManagers(); skip the layout
        // refresh in that case.
        if (ClientSettings.INSTANCE != null) {
            ClientSettings.INSTANCE.requestFrameLayoutRefresh();
        }
    }

    static {
        String[] stringArray = new String[]{"English", "Chinese"};
        j = new IdentityFontOption(stringArray[0]);
        S = new FontOptionVariantC("Spanish");
        c = new NotoFontOption(stringArray[1]);
        a = new FontOptionVariantA("Portuguese");
        P = new FontOptionVariantB("French");
    }

    public FontSelector() {
        S.g(j);
        c.g(j);
        a.g(j);
        P.g(j);
    }
}

