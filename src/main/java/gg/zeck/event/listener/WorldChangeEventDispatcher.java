package gg.zeck.event.listener;

import gg.zeck.event.EventHandler;
import gg.zeck.event.EventListener;
import gg.zeck.event.EventPriority;
import gg.zeck.event.impl.EventPreTick;
import gg.zeck.event.impl.EventWorldChange;
import gg.zeck.wrapper.impl.WorldClient;

public class WorldChangeEventDispatcher
implements EventListener {
    private WorldClient currentWorld;


    @EventHandler(priority=EventPriority.LOW)
    public void onTick(EventPreTick eventTick) {
        WorldClient world = eventTick.getWorld();
        boolean worldUnavailable = world.isNull();
        if (this.currentWorld == null && !worldUnavailable) {
            new EventWorldChange(this.currentWorld, world).fire();
            this.currentWorld = world;
        } else if (this.currentWorld != null && !worldUnavailable && this.currentWorld.getObject() != world.getObject()) {
            new EventWorldChange(this.currentWorld, world).fire();
            this.currentWorld = world;
        } else if (this.currentWorld != null && worldUnavailable) {
            new EventWorldChange(this.currentWorld, null).fire();
            this.currentWorld = null;
        }
    }
}

