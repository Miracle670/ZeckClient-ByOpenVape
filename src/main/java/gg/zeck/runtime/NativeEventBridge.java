package gg.zeck.runtime;

import gg.zeck.Zeck;

public class NativeEventBridge {
    public static void reg(Class<?> eventClass, int eventId) {
    }

    public static void call(Object event) {
        if (Zeck.INSTANCE == null) {
            return;
        }
    }

}

