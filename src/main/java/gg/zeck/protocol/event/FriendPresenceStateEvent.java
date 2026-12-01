package gg.zeck.protocol.event;

import gg.zeck.friend.UserModel;
import gg.zeck.protocol.PresenceState;
import gg.zeck.protocol.ZeusClient;
import gg.zeck.protocol.event.OnlineEventPayloadBase;
import gg.zeck.ui.click.component.GuiComponent;

public class FriendPresenceStateEvent
extends OnlineEventPayloadBase {
    private final PresenceState q;
    private static GuiComponent[] g;

    public PresenceState O() {
        return this.q;
    }

    public static GuiComponent[] a_up_arr_f() {
        return g;
    }

    public static void u(GuiComponent[] guiComponentArray) {
        g = guiComponentArray;
    }

    public FriendPresenceStateEvent(ZeusClient zeusClient, UserModel userModel, PresenceState presenceState) {
        super(zeusClient, userModel);
        this.q = presenceState;
    }

    static {
        if (FriendPresenceStateEvent.a_up_arr_f() == null) {
            FriendPresenceStateEvent.u(new GuiComponent[2]);
        }
    }
}

