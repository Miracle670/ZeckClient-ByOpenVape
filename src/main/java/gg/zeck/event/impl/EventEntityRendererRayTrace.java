package gg.zeck.event.impl;

import gg.zeck.Zeck;
import gg.zeck.event.Event;
import gg.zeck.event.EventListeners;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.module.blatant.Clutch;
import gg.zeck.module.blatant.Scaffold;
import gg.zeck.module.none.MouseDelayFix;
import gg.zeck.module.utility.BlockIn;

public class EventEntityRendererRayTrace
extends Event {
    private static BlockIn blockIn;
    private static final EventListeners EVENT_LISTENERS;
    private final float partialTicks;
    private static Clutch clutch;
    private final Object entityHandle;
    private static MouseDelayFix mouseDelayFix;
    private static Scaffold scaffold;

    public EventEntityRendererRayTrace(Object entityHandle, float partialTicks) {
        this.entityHandle = entityHandle;
        this.partialTicks = partialTicks;
    }

    @Override
    public EventListeners getListeners() {
        return EVENT_LISTENERS;
    }

    public static EventListeners getEventListeners() {
        return EVENT_LISTENERS;
    }

    @Override
    public boolean fire() {
        if (mouseDelayFix == null) {
            mouseDelayFix = Zeck.INSTANCE.getModManager().getMod(MouseDelayFix.class);
            scaffold = Zeck.INSTANCE.getModManager().getMod(Scaffold.class);
            blockIn = Zeck.INSTANCE.getModManager().getMod(BlockIn.class);
            clutch = Zeck.INSTANCE.getModManager().getMod(Clutch.class);
        }
        if (!mouseDelayFix.boolean_r() && !scaffold.boolean_r()) {
            if (!clutch.boolean_r()) {
                if (!blockIn.boolean_r()) {
                    return false;
                }
            }
        }
        return MappedClasses.z5.isInstance(this.entityHandle);
    }

    public Object getVec() {
        return Zeck.INSTANCE.getMappingsMapperCompat().Rr.jL.invokeNativeBridge(this.entityHandle, Float.valueOf(this.partialTicks));
    }


    static {
        EVENT_LISTENERS = new EventListeners();
    }
}

