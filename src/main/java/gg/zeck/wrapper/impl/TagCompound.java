package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MNBTTagCompound;

import java.util.Map;
import java.util.Set;

public class TagCompound
extends TagBase {
    public Map<String, Object> getTagMap() {
        return MNBTTagCompound.a(TagCompound.zeckInstance.getMappingsMapperCompat().Dx, this.I);
    }

    public TagCompound(Object object) {
        super(object);
    }

    public TagList getTagList(String string, int n) {
        return new TagList(MNBTTagCompound.c(TagCompound.zeckInstance.getMappingsMapperCompat().Dx, this.I, string, n));
    }

    public boolean hasKeyOfType(String string, int n) {
        return MNBTTagCompound.z(TagCompound.zeckInstance.getMappingsMapperCompat().Dx, this.I, string, n);
    }

    public Set<String> getKeySet() {
        return MNBTTagCompound.a(TagCompound.zeckInstance.getMappingsMapperCompat().Dx, this.I).keySet();
    }

    public TagBase getTag(String string) {
        return new TagCompound(MNBTTagCompound.c(TagCompound.zeckInstance.getMappingsMapperCompat().Dx, this.I, string));
    }

    public short getShort(String string) {
        return MNBTTagCompound.z(TagCompound.zeckInstance.getMappingsMapperCompat().Dx, this.I, string);
    }
}

