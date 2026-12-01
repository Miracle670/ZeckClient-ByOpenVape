package gg.zeck.sync;

import gg.zeck.Zeck;
import java.util.concurrent.atomic.AtomicBoolean;

public class SyncStoreRequestWorker
implements Runnable {
    private final AtomicBoolean saveRequested = new AtomicBoolean();

    public void requestSave() {
        this.saveRequested.set(true);
    }

    @Override
    public void run() {
        while (!Zeck.INSTANCE.isEnabled()) {
            try {
                Thread.sleep(100L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
            if (!this.saveRequested.get()) continue;
            try {
                Thread.sleep(100L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
            Zeck.INSTANCE.getSyncThread().saveSettings();
            this.saveRequested.set(false);
        }
    }
}

