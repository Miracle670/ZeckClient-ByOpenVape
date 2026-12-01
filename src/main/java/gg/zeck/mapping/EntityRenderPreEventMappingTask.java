package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.mapping.EventPreRenderEntityCallback;
import gg.zeck.mapping.EventRenderPlayerPostCallback;
import gg.zeck.mapping.EventRenderPlayerPreCallback;
import gg.zeck.mapping.InjectionParameterSpec;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;
import gg.zeck.wrapper.impl.ForgeVersion;
import javassist.CtBehavior;

public class EntityRenderPreEventMappingTask
extends JavassistMappingTask {
    public EntityRenderPreEventMappingTask() {
        super(MappedClasses.Dc);
    }

    @Override
    public void transform() {
        if (ForgeVersion.MC_1_21_10.d()) {
            this.L();
            return;
        }
        if (ForgeVersion.MC_1_21_0.d()
                && ForgeVersion.MC_1_21_4.v()) {
            // 1.21.0-1.21.3: GameRenderer.update(DeltaTracker) has a single
            // parameter, so k()/T() parameter specs cannot address the render()
            // locals; inject the entity pre-render callback directly at the
            // top of render(Entity, ...) like the 1.21.10+ path does.
            this.insertPreRenderEntityCallbackOnRender();
            return;
        }
        MappingMethod mappingMethod = ForgeVersion.MC_1_21_6.d() ? Zeck.INSTANCE.getMappings().CA.r : Zeck.INSTANCE.getMappings().qe.p;
        MappingMethod mappingMethod2 = Zeck.INSTANCE.getMappings().CA.x;
        InjectionParameterSpec[] injectionParameterSpecArray = new InjectionParameterSpec[]{new InjectionParameterSpec(1, Object.class), new InjectionParameterSpec(6, Object.class), new InjectionParameterSpec(9, Object.class)};
        if (ForgeVersion.MC_1_21_0.H().y()) {
            injectionParameterSpecArray = new InjectionParameterSpec[]{new InjectionParameterSpec(1, Object.class), new InjectionParameterSpec(7, Object.class), new InjectionParameterSpec(0, Object.class)};
        }
        this.H(mappingMethod2, injectionParameterSpecArray);
        this.k(mappingMethod2, mappingMethod, EventRenderPlayerPreCallback.class.getName() + "#call", true, false, injectionParameterSpecArray);
        this.k(mappingMethod2, mappingMethod, EventRenderPlayerPostCallback.class.getName() + "#call", false, false, injectionParameterSpecArray);
        InjectionParameterSpec[] injectionParameterSpecArray2 = new InjectionParameterSpec[]{new InjectionParameterSpec(1, Object.class)};
        if (ForgeVersion.MC_1_21_6.d()) {
            injectionParameterSpecArray2 = new InjectionParameterSpec[]{new InjectionParameterSpec(1, Object.class), new InjectionParameterSpec(6, Object.class), new InjectionParameterSpec(5, Float.TYPE), new InjectionParameterSpec(9, Object.class), new InjectionParameterSpec(7, Object.class), new InjectionParameterSpec(8, Integer.TYPE)};
        }
        this.H(mappingMethod2, injectionParameterSpecArray2);
        if (ForgeVersion.MC_1_21_6.d()) {
            this.k(mappingMethod2, mappingMethod, EventPreRenderEntityCallback.class.getName() + "#call", true, false, injectionParameterSpecArray2);
        } else {
            this.T(mappingMethod2, mappingMethod, EventPreRenderEntityCallback.class.getName() + "#call", true, injectionParameterSpecArray2);
        }
    }

    private void L() {
        MappingMethod mappingMethod = Zeck.INSTANCE.getMappings().CA.j;
        CtBehavior ctBehavior = this.F(mappingMethod);
        try {
            ctBehavior.insertBefore("{" + EventPreRenderEntityCallback.class.getName() + "#call($1);}");
        }
        catch (Exception exception) {
            Zeck.logThrowable(exception);
        }
    }

    private void insertPreRenderEntityCallbackOnRender() {
        CtBehavior ctBehavior = this.F(Zeck.INSTANCE.getMappings().qe.p);
        if (ctBehavior == null) {
            return;
        }
        try {
            ctBehavior.insertBefore("{"
                    + EventPreRenderEntityCallback.class.getName() + "#call($1);}");
        }
        catch (Exception exception) {
            Zeck.logThrowable(exception);
        }
    }

}

