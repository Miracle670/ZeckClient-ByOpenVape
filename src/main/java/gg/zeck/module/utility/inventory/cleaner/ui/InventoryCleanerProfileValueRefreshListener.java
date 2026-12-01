package gg.zeck.module.utility.inventory.cleaner.ui;

import gg.zeck.event.EventHandler;
import gg.zeck.event.EventListener;
import gg.zeck.event.impl.ProfileChangeEvent;
import gg.zeck.module.none.ClientSettings;
import gg.zeck.module.utility.inventory.cleaner.ui.InventoryCleanerProfileValueComponent;
import gg.zeck.ui.click.component.GuiComponent;
import gg.zeck.ui.click.component.module.ModuleComponent;
import gg.zeck.ui.click.frame.Frame;
import gg.zeck.ui.click.frame.impl.ClientSettingsSearchFrame;
import gg.zeck.ui.click.frame.impl.ModuleCategoryFrame;

public class InventoryCleanerProfileValueRefreshListener
implements EventListener {
    @EventHandler
    public void H(ProfileChangeEvent profileChangeEvent) {
        for (Frame frame : ClientSettings.mainStack.Y()) {
            if (!(frame instanceof ModuleCategoryFrame)) continue;
            ModuleCategoryFrame moduleCategoryFrame = (ModuleCategoryFrame)frame;
            for (GuiComponent guiComponent : moduleCategoryFrame.f()) {
                if (!(guiComponent instanceof ModuleComponent)) continue;
                ModuleComponent moduleComponent = (ModuleComponent)guiComponent;
                for (GuiComponent guiComponent2 : moduleComponent.getValueComponents()) {
                    if (!(guiComponent2 instanceof InventoryCleanerProfileValueComponent)) continue;
                    InventoryCleanerProfileValueComponent inventoryCleanerProfileValueComponent = (InventoryCleanerProfileValueComponent)guiComponent2;
                    inventoryCleanerProfileValueComponent.populate();
                }
            }
        }
        ClientSettings.getFrame(ClientSettingsSearchFrame.class).resetSearchAsync();
    }

}

