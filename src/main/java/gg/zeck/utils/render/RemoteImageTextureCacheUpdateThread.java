package gg.zeck.utils.render;

import gg.zeck.Zeck;
import gg.zeck.utils.SleepUtil;
import gg.zeck.utils.render.RemoteImageTextureCache;
import gg.zeck.utils.render.RemoteImageTextureManager;

class RemoteImageTextureCacheUpdateThread
extends Thread {
    final RemoteImageTextureManager manager;

    @Override
    public void run() {
        while (!Zeck.INSTANCE.isEnabled()) {
            SleepUtil.sleep(50L);
            for (Integer imageSize : RemoteImageTextureManager.getCaches(this.manager).keySet()) {
                ((RemoteImageTextureCache)RemoteImageTextureManager.getCaches(this.manager).get(imageSize)).processPendingDownloads();
            }
        }
    }

    RemoteImageTextureCacheUpdateThread(RemoteImageTextureManager manager) {
        this.manager = manager;
    }
}
