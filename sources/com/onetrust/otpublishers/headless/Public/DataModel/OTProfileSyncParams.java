package com.onetrust.otpublishers.headless.Public.DataModel;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class OTProfileSyncParams {

    /* renamed from: a  reason: collision with root package name */
    public String f21368a;

    /* renamed from: b  reason: collision with root package name */
    public String f21369b;

    /* renamed from: c  reason: collision with root package name */
    public String f21370c;

    /* renamed from: d  reason: collision with root package name */
    public String f21371d;

    /* renamed from: e  reason: collision with root package name */
    public String f21372e;

    /* renamed from: f  reason: collision with root package name */
    public String f21373f;

    public static class OTProfileSyncParamsBuilder {

        /* renamed from: a  reason: collision with root package name */
        public String f21374a;

        /* renamed from: b  reason: collision with root package name */
        public String f21375b;

        /* renamed from: c  reason: collision with root package name */
        public String f21376c;

        /* renamed from: d  reason: collision with root package name */
        public String f21377d;

        /* renamed from: e  reason: collision with root package name */
        public String f21378e;

        /* renamed from: f  reason: collision with root package name */
        public String f21379f;

        @NonNull
        public static OTProfileSyncParamsBuilder newInstance() {
            return new OTProfileSyncParamsBuilder();
        }

        @NonNull
        public OTProfileSyncParams build() {
            return new OTProfileSyncParams(this);
        }

        public OTProfileSyncParamsBuilder setIdentifier(@NonNull String str) {
            this.f21375b = str;
            return this;
        }

        public OTProfileSyncParamsBuilder setIdentifierType(@NonNull String str) {
            this.f21376c = str;
            return this;
        }

        public OTProfileSyncParamsBuilder setSyncGroupId(@NonNull String str) {
            this.f21379f = str;
            return this;
        }

        public OTProfileSyncParamsBuilder setSyncProfile(@NonNull String str) {
            this.f21374a = str;
            return this;
        }

        public OTProfileSyncParamsBuilder setSyncProfileAuth(@NonNull String str) {
            this.f21377d = str;
            return this;
        }

        public OTProfileSyncParamsBuilder setTenantId(@NonNull String str) {
            this.f21378e = str;
            return this;
        }
    }

    public OTProfileSyncParams(@NonNull OTProfileSyncParamsBuilder oTProfileSyncParamsBuilder) {
        this.f21368a = oTProfileSyncParamsBuilder.f21374a;
        this.f21369b = oTProfileSyncParamsBuilder.f21375b;
        this.f21370c = oTProfileSyncParamsBuilder.f21376c;
        this.f21371d = oTProfileSyncParamsBuilder.f21377d;
        this.f21372e = oTProfileSyncParamsBuilder.f21378e;
        this.f21373f = oTProfileSyncParamsBuilder.f21379f;
    }

    @Nullable
    public String getIdentifier() {
        return this.f21369b;
    }

    @Nullable
    public String getIdentifierType() {
        return this.f21370c;
    }

    @Nullable
    public String getSyncGroupId() {
        return this.f21373f;
    }

    @Nullable
    public String getSyncProfile() {
        return this.f21368a;
    }

    @Nullable
    public String getSyncProfileAuth() {
        return this.f21371d;
    }

    @Nullable
    public String getTenantId() {
        return this.f21372e;
    }

    @NonNull
    public String toString() {
        return "OTProfileSyncParams{syncProfile=" + this.f21368a + ", identifier='" + this.f21369b + '\'' + ", identifierType='" + this.f21370c + '\'' + ", syncProfileAuth='" + this.f21371d + '\'' + ", tenantId='" + this.f21372e + '\'' + ", syncGroupId='" + this.f21373f + '\'' + '}';
    }
}
