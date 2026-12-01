package gg.zeck.ui.click.frame.impl;

import gg.zeck.ui.click.component.GuiClickListener;
import gg.zeck.ui.click.frame.impl.ModuleCategoryFrameHeader;

public class ModuleCategoryFrameHeaderClearModuleSelectionClickHandler
implements GuiClickListener {
    final ModuleCategoryFrameHeader q;

    public ModuleCategoryFrameHeaderClearModuleSelectionClickHandler(ModuleCategoryFrameHeader yy_22) {
        this.q = yy_22;
    }

    @Override
    public void onPrimaryClick() {
        this.q.h();
    }
}
