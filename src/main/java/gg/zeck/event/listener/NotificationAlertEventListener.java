package gg.zeck.event.listener;

import gg.zeck.Zeck;
import gg.zeck.event.EventHandler;
import gg.zeck.event.EventListener;
import gg.zeck.event.EventPriority;
import gg.zeck.event.impl.EventPostRenderTick;
import gg.zeck.notification.NotificationType;
import org.lwjgl.opengl.GL11;

public class NotificationAlertEventListener
implements EventListener {
    private boolean errorReported = false;
    private static int obfuscationState;

    public static void setObfuscationState(int state) {
        obfuscationState = state;
    }

    public static int getObfuscationState() {
        return obfuscationState;
    }

    public static int getObfuscationConstant() {
        int state = NotificationAlertEventListener.getObfuscationState();
        return 0;
    }


    static {
        NotificationAlertEventListener.setObfuscationState(77);
    }

    @EventHandler(priority=EventPriority.HIGHEST)
    public void onPostRenderTick(EventPostRenderTick eventPostRenderTick) {
        int errorCode;
        if (!this.errorReported && (errorCode = GL11.glGetError()) != 0) {
            gg.zeck.ui.font.FontOption fontSelector = Zeck.INSTANCE.getFontSelector().W();
            Zeck.INSTANCE.getNotificationManager().show(
                    fontSelector.s("GL Error") + " " + errorCode,
                    fontSelector.s("Please contact support and report this error code"),
                    NotificationType.ALERT, 10000L);
            this.errorReported = true;
        }
    }
}

