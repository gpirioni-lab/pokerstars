package com.onetrust.otpublishers.headless.Public.DataModel;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class OTRenameProfileParams {

    /* renamed from: a  reason: collision with root package name */
    public String f21380a;

    /* renamed from: b  reason: collision with root package name */
    public String f21381b;

    /* renamed from: c  reason: collision with root package name */
    public String f21382c;

    public static class OTRenameProfileParamsBuilder {

        /* renamed from: a  reason: collision with root package name */
        public String f21383a;

        /* renamed from: b  reason: collision with root package name */
        public String f21384b;

        /* renamed from: c  reason: collision with root package name */
        public String f21385c;

        @NonNull
        public static OTRenameProfileParamsBuilder newInstance() {
            return new OTRenameProfileParamsBuilder();
        }

        @NonNull
        public OTRenameProfileParams build() {
            return new OTRenameProfileParams(this);
        }

        public OTRenameProfileParamsBuilder setIdentifierType(@NonNull String str) {
            this.f21385c = str;
            return this;
        }

        public OTRenameProfileParamsBuilder setNewProfileID(@NonNull String str) {
            this.f21384b = str;
            return this;
        }

        public OTRenameProfileParamsBuilder setOldProfileID(@NonNull String str) {
            this.f21383a = str;
            return this;
        }
    }

    public OTRenameProfileParams(@NonNull OTRenameProfileParamsBuilder oTRenameProfileParamsBuilder) {
        this.f21380a = oTRenameProfileParamsBuilder.f21383a;
        this.f21381b = oTRenameProfileParamsBuilder.f21384b;
        this.f21382c = oTRenameProfileParamsBuilder.f21385c;
    }

    @Nullable
    public String getIdentifierType() {
        return this.f21382c;
    }

    @Nullable
    public String getNewProfileID() {
        return this.f21381b;
    }

    @Nullable
    public String getOldProfileID() {
        return this.f21380a;
    }

    @NonNull
    public String toString() {
        return "OTProfileSyncParams{oldProfileID=" + this.f21380a + ", newProfileID='" + this.f21381b + '\'' + ", identifierType='" + this.f21382c + '\'' + '}';
    }
}
