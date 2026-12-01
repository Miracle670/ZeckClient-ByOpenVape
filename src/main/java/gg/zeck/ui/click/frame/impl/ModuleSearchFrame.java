package gg.zeck.ui.click.frame.impl;

import gg.zeck.Zeck;
import gg.zeck.module.Category;
import gg.zeck.module.Mod;
import gg.zeck.module.none.ClientSettings;
import gg.zeck.ui.click.component.module.ModuleComponent;
import gg.zeck.ui.click.frame.impl.ModuleCategoryFrame;
import gg.zeck.ui.click.frame.impl.ModuleSearchFrameHeader;
import gg.zeck.unmap.ModeSelection;
import gg.zeck.utils.StringUtils;
import gg.zeck.wrapper.impl.Minecraft;

public class ModuleSearchFrame
extends ModuleCategoryFrame {
    private ModuleSearchFrameHeader Rt;

    public void D(String string) {
        this.removeMarkedChildren();
        ClientSettings.activeTooltips = null;
        if (string == null || string.length() < 1) {
            return;
        }
        for (Mod mod : Zeck.INSTANCE.getModManager().collectMods()) {
            if (mod.getCategory().equals(Category.NONE)) continue;
            String string2 = StringUtils.y(mod.getName());
            String string3 = StringUtils.y(string);
            String string4 = StringUtils.y(Zeck.INSTANCE.getFontSelector().W().s(mod.getName()));
            if (mod.getCategory().equals(Category.OTHER) ? (!string2.equals(string3) && !string4.equals(string3)) : (!string2.contains(string3) && !string4.contains(string3))) continue;
            ModuleComponent moduleComponent = new ModuleComponent(this, mod);
            this.h(moduleComponent, new Object[0]);
            moduleComponent.buildValueComponents();
        }
    }

    @Override
    public boolean V$src$Z$1xhop3l() {
        return ((ModeSelection)ClientSettings.INSTANCE.searchBarStyle.getValue()).equals(ClientSettings.INSTANCE.floatingSearchBarMode) || ClientSettings.INSTANCE.showLegitMode.getEffectiveValue() != false;
    }

    @Override
    public void w() {
    }

    @Override
    public String getName() {
        return "ModuleSearch";
    }

    public ModuleSearchFrame() {
        super(Category.NONE);
        this.setDisabledOverlayColor(ModuleSearchFrame.J.r);
        this.l$src$Lgg_zeck_ui_click_layout_ComponentLayout_$di1tij().M(false);
        this.l$src$Lgg_zeck_ui_click_layout_ComponentLayout_$di1tij().M("wrap");
        this.I2 = false;
        this.Rt = new ModuleSearchFrameHeader(this);
        this.Y(this.Rt);
    }

    public ModuleSearchFrameHeader n$src$Lgg_zeck_ui_click_frame_impl_ModuleSearchFrameHe$xia8v2() {
        return this.Rt;
    }

    public void p() {
        this.M((double)Minecraft.J() / (4.0 * Zeck.INSTANCE.getClientSettings().getGuiScaleFactor()) - this.A() / 2.0, 7.0);
    }


    @Override
    public void v() {
    }

    @Override
    public void Y() {
        if (this.n() != 7.0) {
            this.p();
        }
    }

    @Override
    public void V() {
    }
}

