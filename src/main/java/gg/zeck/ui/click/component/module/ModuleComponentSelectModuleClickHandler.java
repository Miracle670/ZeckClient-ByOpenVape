package gg.zeck.ui.click.component.module;

import gg.zeck.Zeck;
import gg.zeck.module.Mod;
import gg.zeck.ui.click.component.GuiClickListener;
import gg.zeck.ui.click.component.module.ModuleComponent;
import gg.zeck.ui.click.frame.impl.ModuleCategoryFrame;

class ModuleComponentSelectModuleClickHandler
implements GuiClickListener {
    final Mod module;
    final ModuleComponent owner;
    final ModuleCategoryFrame categoryFrame;

    ModuleComponentSelectModuleClickHandler(ModuleComponent moduleComponent, Mod mod, ModuleCategoryFrame moduleCategoryFrame) {
        this.owner = moduleComponent;
        this.module = mod;
        this.categoryFrame = moduleCategoryFrame;
    }

    @Override
    public void onPrimaryClick() {
        Zeck.INSTANCE.getModuleProfileMetadataCodec().removeModule(this.module);
        this.categoryFrame.l$src$Z$193vdc5();
    }
}
