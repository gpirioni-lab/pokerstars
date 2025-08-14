package com.onetrust.otpublishers.headless.Public.DataModel;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;

public class OTSdkParams {

    /* renamed from: a  reason: collision with root package name */
    public final String f21386a;

    /* renamed from: b  reason: collision with root package name */
    public final String f21387b;

    /* renamed from: c  reason: collision with root package name */
    public final String f21388c;

    /* renamed from: d  reason: collision with root package name */
    public final OTProfileSyncParams f21389d;

    /* renamed from: e  reason: collision with root package name */
    public final OTUXParams f21390e;

    /* renamed from: f  reason: collision with root package name */
    public final String f21391f;

    /* renamed from: g  reason: collision with root package name */
    public final String f21392g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f21393h;

    public static class SdkParamsBuilder {

        /* renamed from: a  reason: collision with root package name */
        public String f21394a;

        /* renamed from: b  reason: collision with root package name */
        public String f21395b;

        /* renamed from: c  reason: collision with root package name */
        public String f21396c;

        /* renamed from: d  reason: collision with root package name */
        public OTProfileSyncParams f21397d;

        /* renamed from: e  reason: collision with root package name */
        public String f21398e;

        /* renamed from: f  reason: collision with root package name */
        public String f21399f;

        /* renamed from: g  reason: collision with root package name */
        public OTUXParams f21400g;

        /* renamed from: h  reason: collision with root package name */
        public boolean f21401h;

        @NonNull
        public static SdkParamsBuilder newInstance() {
            return new SdkParamsBuilder();
        }

        @NonNull
        public OTSdkParams build() {
            return new OTSdkParams(this);
        }

        @NonNull
        public SdkParamsBuilder setAPIVersion(@NonNull String str) {
            this.f21396c = str;
            return this;
        }

        @NonNull
        public SdkParamsBuilder setOTCountryCode(@NonNull String str) {
            this.f21394a = str;
            return this;
        }

        @NonNull
        public SdkParamsBuilder setOTRegionCode(@NonNull String str) {
            this.f21395b = str;
            return this;
        }

        @NonNull
        public SdkParamsBuilder setOTUXParams(@NonNull OTUXParams oTUXParams) {
            this.f21400g = oTUXParams;
            return this;
        }

        @NonNull
        @Deprecated
        public SdkParamsBuilder setOtBannerHeightRatio(@NonNull String str) {
            OTLogger.a(5, "OneTrust", "setOtBannerHeightRatio() method is deprecated and eventually will get removed from SDK. Please configure the banner height from OT admin UI template settings");
            this.f21399f = str;
            return this;
        }

        @NonNull
        public SdkParamsBuilder setProfileSyncParams(@NonNull OTProfileSyncParams oTProfileSyncParams) {
            this.f21397d = oTProfileSyncParams;
            return this;
        }

        @NonNull
        public SdkParamsBuilder setSyncWebSDKConsent(boolean z10) {
            this.f21401h = z10;
            return this;
        }

        @NonNull
        public SdkParamsBuilder shouldCreateProfile(@NonNull String str) {
            this.f21398e = str;
            return this;
        }
    }

    public OTSdkParams(@NonNull SdkParamsBuilder sdkParamsBuilder) {
        this.f21386a = sdkParamsBuilder.f21394a;
        this.f21387b = sdkParamsBuilder.f21395b;
        this.f21388c = sdkParamsBuilder.f21396c;
        this.f21389d = sdkParamsBuilder.f21397d;
        this.f21391f = sdkParamsBuilder.f21398e;
        this.f21392g = sdkParamsBuilder.f21399f;
        this.f21390e = sdkParamsBuilder.f21400g;
        this.f21393h = sdkParamsBuilder.f21401h;
    }

    @Nullable
    public String getCreateProfile() {
        return this.f21391f;
    }

    @Nullable
    public String getOTCountryCode() {
        return this.f21386a;
    }

    @Nullable
    public String getOTRegionCode() {
        return this.f21387b;
    }

    @Nullable
    public String getOTSdkAPIVersion() {
        return this.f21388c;
    }

    @Nullable
    public OTUXParams getOTUXParams() {
        return this.f21390e;
    }

    @Nullable
    public String getOtBannerHeight() {
        return this.f21392g;
    }

    @Nullable
    public OTProfileSyncParams getOtProfileSyncParams() {
        return this.f21389d;
    }

    public boolean getSyncWebSDKConsent() {
        return this.f21393h;
    }
}
