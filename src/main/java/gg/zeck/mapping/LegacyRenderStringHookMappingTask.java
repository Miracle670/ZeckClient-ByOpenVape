package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.LegacyRenderStringEventRender3DCallback;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;
import javassist.CannotCompileException;
import javassist.CtBehavior;

public class LegacyRenderStringHookMappingTask
extends JavassistMappingTask {
    private static final String c = "#call($1);}";

    public LegacyRenderStringHookMappingTask() {
        super(MappedClasses.Vk);
    }

    @Override
    public void transform() {
        LegacyRenderStringHookMappingTask.p(LegacyRenderStringEventRender3DCallback.class);
        MappingMethod mappingMethod = Zeck.INSTANCE.getMappings().C5.A;
        CtBehavior ctBehavior = this.F(mappingMethod);
        try {
            ctBehavior.insertBefore("{" + LegacyRenderStringEventRender3DCallback.class.getName() + c);
        }
        catch (CannotCompileException cannotCompileException) {
            Zeck.logThrowable(cannotCompileException);
        }
    }
}
