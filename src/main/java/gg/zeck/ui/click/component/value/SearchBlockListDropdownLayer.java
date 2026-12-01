package gg.zeck.ui.click.component.value;

import gg.zeck.Zeck;
import gg.zeck.ui.click.component.value.FloatingValueDropdownLayer;
import gg.zeck.ui.click.component.value.SearchBlockEditorComponent;
import gg.zeck.ui.click.component.value.SearchBlockListAddInputComponent;
import gg.zeck.ui.click.component.value.SearchBlockListComponent;
import gg.zeck.ui.click.component.value.SearchBlockListDropdownCloseHandler;
import gg.zeck.ui.click.component.value.SearchBlockRemoveHandler;
import gg.zeck.ui.click.frame.impl.profile.PublicProfilesFrameHeaderActionComponent;
import gg.zeck.ui.unmap.SearchBlock;

public class SearchBlockListDropdownLayer
extends FloatingValueDropdownLayer<SearchBlockListComponent> {
    public SearchBlockListDropdownLayer(SearchBlockListComponent searchBlockListComponent) {
        super(searchBlockListComponent);
        this.Y(new PublicProfilesFrameHeaderActionComponent(this, "allowedicon", searchBlockListComponent.getTitle()).Q(new SearchBlockListDropdownCloseHandler(this, searchBlockListComponent)));
        this.refreshContents();
    }

    @Override
    public void refreshContents() {
        this.removeMarkedChildren();
        SearchBlockListAddInputComponent searchBlockListAddInputComponent = new SearchBlockListAddInputComponent("Block name / ID");
        this.h(searchBlockListAddInputComponent, new Object[0]);
        for (SearchBlock searchBlock : Zeck.INSTANCE.getSearch().getSearchBlocks()) {
            SearchBlockEditorComponent searchBlockEditorComponent = new SearchBlockEditorComponent(searchBlock);
            searchBlockEditorComponent.setRemoveClickListener(new SearchBlockRemoveHandler(this, searchBlock));
            this.h(searchBlockEditorComponent, new Object[0]);
        }
    }
}
