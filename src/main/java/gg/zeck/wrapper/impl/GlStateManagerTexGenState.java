package gg.zeck.wrapper.impl;

import gg.zeck.Zeck;
import gg.zeck.wrapper.Wrapper;

public class GlStateManagerTexGenState
extends Wrapper {
    public static final int F;

    public static boolean p() {
        return Zeck.INSTANCE.getMappings().hs != null;
    }

    static {
        long l2 = -7022238366481794461L;
        F = (int)l2;
    }


    public static void I(int n, int n2) {
        if (Zeck.INSTANCE.getMappings().hs != null) {
            Zeck.INSTANCE.getMappings().hs.K(n, n2);
        }
    }

    public GlStateManagerTexGenState(Object object) {
        super(object);
    }

    public static int J(int n) {
        if (Zeck.INSTANCE.getMappings().hs != null) {
            return Zeck.INSTANCE.getMappings().hs.F(n);
        }
        return 0;
    }
}

