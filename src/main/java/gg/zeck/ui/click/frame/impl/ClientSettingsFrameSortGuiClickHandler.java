package gg.zeck.ui.click.frame.impl;

import gg.zeck.ui.click.component.GuiClickListener;
import gg.zeck.ui.click.frame.impl.ClientSettingsFrame;

public class ClientSettingsFrameSortGuiClickHandler
implements GuiClickListener {
    final ClientSettingsFrame c;

    public ClientSettingsFrameSortGuiClickHandler(ClientSettingsFrame sG2) {
        this.c = sG2;
    }

    @Override
    public void onPrimaryClick() {
        ClientSettingsFrame.a(this.c);
    }
}
