package gg.zeck.event.impl;

import gg.zeck.Zeck;
import gg.zeck.config.ClientSettings;
import gg.zeck.event.Event;
import gg.zeck.event.EventListeners;
import gg.zeck.input.KeyboardInput;
import gg.zeck.ui.click.component.GuiComponent;
import gg.zeck.utils.ThreadBoundExecutor;
import gg.zeck.utils.render.shader.ShaderProgram;
import gg.zeck.wrapper.impl.Minecraft;

public class EventTickBase
extends Event {
    private static final EventListeners EVENT_LISTENERS;
    private static GuiComponent[] obfuscationState;
    public static final ThreadBoundExecutor POST_TICK_EXECUTOR;
    public static final ThreadBoundExecutor PRE_TICK_EXECUTOR;

    public static void setTickObfuscationState(GuiComponent[] state) {
        obfuscationState = state;
    }

    @Override
    public EventListeners getListeners() {
        return EVENT_LISTENERS;
    }

    public static EventListeners getEventListeners() {
        return EVENT_LISTENERS;
    }

    static {
        PRE_TICK_EXECUTOR = new ThreadBoundExecutor();
        POST_TICK_EXECUTOR = new ThreadBoundExecutor();
        EventTickBase.setTickObfuscationState(null);
        EVENT_LISTENERS = new EventListeners();
    }

    private static Exception identityException(Exception exception) {
        return exception;
    }

    @Override
    public boolean fire() {
        try {
            if (Zeck.INSTANCE.isTickActionPending()) {
                gg.zeck.module.none.ClientSettings.INSTANCE.openGui();
                Zeck.INSTANCE.setPendingTickAction(false);
            }
            if (Minecraft.theWorld().isNotNull()) {
                ClientSettings.pendingSanityReset = true;
            }
            if ((KeyboardInput.isKeyDown(163) || KeyboardInput.isKeyDown(162) || KeyboardInput.isKeyDown(161)) && KeyboardInput.isKeyDown(36) && this instanceof EventPostTick && Minecraft.currentScreen().isNull()) {
                Zeck.INSTANCE.getModManager().getMod(gg.zeck.module.none.ClientSettings.class).toggle();
            }
            ShaderProgram.setCurrentProgramId(-1);
        }
        catch (Exception exception) {
            Zeck.logThrowable(exception);
        }
        return super.fire();
    }

    public static GuiComponent[] getTickObfuscationState() {
        return obfuscationState;
    }
}
