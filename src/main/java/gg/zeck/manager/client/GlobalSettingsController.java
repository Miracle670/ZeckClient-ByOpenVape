package gg.zeck.manager.client;

import com.google.gson.JsonObject;
import gg.zeck.Zeck;
import gg.zeck.api.ApiHttpClient;
import gg.zeck.api.ApiResponse;
import gg.zeck.api.ApiServices;
import gg.zeck.config.LocalConfigStore;
import gg.zeck.config.GlobalSettingsPayload;
import gg.zeck.config.SettingsDataType;
import gg.zeck.value.BooleanValue;

public class GlobalSettingsController {
    private boolean firstRun = false;
    private GlobalSettingsPayload settings;
    private boolean loadFailed = false;
    private final BooleanValue cacheData = BooleanValue.create(null, "缓存数据", false, "在本地缓存数据以加快加载速度（.zeckclient）");

    public boolean isFirstRun() {
        return this.firstRun;
    }

    public BooleanValue getCacheData() {
        return this.cacheData;
    }

    public void save() {
        this.settings.setCacheEnabled(this.cacheData.getEffectiveValue());
        this.settings.setFirstRun(false);
        try {
            JsonObject localGlobal = ApiHttpClient.GSON
                    .toJsonTree(this.settings).getAsJsonObject();
            LocalConfigStore.saveGlobal(localGlobal);
        }
        catch (Exception exception) {
            Zeck.logThrowable(exception);
        }
    }

    public void load() {
        try {
            this.loadFailed = false;
            JsonObject localGlobal = LocalConfigStore.loadGlobal();
            if (localGlobal != null) {
                this.settings = (GlobalSettingsPayload)ApiHttpClient.GSON
                        .fromJson(localGlobal, GlobalSettingsPayload.class);
                if (this.settings == null) {
                    this.settings = new GlobalSettingsPayload();
                    this.settings.initializeDefaults();
                }
            } else {
                ApiResponse apiResponse = ApiServices.getInstance()
                        .getSettingsApi().loadSettings(SettingsDataType.GLOBAL);
                if (apiResponse == null || !apiResponse.isSuccessful()) {
                    this.settings = new GlobalSettingsPayload();
                    this.settings.initializeDefaults();
                } else {
                    this.settings = (GlobalSettingsPayload)apiResponse.getData();
                }
            }
        }
        catch (Exception exception) {
            if (this.settings == null) {
                this.settings = new GlobalSettingsPayload();
            }
            this.settings.initializeDefaults();
            this.loadFailed = true;
        }
        this.firstRun = this.settings.isFirstRun();
        this.cacheData.setValue(this.settings.isCacheEnabled());
    }

    private static Exception propagateException(Exception exception) {
        return exception;
    }
}
