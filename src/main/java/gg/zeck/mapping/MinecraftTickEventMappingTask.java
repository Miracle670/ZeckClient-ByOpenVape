package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.event.impl.EventClickMouse;
import gg.zeck.event.impl.EventMouseOverUpdate;
import gg.zeck.event.impl.EventPostTick;
import gg.zeck.event.impl.EventPreTick;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;
import gg.zeck.mapping.MinecraftTickCallbackExprEditor;
import gg.zeck.wrapper.impl.ForgeVersion;
import javassist.CtBehavior;
import javassist.expr.MethodCall;

public class MinecraftTickEventMappingTask
extends JavassistMappingTask {
    private static Exception a(Exception exception) {
        return exception;
    }

    public MinecraftTickEventMappingTask() {
        super(MappedClasses.uP);
    }

    @Override
    public void transform() {
        try {
            MappingMethod mappingMethod = Zeck.INSTANCE.getMappings().U.a;
            CtBehavior ctBehavior = this.F(Zeck.INSTANCE.getMappings().U.v);
            boolean[] blArray = new boolean[]{false};
            ctBehavior.instrument(new MinecraftTickCallbackExprEditor(this, mappingMethod, blArray));
            if (!blArray[0]) {
                MappingMethod gameLoop = Zeck.INSTANCE.getMappings().U.v;
                this.O(gameLoop, EventPreTick.class, "", "");
                this.j(gameLoop, EventPostTick.class, "", "");
            }
            if (ForgeVersion.MC_1_20_6.d()) {
                MappingMethod mappingMethod2 = Zeck.INSTANCE.getMappings().U.q;
                this.O(mappingMethod2, EventClickMouse.class, "", "false");
                if (ForgeVersion.MC_26_1.d() && Zeck.INSTANCE.getMappings().U.i != null && !Zeck.INSTANCE.getMappings().U.i.hasResolutionFailed()) {
                    this.k(Zeck.INSTANCE.getMappings().U.i, EventMouseOverUpdate.class, "$1");
                }
            }
        }
        catch (Exception exception) {
            throw new RuntimeException("Failed to create hooks", exception);
        }
    }

    public static boolean y(MethodCall methodCall, MappingMethod mappingMethod) {
        return MinecraftTickEventMappingTask.c(methodCall, mappingMethod);
    }
}
