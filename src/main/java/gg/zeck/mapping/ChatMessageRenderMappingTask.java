package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.event.impl.EventChatMessageRender;
import gg.zeck.mapping.EventInjectionSpec;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;

public class ChatMessageRenderMappingTask
extends JavassistMappingTask {
    @Override
    public void transform() {
        this.registerChatMessageRenderEvent();
    }

    public ChatMessageRenderMappingTask() {
        super(MappedClasses.d);
    }

    private void registerChatMessageRenderEvent() {
        MappingMethod mappingMethod = Zeck.INSTANCE.getMappings().chatMessageRenderTarget.addMessageMethod;
        if (mappingMethod != null && !mappingMethod.hasResolutionFailed()) {
            EventInjectionSpec eventInjectionSpec = new EventInjectionSpec(mappingMethod, EventChatMessageRender.class);
            eventInjectionSpec.setConstructorArguments("$0, $1, $2, $3");
            eventInjectionSpec.setAfterCode("$1 = (" + MappedClasses.Yr.getName() + ") $event.getOutputContentComponent();");
            this.registerEventInjection(eventInjectionSpec);
        }
    }

}

