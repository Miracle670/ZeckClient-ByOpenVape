package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class TextFormatting
extends Wrapper {
    public static TextFormatting fromName(String name) {
        Object formattingHandle = TextFormatting.zeckInstance.getMappingsMapperCompat().textFormatting.getByName(name);
        TextFormatting textFormatting = formattingHandle != null ? new TextFormatting(formattingHandle) : null;
        return textFormatting;
    }

    public TextFormatting(Object object) {
        super(object);
    }

    public Integer getColor() {
        return TextFormatting.zeckInstance.getMappingsMapperCompat().textFormatting.getColor(this.getObject());
    }


    public String getName() {
        return TextFormatting.zeckInstance.getMappingsMapperCompat().textFormatting.getName(this.getObject());
    }
}

