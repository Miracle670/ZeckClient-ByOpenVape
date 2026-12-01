package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MGuiContainer;

public class GuiContainer
extends GuiScreen {
    public static ResourceLocation m$src$Lgg_zeck_wrapper_impl_ResourceLocation_$1fc62cj() {
        return new ResourceLocation(GuiContainer.zeckInstance.getMappings().hK.v());
    }

    public Slot P() {
        return new Slot(MGuiContainer.y(GuiContainer.zeckInstance.getMappings().hK, this.I));
    }

    public int v() {
        return MGuiContainer.G(GuiContainer.zeckInstance.getMappings().hK, this.I);
    }

    public int p() {
        return MGuiContainer.B(GuiContainer.zeckInstance.getMappings().hK, this.I);
    }

    public int x() {
        return MGuiContainer.i(GuiContainer.zeckInstance.getMappings().hK, this.I);
    }

    public Slot getSlotAtPosition(int n, int n2) {
        return new Slot(MGuiContainer.a(GuiContainer.zeckInstance.getMappings().hK, this.I, n, n2));
    }

    public int b() {
        return MGuiContainer.e(GuiContainer.zeckInstance.getMappings().hK, this.I);
    }

    public GuiContainer(Object object) {
        super(object);
    }

    public Container getInventorySlots() {
        return new Container(GuiContainer.zeckInstance.getMappings().hK.y(this.I));
    }
}

