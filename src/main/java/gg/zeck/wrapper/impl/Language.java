package gg.zeck.wrapper.impl;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.wrapper.Wrapper;

public class Language
extends Wrapper {
    public Language(Object languageHandle) {
        super(languageHandle);
    }


    public boolean isUnicode() {
        if (ForgeVersion.MC_1_16_5.d() && !MappedClasses.Vi.isInstance(this.getObject())) {
            return false;
        }
        return Language.zeckInstance.getMappingsMapperCompat().language.isUnicode(this.I);
    }
}

