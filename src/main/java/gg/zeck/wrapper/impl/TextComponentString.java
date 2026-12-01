package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MTextComponentString;

public class TextComponentString
extends ITextComponent {
    public TextComponentString(Object handle) {
        super(handle);
    }

    public String getText() {
        return MTextComponentString.getText(TextComponentString.zeckInstance.getMappingsMapperCompat().textComponentString, this.getObject());
    }

    public static TextComponentString create(String text) {
        return new TextComponentString(MTextComponentString.create(TextComponentString.zeckInstance.getMappingsMapperCompat().textComponentString, text));
    }

    public void setText(String text) {
        MTextComponentString.setText(TextComponentString.zeckInstance.getMappingsMapperCompat().textComponentString, this.getObject(), text);
    }
}
