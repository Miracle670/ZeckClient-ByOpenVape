package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;
import java.util.function.Consumer;

public class LevelEntityGetter
extends Wrapper {
    public LevelEntityGetter(Object wrappedObject) {
        super(wrappedObject);
    }

    public void forEachEntityInBounds(AxisAlignedBB boundingBox, Consumer consumer) {
        LevelEntityGetter.zeckInstance.getMappingsMapperCompat().levelEntityGetter.forEachEntityInBounds(this.I, boundingBox.getObject(), consumer);
    }
}
