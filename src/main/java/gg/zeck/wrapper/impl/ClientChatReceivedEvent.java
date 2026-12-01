package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class ClientChatReceivedEvent
extends Wrapper {
    public ClientChatReceivedEvent(Object object) {
        super(object);
    }

    public ITextComponent P() {
        return new ITextComponent(ClientChatReceivedEvent.zeckInstance.getMappingsMapperCompat().qP.V(this.I));
    }

    public void t(ITextComponent iTextComponent) {
        ClientChatReceivedEvent.zeckInstance.getMappingsMapperCompat().qP.i(this.I, iTextComponent.getObject());
    }
}

