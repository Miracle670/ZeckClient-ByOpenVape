package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MChannel;
import gg.zeck.wrapper.Wrapper;

public class Channel
extends Wrapper {
    public boolean usesBlockLight() {
        return MChannel.usesBlockLight(Channel.zeckInstance.getMappingsMapperCompat().bakedModel, this.I);
    }

    public Channel(Object handle) {
        super(handle);
    }
}
