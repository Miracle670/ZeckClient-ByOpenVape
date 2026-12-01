package gg.zeck.api;

import gg.zeck.api.ApiAccessTokenProvider;
import gg.zeck.api.ApiHttpClient;
import gg.zeck.api.ApiResponse;
import gg.zeck.config.RefreshableSettingsPayload;
import gg.zeck.config.SettingsDataType;
import gg.zeck.config.SettingsPayload;

public class SettingsApi {
    private final String baseUrl;

    public <T> T saveSettings(SettingsDataType settingsDataType, SettingsPayload settingsPayload) throws Exception {
        String accessToken = ApiAccessTokenProvider.getAccessToken();
        if (settingsPayload instanceof RefreshableSettingsPayload) {
            ((RefreshableSettingsPayload)settingsPayload).refreshFromCurrentSettings();
        }
        return (T)ApiHttpClient.post(this.baseUrl + "/api/v1/" + accessToken + "/settings/save/" + settingsDataType.getScope().getRouteName(), settingsDataType.getPayloadClass(), settingsPayload);
    }

    public SettingsApi(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    private static Exception preserveException(Exception error) {
        return error;
    }

    public <T> ApiResponse<T> loadSettings(SettingsDataType settingsDataType) throws Exception {
        String accessToken = ApiAccessTokenProvider.getAccessToken();
        ApiResponse response = ApiHttpClient.get(this.baseUrl + "/api/v1/" + accessToken + "/settings/load/" + settingsDataType.getScope().getRouteName(), ApiResponse.class);
        if (response == null) {
            return null;
        }
        if (!response.isSuccessful()) {
            return ApiResponse.failure(response.getError());
        }
        return ApiResponse.success((T)ApiHttpClient.GSON.fromJson(ApiHttpClient.GSON.toJson(response.getData()), settingsDataType.getPayloadClass()));
    }
}
