package gg.zeck.ui.click.frame.impl.main;

import gg.zeck.Zeck;
import gg.zeck.input.BindCaptureTask;
import gg.zeck.ui.click.frame.impl.main.ClickGuiMacrosSettingsPanel;
import gg.zeck.unmap.Bendable;

class ClickGuiMacrosSecondaryBindCaptureTask
extends BindCaptureTask {
    final ClickGuiMacrosSettingsPanel settingsPanel;

    ClickGuiMacrosSecondaryBindCaptureTask(ClickGuiMacrosSettingsPanel clickGuiMacrosSettingsPanel, Bendable bendable) {
        super(bendable);
        this.settingsPanel = clickGuiMacrosSettingsPanel;
    }


    private void completeCapture() {
        this.settingsPanel.setBindCaptureTask(null);
        if (this.settingsPanel.getMacro().hasValidBinding()) {
            this.settingsPanel.showFullSettings();
        } else {
            this.settingsPanel.updateViewVisibility();
        }
        Zeck.INSTANCE.saveAndStop();
    }

    @Override
    public void onCaptureComplete() {
        this.completeCapture();
    }
}
