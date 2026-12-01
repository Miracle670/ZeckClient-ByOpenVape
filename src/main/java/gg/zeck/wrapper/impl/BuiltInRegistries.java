package gg.zeck.wrapper.impl;

import gg.zeck.Zeck;
import gg.zeck.mapping.mappings.MBuiltInRegistries;
import gg.zeck.ui.click.component.GuiComponent;
import gg.zeck.wrapper.impl.Registry;

public class BuiltInRegistries {
    private static GuiComponent[] N;

    public static Registry W() {
        return new Registry(MBuiltInRegistries.M(Zeck.INSTANCE.getMappingsMapperCompat().q7));
    }

    public static Registry j() {
        return new Registry(MBuiltInRegistries.w(Zeck.INSTANCE.getMappingsMapperCompat().q7));
    }

    public static Registry Y() {
        return new Registry(MBuiltInRegistries.v(Zeck.INSTANCE.getMappingsMapperCompat().q7));
    }

    public static Registry I() {
        return new Registry(MBuiltInRegistries.F(Zeck.INSTANCE.getMappingsMapperCompat().q7));
    }

    public static GuiComponent[] f() {
        return N;
    }

    public static void O(GuiComponent[] guiComponentArray) {
        N = guiComponentArray;
    }

    public static Registry a() {
        return new Registry(MBuiltInRegistries.g(Zeck.INSTANCE.getMappingsMapperCompat().q7));
    }

    static {
        if (BuiltInRegistries.f() != null) {
            BuiltInRegistries.O(new GuiComponent[1]);
        }
    }
}

