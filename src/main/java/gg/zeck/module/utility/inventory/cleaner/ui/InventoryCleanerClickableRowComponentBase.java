package gg.zeck.module.utility.inventory.cleaner.ui;

import gg.zeck.ui.click.GuiMouseEvent;
import gg.zeck.ui.click.component.GuiClickListener;
import gg.zeck.ui.click.component.GuiComponent;
import gg.zeck.utils.render.GuiRenderPrimitives;
import org.jetbrains.annotations.Nullable;

public class InventoryCleanerClickableRowComponentBase
extends GuiComponent {
    @Nullable
    private GuiClickListener clickListener;


    @Override
    public void H() {
        if (this.w$src$Z$e457mb()) {
            GuiRenderPrimitives.C(this.G$src$D$1b2f02a(), this.n(), this.A(), this.L(), InventoryCleanerClickableRowComponentBase.J.l);
        }
    }

    public InventoryCleanerClickableRowComponentBase() {
    }

    public InventoryCleanerClickableRowComponentBase(@Nullable GuiClickListener guiClickListener) {
        this.clickListener = guiClickListener;
    }

    public void K(@Nullable GuiClickListener guiClickListener) {
        this.clickListener = guiClickListener;
    }

    @Nullable
    public GuiClickListener O$src$Lgg_zeck_ui_click_component_GuiClickListener_$729v32() {
        return this.clickListener;
    }

    @Override
    public void g(GuiMouseEvent guiMouseEvent) {
        GuiClickListener guiClickListener = this.clickListener;
        if (guiClickListener != null) {
            guiClickListener.onPrimaryClick();
        }
    }
}

