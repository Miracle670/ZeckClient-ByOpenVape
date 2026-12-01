package gg.zeck.utils;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.utils.ItemStackScoreUtil;
import gg.zeck.wrapper.impl.Entity;
import gg.zeck.wrapper.impl.EntityPlayer;
import gg.zeck.wrapper.impl.EntityPlayerSP;
import gg.zeck.wrapper.impl.Minecraft;
import gg.zeck.wrapper.impl.PotionEffect;
import gg.zeck.wrapper.impl.PotionRegistry;
import java.util.Comparator;

public class EntityArmorValueComparator
implements Comparator<Entity> {
    @Override
    public int compare(Entity firstEntity, Entity secondEntity) {
        return this.compareByArmorValue(firstEntity, secondEntity);
    }

    public int compareByArmorValue(Entity firstEntity, Entity secondEntity) {
        if (firstEntity.isInstance(MappedClasses.Yl) && secondEntity.isInstance(MappedClasses.Yl)) {
            return Float.compare(this.calculateArmorValue(firstEntity), this.calculateArmorValue(secondEntity));
        }
        EntityPlayerSP player = Minecraft.thePlayer();
        return Float.compare(player.getDistanceToEntity(firstEntity), player.getDistanceToEntity(secondEntity));
    }


    private float calculateArmorValue(Entity entity) {
        float armorValue = 0.0f;
        EntityPlayer player = new EntityPlayer(entity.getObject());
        if (player.B$src$Lgg_zeck_wrapper_impl_ItemStack_$impdvt().isNotNull()) {
            PotionEffect potionEffect;
            armorValue += ItemStackScoreUtil.I$src$F$dh3k81(player.B$src$Lgg_zeck_wrapper_impl_ItemStack_$impdvt());
            if (player.i(PotionRegistry.t) && (potionEffect = player.b(PotionRegistry.t)).k() > 0) {
                armorValue = (float)((double)armorValue * (1.375 * (double)potionEffect.L()));
            }
        }
        return armorValue;
    }
}
