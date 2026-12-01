package gg.zeck.sync;

import gg.zeck.Zeck;
import gg.zeck.module.none.ClientSettings;
import gg.zeck.utils.SleepUtil;

public class SyncDebounceWorker
implements Runnable {
    private static final long DEBOUNCE_MILLIS = 3000L;
    private long lastChangeTime;

    @Override
    public void run() {
        while (!Zeck.INSTANCE.isEnabled()) {
            this.processPendingSave();
        }
    }

    public void markChanged() {
        this.lastChangeTime = System.currentTimeMillis();
    }

    private void processPendingSave() {
        try {
            SleepUtil.sleep(1000L);
            if (!Zeck.INSTANCE.getPublicProfileSettings().autoSave.getEffectiveValue()) {
                return;
            }
            if (!ClientSettings.INSTANCE.isMainGuiStack() && !ClientSettings.INSTANCE.inputEnabled) {
                return;
            }
            long observedChangeTime = this.lastChangeTime;
            if (Zeck.INSTANCE.getSyncThread().hasPendingSave()) {
                SleepUtil.sleep(DEBOUNCE_MILLIS);
                if (this.lastChangeTime == observedChangeTime) {
                    Zeck.INSTANCE.getSyncThread().requestSave();
                }
            }
        }
        catch (Exception exception) {
            Zeck.logThrowable(exception);
        }
    }
}
