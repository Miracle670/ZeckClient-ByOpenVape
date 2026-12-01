package gg.zeck.utils.render;

import gg.zeck.utils.render.BufferedOpenGlBackend;
import gg.zeck.utils.render.GuiRenderPrimitives;
import gg.zeck.utils.render.LegacyOpenGlBackend;
import gg.zeck.utils.render.OpenGlBackend;

public class OpenGlBackendHolder {
    public static OpenGlBackend backend = GuiRenderPrimitives.d() ? new BufferedOpenGlBackend() : new LegacyOpenGlBackend();

}

