package com.urbanairship;

import androidx.annotation.NonNull;

public class PreferenceData {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    protected String f36259a;

    /* renamed from: b  reason: collision with root package name */
    protected String f36260b;

    public PreferenceData(@NonNull String str, String str2) {
        this.f36259a = str;
        this.f36260b = str2;
    }

    public String getKey() {
        return this.f36259a;
    }

    public String getValue() {
        return this.f36260b;
    }
}
