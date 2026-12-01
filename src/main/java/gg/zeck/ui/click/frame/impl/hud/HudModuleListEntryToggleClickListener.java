package gg.zeck.ui.click.frame.impl.hud;

import gg.zeck.module.none.ClientSettings;
import gg.zeck.module.render.hud.HudModule;
import gg.zeck.ui.click.component.GuiClickListener;
import gg.zeck.ui.click.component.GuiComponent;
import gg.zeck.ui.click.component.GuiComponentContract;
import gg.zeck.ui.click.component.input.BindValueRowComponent;
import gg.zeck.ui.click.component.value.ValueComponentFactory;
import gg.zeck.value.Value;

public class HudModuleListEntryToggleClickListener
implements GuiClickListener {
    private static final String KEYBIND_LABEL = "Keybind";
    private final HudModule module;
    private final HudModuleListEntry listEntry;

    @Override
    public void onPrimaryClick() {
        HudModuleConfigFrame hudModuleConfigFrame = ClientSettings.getFrame(HudModuleConfigFrame.class);
        if (hudModuleConfigFrame == null) {
            return;
        }
        hudModuleConfigFrame.setSelectedModule(this.module);
        hudModuleConfigFrame.removeMarkedChildren();
        for (Value<?, ?> value : this.module.getValues()) {
            GuiComponent guiComponent = ValueComponentFactory.createMainValueComponent(value);
            if (guiComponent == null) continue;
            if (value.getParent() != null) {
                guiComponent.setDisabledOverlayColor(GuiComponentContract.J.r);
            } else {
                guiComponent.setDisabledOverlayColor(GuiComponentContract.J.i);
            }
            hudModuleConfigFrame.h(guiComponent, new Object[0]);
        }
        if (this.module.shouldShowKeybindSetting()) {
            hudModuleConfigFrame.h(new BindValueRowComponent(KEYBIND_LABEL, this.module.getBind()), new Object[0]);
        }
        this.listEntry.getSettingsButton().setVisible(true);
        hudModuleConfigFrame.setVisible(true);
        hudModuleConfigFrame.U();
        hudModuleConfigFrame.t(hudModuleConfigFrame.L());
        hudModuleConfigFrame.beginOpening();
        hudModuleConfigFrame.l$src$V$1mibm4x();
    }


    public HudModuleListEntryToggleClickListener(HudModuleListEntry hudModuleListEntry, HudModule hudModule) {
        this.listEntry = hudModuleListEntry;
        this.module = hudModule;
    }
}

