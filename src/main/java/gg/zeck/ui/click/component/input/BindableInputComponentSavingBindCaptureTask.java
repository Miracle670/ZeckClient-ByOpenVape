package gg.zeck.ui.click.component.input;

import gg.zeck.Zeck;
import gg.zeck.input.BindCaptureTask;
import gg.zeck.ui.click.component.input.BindableInputComponent;
import gg.zeck.unmap.Bendable;

public class BindableInputComponentSavingBindCaptureTask
extends BindCaptureTask {
    final BindableInputComponent owner;

    public BindableInputComponentSavingBindCaptureTask(BindableInputComponent bindableInputComponent, Bendable bendable) {
        super(bendable);
        this.owner = bindableInputComponent;
    }

    public void saveSettings() {
        Zeck.INSTANCE.saveAndStop();
    }

    @Override
    public void onCaptureComplete() {
        this.saveSettings();
    }
}
