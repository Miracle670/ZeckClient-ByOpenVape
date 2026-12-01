package gg.zeck.ui.click.frame.impl.profile;

import gg.zeck.ui.click.GuiMouseListener;
import gg.zeck.ui.click.MouseClickButton;
import gg.zeck.ui.click.component.value.BooleanToggleComponent;
import gg.zeck.ui.click.frame.impl.profile.PublicProfileOwnerDetailsPanel;
import java.awt.Point;

class PublicProfileOwnerBooleanToggleClickHandler
implements GuiMouseListener {
    private final BooleanToggleComponent dependentToggle;

    @Override
    public void g(Point point, MouseClickButton mouseClickButton) {
        this.dependentToggle.setVisible(!this.dependentToggle.V$src$Z$1xhop3l());
    }

    PublicProfileOwnerBooleanToggleClickHandler(BooleanToggleComponent dependentToggle) {
        this.dependentToggle = dependentToggle;
    }

}

