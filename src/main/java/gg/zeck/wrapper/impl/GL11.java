package gg.zeck.wrapper.impl;

import gg.zeck.Zeck;
import gg.zeck.mapping.mappings.MGL11;
import gg.zeck.wrapper.Wrapper;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

public class GL11
extends Wrapper {
    public GL11(Object object) {
        super(object);
    }

    public static void G(int n, FloatBuffer floatBuffer) {
        MGL11.Y(Zeck.INSTANCE.getMappingsMapperCompat().k, n, floatBuffer);
    }

    public static void c(FloatBuffer floatBuffer) {
        MGL11.J(Zeck.INSTANCE.getMappingsMapperCompat().k, floatBuffer);
    }

    public static void X(int n, IntBuffer intBuffer) {
        MGL11.X(Zeck.INSTANCE.getMappingsMapperCompat().k, n, intBuffer);
    }

    public static void f(int n, int n2, FloatBuffer floatBuffer) {
        MGL11.H(Zeck.INSTANCE.getMappingsMapperCompat().k, n, 5126, n2, floatBuffer);
    }
}

