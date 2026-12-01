package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MNBTTagList;
import gg.zeck.wrapper.Wrapper;

public class TagList
extends Wrapper {
    public TagCompound getCompoundTagAt(int n) {
        return new TagCompound(MNBTTagList.w(TagList.zeckInstance.getMappingsMapperCompat().I, this.I, n));
    }

    public String a(int n) {
        return MNBTTagList.s(TagList.zeckInstance.getMappingsMapperCompat().I, this.I, n);
    }

    public int tagCount() {
        return MNBTTagList.R(TagList.zeckInstance.getMappingsMapperCompat().I, this.I);
    }

    public TagList(Object object) {
        super(object);
    }
}

