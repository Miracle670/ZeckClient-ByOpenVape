package gg.zeck.ui.click.component.value;

import gg.zeck.ui.click.component.GuiClickListener;
import gg.zeck.ui.click.component.value.SearchBlockListComponent;

public class SearchBlockListOpenClickListener
implements GuiClickListener {
    final SearchBlockListComponent component;

    @Override
    public void onPrimaryClick() {
        SearchBlockListComponent.openEditorCompat(this.component);
    }

    public SearchBlockListOpenClickListener(SearchBlockListComponent component) {
        this.component = component;
    }
}
