package com.onetrust.otpublishers.headless.Public.Response;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class OTResponse {

    /* renamed from: a  reason: collision with root package name */
    public final String f21416a;

    /* renamed from: b  reason: collision with root package name */
    public final int f21417b;

    /* renamed from: c  reason: collision with root package name */
    public final String f21418c;

    /* renamed from: d  reason: collision with root package name */
    public final String f21419d;

    public OTResponse(@NonNull String str, int i10, @NonNull String str2, @Nullable String str3) {
        this.f21416a = str;
        this.f21417b = i10;
        this.f21418c = str2;
        this.f21419d = str3;
    }

    public int getResponseCode() {
        return this.f21417b;
    }

    @Nullable
    public String getResponseData() {
        return this.f21419d;
    }

    @NonNull
    public String getResponseMessage() {
        return this.f21418c;
    }

    @NonNull
    public String getResponseType() {
        return this.f21416a;
    }

    @NonNull
    public String toString() {
        return "OTResponse{responseType='" + this.f21416a + '\'' + ", responseCode=" + this.f21417b + ", responseMessage='" + this.f21418c + '\'' + ", responseData='" + this.f21419d + '\'' + '}';
    }
}
