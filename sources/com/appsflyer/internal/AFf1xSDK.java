package com.appsflyer.internal;

import androidx.annotation.Nullable;

public abstract class AFf1xSDK extends AFe1bSDK {
    AFf1xSDK() {
        this((String) null, (Boolean) null);
    }

    public final boolean AFLogger() {
        return false;
    }

    public final boolean afErrorLog() {
        return false;
    }

    public final boolean afInfoLog() {
        return false;
    }

    AFf1xSDK(@Nullable String str, @Nullable Boolean bool) {
        super(str, (String) null, Boolean.FALSE, (Boolean) null, bool);
    }
}
