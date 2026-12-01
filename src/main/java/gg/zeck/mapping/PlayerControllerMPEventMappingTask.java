package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.event.impl.EventBedBreakerUpdate;
import gg.zeck.event.impl.EventPlayerUseItem;
import gg.zeck.event.impl.EventPostAttack;
import gg.zeck.event.impl.EventPreAttack;
import gg.zeck.event.impl.EventWindowClick;
import gg.zeck.wrapper.impl.ForgeVersion;

public class PlayerControllerMPEventMappingTask
extends JavassistMappingTask {
    public static final boolean U = ForgeVersion.MC_1_16_5.d() && (Zeck.INSTANCE.isForgeAbsent() || Zeck.INSTANCE.isVanillaMinecraftPresent());

    public PlayerControllerMPEventMappingTask() {
        super(MappedClasses.ld);
    }

    @Override
    public void transform() {
        Object object;
        MappingMethod mappingMethod = Zeck.INSTANCE.getMappings().hj.c;
        if (ForgeVersion.MC_1_12_2.v()) {
            this.O(mappingMethod, EventPlayerUseItem.class, "$3", "false");
        } else if (ForgeVersion.MC_1_12_2.d()) {
            object = ForgeVersion.MC_1_20_6.d() ? "$1, $2" : "$1, $3";
            this.O(mappingMethod, PlayerUseItemCallback.class, (String)object, MappedClasses.zr.getName() + "." + Zeck.INSTANCE.getMappings().enumActionResult.passField.getResolvedName());
        }
        this.c(Zeck.INSTANCE.getMappings().hj.L, EventBedBreakerUpdate.class, "");
        if (!U) {
            object = Zeck.INSTANCE.getMappings().hj.i;
            this.c((MappingMethod)object, EventPreAttack.class, "$2");
            this.k((MappingMethod)object, EventPostAttack.class, "$2");
        }
        this.O(Zeck.INSTANCE.getMappings().hj.I, EventWindowClick.class, "$0", "null");
    }

}

