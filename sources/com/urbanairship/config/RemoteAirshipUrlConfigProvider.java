package com.urbanairship.config;

import androidx.annotation.NonNull;
import com.urbanairship.AirshipConfigOptions;
import com.urbanairship.PreferenceDataStore;
import com.urbanairship.config.AirshipUrlConfig;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.remoteconfig.RemoteAirshipConfig;
import com.urbanairship.remoteconfig.RemoteAirshipConfigListener;
import com.urbanairship.util.UAStringUtil;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class RemoteAirshipUrlConfigProvider implements AirshipUrlConfigProvider, RemoteAirshipConfigListener {

    /* renamed from: a  reason: collision with root package name */
    private final PreferenceDataStore f36968a;

    /* renamed from: b  reason: collision with root package name */
    private final AirshipConfigOptions f36969b;

    /* renamed from: c  reason: collision with root package name */
    private final Object f36970c = new Object();

    /* renamed from: d  reason: collision with root package name */
    private final List<AirshipUrlConfig.Listener> f36971d = new CopyOnWriteArrayList();

    /* renamed from: e  reason: collision with root package name */
    private AirshipUrlConfig f36972e;

    public RemoteAirshipUrlConfigProvider(@NonNull AirshipConfigOptions airshipConfigOptions, @NonNull PreferenceDataStore preferenceDataStore) {
        this.f36969b = airshipConfigOptions;
        this.f36968a = preferenceDataStore;
    }

    private static String a(@NonNull String... strArr) {
        for (String str : strArr) {
            if (!UAStringUtil.isEmpty(str)) {
                return str;
            }
        }
        return null;
    }

    private void b() {
        c(RemoteAirshipConfig.fromJson(this.f36968a.getJsonValue("com.urbanairship.config.REMOTE_CONFIG_KEY")));
    }

    private void c(@NonNull RemoteAirshipConfig remoteAirshipConfig) {
        AirshipUrlConfig.Builder newBuilder = AirshipUrlConfig.newBuilder();
        boolean z10 = false;
        AirshipConfigOptions airshipConfigOptions = this.f36969b;
        AirshipUrlConfig.Builder remoteDataUrl = newBuilder.setRemoteDataUrl(a(remoteAirshipConfig.getRemoteDataUrl(), airshipConfigOptions.initialConfigUrl, airshipConfigOptions.remoteDataUrl));
        if (this.f36968a.getBoolean("com.urbanairship.config.DISABLE_URL_FALLBACK_KEY", this.f36969b.requireInitialRemoteConfigEnabled)) {
            remoteDataUrl.setWalletUrl(remoteAirshipConfig.getWalletUrl()).setAnalyticsUrl(remoteAirshipConfig.getAnalyticsUrl()).setDeviceUrl(remoteAirshipConfig.getDeviceApiUrl());
        } else {
            remoteDataUrl.setWalletUrl(a(remoteAirshipConfig.getWalletUrl(), this.f36969b.walletUrl)).setAnalyticsUrl(a(remoteAirshipConfig.getAnalyticsUrl(), this.f36969b.analyticsUrl)).setDeviceUrl(a(remoteAirshipConfig.getDeviceApiUrl(), this.f36969b.deviceUrl));
        }
        AirshipUrlConfig build = remoteDataUrl.build();
        synchronized (this.f36970c) {
            if (!build.equals(this.f36972e)) {
                z10 = true;
            }
            this.f36972e = build;
        }
        if (z10) {
            for (AirshipUrlConfig.Listener onUrlConfigUpdated : this.f36971d) {
                onUrlConfigUpdated.onUrlConfigUpdated();
            }
        }
    }

    public void addUrlConfigListener(AirshipUrlConfig.Listener listener) {
        this.f36971d.add(listener);
    }

    public void disableFallbackUrls() {
        this.f36968a.put("com.urbanairship.config.DISABLE_URL_FALLBACK_KEY", true);
        b();
    }

    @NonNull
    public AirshipUrlConfig getConfig() {
        AirshipUrlConfig airshipUrlConfig;
        synchronized (this.f36970c) {
            if (this.f36972e == null) {
                b();
            }
            airshipUrlConfig = this.f36972e;
        }
        return airshipUrlConfig;
    }

    public void onRemoteConfigUpdated(@NonNull RemoteAirshipConfig remoteAirshipConfig) {
        c(remoteAirshipConfig);
        this.f36968a.put("com.urbanairship.config.REMOTE_CONFIG_KEY", (JsonSerializable) remoteAirshipConfig);
    }

    public void removeUrlConfigListener(AirshipUrlConfig.Listener listener) {
        this.f36971d.remove(listener);
    }
}
