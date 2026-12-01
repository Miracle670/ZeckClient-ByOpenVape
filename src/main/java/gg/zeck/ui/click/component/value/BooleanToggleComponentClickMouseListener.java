package gg.zeck.ui.click.component.value;

import gg.zeck.ui.click.GuiMouseListener;
import gg.zeck.ui.click.MouseClickButton;
import gg.zeck.ui.click.component.value.BooleanToggleComponent;
import java.awt.Point;

class BooleanToggleComponentClickMouseListener
implements GuiMouseListener {
    private final BooleanToggleComponent toggleComponent;

    BooleanToggleComponentClickMouseListener(BooleanToggleComponent toggleComponent) {
        this.toggleComponent = toggleComponent;
    }

    @Override
    public void g(Point clickPoint, MouseClickButton clickButton) {
        this.toggleComponent.toggleIfInteractive();
    }
}
