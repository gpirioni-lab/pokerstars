package com.urbanairship.config;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.c;

public class AirshipUrlConfig {

    /* renamed from: a  reason: collision with root package name */
    private final String f36960a;

    /* renamed from: b  reason: collision with root package name */
    private final String f36961b;

    /* renamed from: c  reason: collision with root package name */
    private final String f36962c;

    /* renamed from: d  reason: collision with root package name */
    private final String f36963d;

    public static class Builder {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public String f36964a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public String f36965b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public String f36966c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public String f36967d;

        @NonNull
        public AirshipUrlConfig build() {
            return new AirshipUrlConfig(this);
        }

        @NonNull
        public Builder setAnalyticsUrl(@Nullable String str) {
            this.f36965b = str;
            return this;
        }

        @NonNull
        public Builder setDeviceUrl(@Nullable String str) {
            this.f36964a = str;
            return this;
        }

        @NonNull
        public Builder setRemoteDataUrl(@Nullable String str) {
            this.f36967d = str;
            return this;
        }

        @NonNull
        public Builder setWalletUrl(@Nullable String str) {
            this.f36966c = str;
            return this;
        }
    }

    public interface Listener {
        void onUrlConfigUpdated();
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    @NonNull
    public UrlBuilder analyticsUrl() {
        return new UrlBuilder(this.f36961b);
    }

    @NonNull
    public UrlBuilder deviceUrl() {
        return new UrlBuilder(this.f36960a);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AirshipUrlConfig airshipUrlConfig = (AirshipUrlConfig) obj;
        if (!c.a(this.f36961b, airshipUrlConfig.f36961b) || !c.a(this.f36960a, airshipUrlConfig.f36960a) || !c.a(this.f36963d, airshipUrlConfig.f36963d) || !c.a(this.f36962c, airshipUrlConfig.f36962c)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return c.b(this.f36961b, this.f36960a, this.f36963d, this.f36962c);
    }

    public boolean isDeviceUrlAvailable() {
        return this.f36960a != null;
    }

    @NonNull
    public UrlBuilder remoteDataUrl() {
        return new UrlBuilder(this.f36963d);
    }

    @NonNull
    public UrlBuilder walletUrl() {
        return new UrlBuilder(this.f36962c);
    }

    private AirshipUrlConfig(Builder builder) {
        this.f36960a = builder.f36964a;
        this.f36961b = builder.f36965b;
        this.f36962c = builder.f36966c;
        this.f36963d = builder.f36967d;
    }
}
