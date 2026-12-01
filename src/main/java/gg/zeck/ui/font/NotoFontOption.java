package gg.zeck.ui.font;

import gg.zeck.ui.font.FontFamily;
import gg.zeck.ui.font.FontOption;

public class NotoFontOption
extends FontOption {
    public NotoFontOption(String string) {
        super(string);
    }

    @Override
    public FontFamily b() {
        return FontFamily.NOTO;
    }
}

