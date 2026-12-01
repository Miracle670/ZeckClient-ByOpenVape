package gg.zeck.ui.click.frame.impl;

import gg.zeck.ui.click.GuiMouseListener;
import gg.zeck.ui.click.MouseClickButton;
import gg.zeck.ui.click.frame.impl.FrameMacros;
import gg.zeck.ui.click.frame.impl.FrameMacrosEditor;
import java.awt.Point;

class FrameMacrosEditorRefreshFrameMouseListener
implements GuiMouseListener {
    final FrameMacros j;
    final FrameMacrosEditor k;

    @Override
    public void g(Point point, MouseClickButton mouseClickButton) {
        this.j.l$src$Lgg_zeck_ui_click_frame_impl_FrameMacrosEditor_$1712c36();
    }

    FrameMacrosEditorRefreshFrameMouseListener(FrameMacrosEditor frameMacrosEditor, FrameMacros frameMacros) {
        this.k = frameMacrosEditor;
        this.j = frameMacros;
    }
}

