package gg.zeck.mapping;

import gg.zeck.event.impl.EventPlayerUseItem;
import gg.zeck.mapping.InsertedEventCallback;
import gg.zeck.wrapper.impl.EntityPlayer;
import gg.zeck.wrapper.impl.EnumHand;
import gg.zeck.wrapper.impl.ItemStack;

public class PlayerUseItemCallback
implements InsertedEventCallback {
    private final EntityPlayer h;
    private final EnumHand r;

    @Override
    public boolean fire() {
        ItemStack itemStack = this.h.i(this.r);
        EventPlayerUseItem eventPlayerUseItem = new EventPlayerUseItem(itemStack.getObject());
        return eventPlayerUseItem.fire();
    }

    public PlayerUseItemCallback(Object object, Object object2) {
        this.h = new EntityPlayer(object);
        this.r = new EnumHand(object2);
    }
}

