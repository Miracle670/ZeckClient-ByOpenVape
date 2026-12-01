package gg.zeck.ui.click.component.value;

import gg.zeck.Zeck;
import gg.zeck.ui.click.GuiMouseListener;
import gg.zeck.ui.click.MouseClickButton;
import gg.zeck.ui.click.component.value.SearchBlockEditorComponent;
import gg.zeck.ui.unmap.SearchBlock;
import java.awt.Point;

public class SearchBlockEditorMouseListener
implements GuiMouseListener {
    final SearchBlockEditorComponent editor;
    final SearchBlock searchBlock;
    private static final String DEBUG_MESSAGE = "Clicked tracers";

    public SearchBlockEditorMouseListener(SearchBlockEditorComponent searchBlockEditorComponent, SearchBlock searchBlock) {
        this.editor = searchBlockEditorComponent;
        this.searchBlock = searchBlock;
    }

    @Override
    public void g(Point point, MouseClickButton mouseClickButton) {
        this.searchBlock.H(SearchBlockEditorComponent.getTracersValueCompat(this.editor).getEffectiveValue());
        Zeck.debugLog(DEBUG_MESSAGE);
    }
}
