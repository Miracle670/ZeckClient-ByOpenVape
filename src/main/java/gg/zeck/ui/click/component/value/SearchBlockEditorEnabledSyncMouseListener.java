package gg.zeck.ui.click.component.value;

import gg.zeck.ui.click.GuiMouseListener;
import gg.zeck.ui.click.MouseClickButton;
import gg.zeck.ui.click.component.value.SearchBlockEditorComponent;
import gg.zeck.ui.unmap.SearchBlock;
import java.awt.Point;

public class SearchBlockEditorEnabledSyncMouseListener
implements GuiMouseListener {
    final SearchBlock searchBlock;
    final SearchBlockEditorComponent editor;

    public SearchBlockEditorEnabledSyncMouseListener(SearchBlockEditorComponent searchBlockEditorComponent, SearchBlock searchBlock) {
        this.editor = searchBlockEditorComponent;
        this.searchBlock = searchBlock;
    }

    @Override
    public void g(Point point, MouseClickButton mouseClickButton) {
        this.searchBlock.M(SearchBlockEditorComponent.getEnabledValueCompat(this.editor).getEffectiveValueCompat());
    }
}
