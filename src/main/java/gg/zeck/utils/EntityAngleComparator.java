package gg.zeck.utils;

import gg.zeck.utils.RotationUtil;
import gg.zeck.wrapper.impl.Entity;
import gg.zeck.wrapper.impl.EntityPlayerSP;
import gg.zeck.wrapper.impl.Minecraft;
import java.util.Comparator;

public class EntityAngleComparator
implements Comparator<Entity> {
    @Override
    public int compare(Entity firstEntity, Entity secondEntity) {
        return this.compareByAngle(firstEntity, secondEntity);
    }

    public int compareByAngle(Entity firstEntity, Entity secondEntity) {
        EntityPlayerSP player = Minecraft.thePlayer();
        return Integer.compare(RotationUtil.a(player, firstEntity), RotationUtil.a(player, secondEntity));
    }
}
