package gg.zeck.module.combat;

import gg.zeck.event.EventHandler;
import gg.zeck.event.impl.EventPacketSend;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.module.Category;
import gg.zeck.module.Mod;
import gg.zeck.unmap.ItemLimitData;
import gg.zeck.value.LimitValue;
import gg.zeck.wrapper.impl.CPacketPlayerDigging;
import gg.zeck.wrapper.impl.Minecraft;
import gg.zeck.wrapper.impl.Packet;

public class NoItemRelease
extends Mod {
    public final LimitValue allowedItems = LimitValue.create(this, "noitemrelease-alloweditems", "Allowed items", LimitValue.ALLOW_LIST_COLOR, new ItemLimitData("swords"), new ItemLimitData("food"), new ItemLimitData("potions"));
    private static final long MODULE_ID = -2073545794591715018L;


    public NoItemRelease() {
        super("NoItemRelease", (int)MODULE_ID, Category.OTHER);
        this.addValue(this.allowedItems);
    }

    @EventHandler
    public void onPacketSend(EventPacketSend event) {
        Packet packet = event.getPacket();
        boolean inGui = Minecraft.l$src$Z$b9uwii();
        if (inGui) {
            if (packet.isInstance(MappedClasses.DN)
                    && new CPacketPlayerDigging(packet).isReleaseUseItem()) {
                event.setCancelled(true);
            }
            return;
        }
        if (packet.isInstance(MappedClasses.DN)
                && new CPacketPlayerDigging(packet).isReleaseUseItem()
                && this.allowedItems.matches(Minecraft.thePlayer().B$src$Lgg_zeck_wrapper_impl_ItemStack_$impdvt())) {
            event.setCancelled(true);
        }
    }
}
