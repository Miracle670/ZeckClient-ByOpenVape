package gg.zeck.module.render.hud;

import gg.zeck.event.EventHandler;
import gg.zeck.event.impl.EventGuiOpen;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.module.render.hud.HudModule;
import gg.zeck.module.render.hud.HudModuleGroup;
import gg.zeck.render.ShaderGroupRenderStateManager;

public class InventoryBlurHudModule
extends HudModule {
    public InventoryBlurHudModule() {
        super("Inventory Blur", HudModuleGroup.GAME, "inventory_blur");
        this.setSuffix("Blurs the background while in an inventory");
    }


    @EventHandler
    public void onGuiOpen(EventGuiOpen event) {
        if (event.getGuiScreen().isNull() || event.getGuiScreen().isInstance(MappedClasses.qo) || event.getGuiScreen().isInstance(MappedClasses.Fl) || MappedClasses.zL != null && event.getGuiScreen().isInstance(MappedClasses.zL)) {
            ShaderGroupRenderStateManager.getInstance().disable();
            return;
        }
        ShaderGroupRenderStateManager.getInstance().enable();
    }
}

