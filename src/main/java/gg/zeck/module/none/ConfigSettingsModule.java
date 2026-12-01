package gg.zeck.module.none;

import com.google.gson.JsonObject;
import gg.zeck.module.Mod;
import gg.zeck.value.Value;

public class ConfigSettingsModule
extends Mod {
    public void loadMatchingValues(JsonObject jsonObject) {
        for (Value<?, ?> value : this.getAllValues()) {
            if (!value.matchesJsonId(jsonObject)) continue;
            value.loadJson(jsonObject);
        }
    }

    public ConfigSettingsModule(String name) {
        super(name);
    }

}

