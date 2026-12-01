package gg.zeck.ui.click.component.value;

import gg.zeck.ui.click.component.GuiClickListener;
import gg.zeck.ui.click.component.value.SearchBlockListComponent;
import gg.zeck.ui.click.component.value.SearchBlockListDropdownLayer;

class SearchBlockListDropdownCloseHandler
implements GuiClickListener {
    final SearchBlockListDropdownLayer dropdownLayer;
    final SearchBlockListComponent component;

    SearchBlockListDropdownCloseHandler(SearchBlockListDropdownLayer searchBlockListDropdownLayer, SearchBlockListComponent searchBlockListComponent) {
        this.dropdownLayer = searchBlockListDropdownLayer;
        this.component = searchBlockListComponent;
    }

    @Override
    public void onPrimaryClick() {
        this.component.setExpanded(false);
    }
}
