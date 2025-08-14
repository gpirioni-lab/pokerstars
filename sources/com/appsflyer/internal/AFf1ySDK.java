package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public final class AFf1ySDK {
    public final long AFInAppEventParameterName;
    @NonNull
    public final String AFInAppEventType;
    public final int AFKeystoreWrapper;
    @Nullable
    public final AFf1qSDK AFLogger;
    @Nullable
    public final String afDebugLog;
    @Nullable
    public final Throwable afRDLog;
    @Nullable
    public final String valueOf;
    public final long values;

    public AFf1ySDK(@Nullable String str, @NonNull String str2, long j10, long j11, int i10, @Nullable AFf1qSDK aFf1qSDK, @Nullable String str3, Throwable th2) {
        this.valueOf = str;
        this.AFInAppEventType = str2;
        this.values = j10;
        this.AFInAppEventParameterName = j11;
        this.AFKeystoreWrapper = i10;
        this.AFLogger = aFf1qSDK;
        this.afDebugLog = str3;
        this.afRDLog = th2;
    }
}
