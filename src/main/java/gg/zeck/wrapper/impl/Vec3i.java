package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MVec3I;
import gg.zeck.ui.click.component.GuiComponent;
import gg.zeck.wrapper.Wrapper;

public class Vec3i
extends Wrapper {
    private static GuiComponent[] guiComponents;

    public static Vec3i create(int x, int y, int z) {
        return new Vec3i(MVec3I.getConstructor(Vec3i.zeckInstance.getMappings().vec3i).newInstance(x, y, z));
    }

    public Vec3i(Object handle) {
        super(handle);
    }

    public static void setGuiComponents(GuiComponent[] components) {
        guiComponents = components;
    }

    public int getY() {
        return Vec3i.zeckInstance.getMappings().vec3i.getY(this.I);
    }

    public int getZ() {
        return Vec3i.zeckInstance.getMappings().vec3i.getZ(this.I);
    }

    public static GuiComponent[] getGuiComponents() {
        return guiComponents;
    }

    public int getX() {
        return Vec3i.zeckInstance.getMappings().vec3i.getX(this.I);
    }

    static {
        if (Vec3i.getGuiComponents() != null) {
            Vec3i.setGuiComponents(new GuiComponent[1]);
        }
    }
}
