package com.urbanairship.config;

import androidx.annotation.NonNull;
import com.urbanairship.AirshipConfigOptions;
import com.urbanairship.http.RequestSession;

public class AirshipRuntimeConfig {

    /* renamed from: a  reason: collision with root package name */
    private final AirshipUrlConfigProvider f36956a;

    /* renamed from: b  reason: collision with root package name */
    private final AirshipConfigOptions f36957b;

    /* renamed from: c  reason: collision with root package name */
    private final PlatformProvider f36958c;

    /* renamed from: d  reason: collision with root package name */
    private final RequestSession f36959d;

    public AirshipRuntimeConfig(@NonNull PlatformProvider platformProvider, @NonNull AirshipConfigOptions airshipConfigOptions, @NonNull AirshipUrlConfigProvider airshipUrlConfigProvider, @NonNull RequestSession requestSession) {
        this.f36958c = platformProvider;
        this.f36957b = airshipConfigOptions;
        this.f36956a = airshipUrlConfigProvider;
        this.f36959d = requestSession;
    }

    @NonNull
    public AirshipConfigOptions getConfigOptions() {
        return this.f36957b;
    }

    public int getPlatform() {
        return this.f36958c.getPlatform();
    }

    @NonNull
    public RequestSession getRequestSession() {
        return this.f36959d;
    }

    @NonNull
    public AirshipUrlConfig getUrlConfig() {
        return this.f36956a.getConfig();
    }
}
