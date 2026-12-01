package gg.zeck.event.impl;

import gg.zeck.Zeck;
import gg.zeck.config.ClientSettings;
import gg.zeck.config.Profile;
import gg.zeck.event.EventBus;
import gg.zeck.event.EventListeners;
import gg.zeck.event.impl.EventKeyInputBase;
import gg.zeck.input.KeyboardInput;
import gg.zeck.manager.client.OnlineConnectionManager;
import gg.zeck.module.Mod;
import gg.zeck.wrapper.impl.KeyBinding;
import gg.zeck.wrapper.impl.Minecraft;

public class EventKeyPress
extends EventKeyInputBase {
    private static final EventListeners EVENT_LISTENERS = new EventListeners();

    public EventKeyPress(int key, boolean down) {
        super(key, down);
    }

    @Override
    public EventListeners getListeners() {
        return EVENT_LISTENERS;
    }

    @Override
    public boolean fire() {
        if (!gg.zeck.module.none.ClientSettings.INSTANCE.isInputEnabled() && KeyboardInput.isKeyDown(9) && KeyboardInput.isKeyDown(114)) {
            boolean timingEnabled = EventBus.timingEnabled = !EventBus.timingEnabled;
        }
        if (!gg.zeck.module.none.ClientSettings.INSTANCE.isInputEnabled() && this.getKey() != 27) {
            boolean handled = gg.zeck.module.none.ClientSettings.INSTANCE.handleSearchShortcut(this);
            return handled;
        }
        if (this.getKey() > 0 && this.isDown() && Minecraft.currentScreen().getObject() == null) {
            for (Profile profile : Zeck.INSTANCE.getProfilesManager().getProfiles()) {
                if (!profile.activateIfMatched(this.getKey())) continue;
            }
        }
        for (Mod mod : Zeck.INSTANCE.getModManager().collectMods()) {
            mod.u(this);
        }
        OnlineConnectionManager.INSTANCE.getSettings().handleKeyPress(this);
        return super.fire();
    }

    public static EventListeners getEventListeners() {
        return EVENT_LISTENERS;
    }

    public boolean isKeybinding(KeyBinding keyBinding) {
        return this.getKey() == ClientSettings.getPlatformKeyCode(keyBinding);
    }

}

