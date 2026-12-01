package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.event.impl.EventRender3D;
import gg.zeck.event.impl.EventRenderTracers3D;
import gg.zeck.mapping.InsertedEventCallback;
import gg.zeck.module.control.SharedModuleControlClaims;
import gg.zeck.rotation.LocalPlayerRotationUtil;
import gg.zeck.utils.render.OpenGlBackendHolder;
import gg.zeck.wrapper.impl.EntityRenderer;
import gg.zeck.wrapper.impl.ForgeVersion;
import gg.zeck.wrapper.impl.GameSettings;
import gg.zeck.wrapper.impl.GlStateManager;
import gg.zeck.wrapper.impl.Matrix4f;
import gg.zeck.wrapper.impl.MatrixStack;
import gg.zeck.wrapper.impl.Minecraft;
import gg.zeck.wrapper.impl.RenderManager;
import org.lwjgl.opengl.GL11;

public class EventRender3DCallback
implements InsertedEventCallback {
    private final float N;
    private static boolean r;
    private static float D;
    private final MatrixStack y;
    private final Object modelViewObject;

    private static Exception a(Exception exception) {
        return exception;
    }

    @Override
    public boolean fire() {
        RenderManager.updateInterpolatedRenderPosition(this.N);
        // 药水效果图标的世界阶段截图：HUD 阶段做离屏截图在部分版本（1.21.11 / 26.1.2）
        // 上批次绘制不生效、截出来整张全透明，而世界渲染阶段的批次绘制是正常的，
        // 所以 HUD 只登记请求，统一在这里执行（每次最多处理几个，避免卡顿）。
        try {
            gg.zeck.utils.render.PotionEffectIconRenderer.flushPendingCaptures();
        }
        catch (Throwable throwable) {
            Zeck.logThrowable(throwable);
        }
        // Both the EventRender3D pass and the tracers pass drain world batches,
        // and each drain's cleanup (resetProjectionMatrix) clears the cached
        // modelViewMatrix. Re-inject the pure-rotation modelViewMatrix captured
        // when this callback was built, so updateProjectionMatrix uses the correct
        // branch for every world batch (NameTags billboards, mineral borders and
        // tracers) instead of the translated fallback (which only matched -Z).
        // Gated to 1.21.10+, the versions that use the modelViewMatrix branch;
        // older versions are left untouched.
        if (ForgeVersion.MC_1_21_10.d() && !ForgeVersion.MC_26_1.d() && this.modelViewObject != null) {
            LocalPlayerRotationUtil.setModelViewMatrix(this.modelViewObject);
        }
        boolean bl = EventRender3D.getEventListeners().hasListeners() || EventRenderTracers3D.getEventListeners().hasListeners();
        boolean bl2 = false;
        boolean bl3 = false;
        if (EventRender3D.getEventListeners().hasListeners()) {
            bl2 = new EventRender3D(this.y, this.N).fire();
        }
        GameSettings gameSettings = Minecraft.gameSettings();
        EntityRenderer entityRenderer = Minecraft.m$src$Lgg_zeck_wrapper_impl_EntityRenderer_$13begmf();
        if (EventRenderTracers3D.getEventListeners().hasListeners()) {
            // The EventRender3D pass above flushed world batches, whose cleanup
            // (resetProjectionMatrix) cleared the cached modelViewMatrix again.
            // The tracers pass re-renders the world and drains world batches
            // (tracers lines), so re-inject the pure-rotation modelViewMatrix so
            // updateProjectionMatrix uses the correct branch for that pass.
            if (ForgeVersion.MC_1_21_10.d() && !ForgeVersion.MC_26_1.d() && this.modelViewObject != null) {
                LocalPlayerRotationUtil.setModelViewMatrix(this.modelViewObject);
            }
            if (ForgeVersion.MC_1_16_5.d()) {
                try {
                    boolean bl4 = gameSettings.k();
                    gameSettings.O(false);
                    entityRenderer.s(this.N, 0);
                    bl3 = new EventRenderTracers3D(this.y, this.N).fire();
                    gameSettings.O(bl4);
                }
                catch (Exception exception) {
                    Zeck.logThrowable(exception);
                }
            } else {
                SharedModuleControlClaims.renderPass.blockRender();
                GL11.glPushMatrix();
                GlStateManager.F$src$V$acq27m();
                entityRenderer.Y(this.N);
                bl3 = new EventRenderTracers3D(this.y, this.N).fire();
                GL11.glPopMatrix();
                SharedModuleControlClaims.renderPass.clearClaimed();
            }
        }
        if (bl) {
            entityRenderer.B(1.0);
            OpenGlBackendHolder.backend.setColor(1.0f, 1.0f, 1.0f, 1.0f);
        }
        D = this.N;
        return bl2 || bl3;
    }

    public EventRender3DCallback(Object object) {
        this.modelViewObject = object;
        if (ForgeVersion.MC_26_1.d()) {
            this.y = MatrixStack.A();
            this.y.i(new Matrix4f(object));
        } else if (ForgeVersion.MC_1_21_10.d()) {
            this.y = MatrixStack.A();
            this.y.i(new Matrix4f(object));
            LocalPlayerRotationUtil.setModelViewMatrix(object);
        } else {
            this.y = new MatrixStack(object);
        }
        this.N = Minecraft.getTimer().renderPartialTicks();
    }

    static {
        D = -1.0f;
    }

    public EventRender3DCallback(float f) {
        this.y = null;
        this.modelViewObject = null;
        this.N = f;
    }
}
