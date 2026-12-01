package gg.zeck.event;

import gg.zeck.event.EventListener;
import gg.zeck.event.GeneratedEventHandlerInvoker;
import gg.zeck.event.IEvent;
import gg.zeck.event.ReflectiveEventHandlerInvoker;
import java.lang.reflect.Method;

public interface EventHandlerInvoker {
    public <T extends IEvent> void invoke(T event);

    public static EventHandlerInvoker create(EventListener listener, Class<? extends IEvent> eventType, Method method) {
        try {
            return new GeneratedEventHandlerInvoker(listener, eventType, method);
        }
        catch (Throwable throwable) {
            return new ReflectiveEventHandlerInvoker(listener, eventType, method);
        }
    }
}
