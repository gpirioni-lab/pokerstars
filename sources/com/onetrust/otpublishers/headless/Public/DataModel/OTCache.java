package com.onetrust.otpublishers.headless.Public.DataModel;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class OTCache {

    /* renamed from: a  reason: collision with root package name */
    public final String f21352a;

    public static class OTCacheBuilder {

        /* renamed from: a  reason: collision with root package name */
        public String f21353a;

        @NonNull
        public static OTCacheBuilder newInstance() {
            return new OTCacheBuilder();
        }

        @NonNull
        public OTCache build() {
            return new OTCache(this);
        }

        @NonNull
        @Deprecated
        public OTCacheBuilder setDataSubjectIdentifier(@NonNull String str) {
            this.f21353a = str;
            return this;
        }
    }

    public OTCache(@NonNull OTCacheBuilder oTCacheBuilder) {
        this.f21352a = oTCacheBuilder.f21353a;
    }

    @Nullable
    public String getDataSubjectIdentifier() {
        return this.f21352a;
    }

    @NonNull
    public String toString() {
        return "OTCache{dataSubjectIdentifier='" + this.f21352a + '\'' + '}';
    }
}
