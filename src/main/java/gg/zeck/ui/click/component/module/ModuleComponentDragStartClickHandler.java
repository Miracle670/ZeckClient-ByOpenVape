package gg.zeck.ui.click.component.module;

import gg.zeck.module.none.ClientSettings;
import gg.zeck.ui.click.MousePosition;
import gg.zeck.ui.click.component.GuiClickListener;
import gg.zeck.ui.click.component.module.ModuleComponent;
import gg.zeck.utils.render.RenderUtils;

class ModuleComponentDragStartClickHandler
implements GuiClickListener {
    final ModuleComponent owner;

    ModuleComponentDragStartClickHandler(ModuleComponent owner) {
        this.owner = owner;
    }

    @Override
    public void onPrimaryClick() {
        MousePosition mousePosition = RenderUtils.h();
        this.owner.setLastDragMouseY(mousePosition.H);
        this.owner.setDragStartY(this.owner.double_n());
        this.owner.setDragging(true);
        ClientSettings.activeComponent = this.owner;
    }
}
