package com.onetrust.otpublishers.headless.Public.DataModel;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONObject;

public class OTUXParams {

    /* renamed from: a  reason: collision with root package name */
    public final JSONObject f21402a;

    /* renamed from: b  reason: collision with root package name */
    public final String f21403b;

    public static class OTUXParamsBuilder {

        /* renamed from: a  reason: collision with root package name */
        public String f21404a;

        /* renamed from: b  reason: collision with root package name */
        public JSONObject f21405b;

        @NonNull
        public static OTUXParamsBuilder newInstance() {
            return new OTUXParamsBuilder();
        }

        @NonNull
        public OTUXParams build() {
            return new OTUXParams(this);
        }

        @NonNull
        public OTUXParamsBuilder setOTSDKTheme(String str) {
            this.f21404a = str;
            return this;
        }

        @NonNull
        public OTUXParamsBuilder setUXParams(@NonNull JSONObject jSONObject) {
            this.f21405b = jSONObject;
            return this;
        }
    }

    public OTUXParams(@NonNull OTUXParamsBuilder oTUXParamsBuilder) {
        this.f21402a = oTUXParamsBuilder.f21405b;
        this.f21403b = oTUXParamsBuilder.f21404a;
    }

    @Nullable
    public String getOTSDKTheme() {
        return this.f21403b;
    }

    @Nullable
    public JSONObject getUxParam() {
        return this.f21402a;
    }

    @NonNull
    public String toString() {
        return "OTUXParams{uxParam=" + this.f21402a + ", otSDKTheme='" + this.f21403b + '\'' + '}';
    }
}
