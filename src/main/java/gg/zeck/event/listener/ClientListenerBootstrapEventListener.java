package gg.zeck.event.listener;

import gg.zeck.event.EventHandler;
import gg.zeck.event.EventListener;
import gg.zeck.event.EventPriority;
import gg.zeck.event.impl.EventLivingUpdate;
import gg.zeck.event.impl.EventPacketReceive;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.ui.click.component.GuiComponent;
import gg.zeck.wrapper.impl.Entity;
import gg.zeck.wrapper.impl.Minecraft;
import gg.zeck.wrapper.impl.SPacketEntityStatus;
import gg.zeck.wrapper.impl.WorldClient;

public class ClientListenerBootstrapEventListener
implements EventListener {
    private static GuiComponent[] obfuscationState;


    @EventHandler(priority=EventPriority.LOW)
    public void onPacketReceive(EventPacketReceive eventPacketReceive) {
        if (!eventPacketReceive.getPacket().isInstance(MappedClasses.lU)) {
            return;
        }
        SPacketEntityStatus entityStatusPacket = new SPacketEntityStatus(eventPacketReceive.getPacket().getObject());
        WorldClient world = Minecraft.theWorld();
        if (world.isNull()) {
            return;
        }
        Entity entity = world.V(entityStatusPacket.getEntityId());
        if (entity.isNull()) {
            return;
        }
        new EventLivingUpdate(entity).fire();
    }

    static {
        if (ClientListenerBootstrapEventListener.getObfuscationState() != null) {
            ClientListenerBootstrapEventListener.setObfuscationState(new GuiComponent[1]);
        }
    }

    public static GuiComponent[] getObfuscationState() {
        return obfuscationState;
    }

    public static void setObfuscationState(GuiComponent[] state) {
        obfuscationState = state;
    }
}

