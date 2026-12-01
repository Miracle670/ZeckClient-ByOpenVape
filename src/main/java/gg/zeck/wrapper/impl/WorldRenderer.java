package gg.zeck.wrapper.impl;

import gg.zeck.Zeck;
import gg.zeck.mapping.mappings.MWorldRenderer;
import gg.zeck.wrapper.Wrapper;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;

public class WorldRenderer
extends Wrapper {
    public WorldRenderer(Object object) {
        super(object);
    }

    public void Q(boolean bl) {
        MWorldRenderer.X(WorldRenderer.zeckInstance.getMappings().qZ, this.I, bl);
    }


    public IntBuffer O() {
        if (ForgeVersion.MC_1_21_0.d()) {
            Zeck.notifyNativeStackTrace();
            return null;
        }
        if (ForgeVersion.MC_1_16_5.d()) {
            ByteBuffer byteBuffer = (ByteBuffer)MWorldRenderer.t(WorldRenderer.zeckInstance.getMappings().qZ, this.I);
            return byteBuffer.asIntBuffer();
        }
        return (IntBuffer)MWorldRenderer.v(WorldRenderer.zeckInstance.getMappings().qZ, this.I);
    }

    public int o(int n) {
        if (ForgeVersion.MC_1_16_5.d()) {
            Zeck.notifyNativeStackTrace();
            return -1;
        }
        return MWorldRenderer.G(WorldRenderer.zeckInstance.getMappings().qZ, this.I, n);
    }
}

