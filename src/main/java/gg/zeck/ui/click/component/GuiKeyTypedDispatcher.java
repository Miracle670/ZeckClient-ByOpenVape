package gg.zeck.ui.click.component;

import gg.zeck.Zeck;
import gg.zeck.module.none.ClientSettings;
import gg.zeck.ui.click.component.GuiKeyTypedListener;

public class GuiKeyTypedDispatcher {
    public static void dispatch(char character, int keyCode) {
        ClientSettings clientSettings = Zeck.INSTANCE.getModManager().getMod(ClientSettings.class);
        if (ClientSettings.activeComponent != null) {
            for (GuiKeyTypedListener keyTypedListener : ClientSettings.activeComponent.getKeyTypedListeners()) {
                keyTypedListener.onKeyTyped(character, keyCode);
            }
        }
    }
}
