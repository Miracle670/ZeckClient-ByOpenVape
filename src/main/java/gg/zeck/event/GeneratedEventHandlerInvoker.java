package gg.zeck.event;

import gg.zeck.event.EventHandlerInvoker;
import gg.zeck.event.EventListener;
import gg.zeck.event.GeneratedEventHandlerInvokerMarker;
import gg.zeck.event.IEvent;
import gg.zeck.mapping.access.GeneratedAccessorFactory;
import java.lang.reflect.Method;

public class GeneratedEventHandlerInvoker
implements EventHandlerInvoker {
    private final Class<? extends IEvent> eventType;
    private final GeneratedEventHandlerInvokerMarker generatedInvoker;
    private final EventListener listener;
    static final boolean ASSERTIONS_DISABLED = !GeneratedEventHandlerInvoker.class.desiredAssertionStatus();

    public GeneratedEventHandlerInvoker(EventListener listener, Class<? extends IEvent> eventType, Method method) throws InstantiationException, IllegalAccessException {
        this.listener = listener;
        this.eventType = eventType;
        Class<? extends GeneratedEventHandlerInvokerMarker> generatedInvokerClass = GeneratedAccessorFactory.N(method.getDeclaringClass(), method);
        if (!ASSERTIONS_DISABLED && generatedInvokerClass == null) {
            throw new AssertionError();
        }
        this.generatedInvoker = generatedInvokerClass.newInstance();
    }

    private static Exception identityException(Exception exception) {
        return exception;
    }

    @Override
    public <T extends IEvent> void invoke(T event) {
        this.generatedInvoker.invoke(this.listener, event);
    }
}
