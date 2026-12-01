package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;
import gg.zeck.mapping.RenderBatchFlushCallbackMarker;
import javassist.CannotCompileException;
import javassist.CtBehavior;

public class ThreadBoundCallbackMappingTask
extends JavassistMappingTask {
    private static final String c = "#call();}";

    @Override
    public void transform() {
        MappingMethod mappingMethod = Zeck.INSTANCE.getMappings().glCommandEncoder.drawFromBuffersMethod;
        CtBehavior ctBehavior = this.F(mappingMethod);
        try {
            ctBehavior.insertBefore("{" + RenderBatchFlushCallbackMarker.class.getName() + c);
        }
        catch (CannotCompileException cannotCompileException) {
            Zeck.logThrowable(cannotCompileException);
        }
    }

    public ThreadBoundCallbackMappingTask() {
        super(MappedClasses.zg);
    }
}
