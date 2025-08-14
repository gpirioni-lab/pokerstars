package com.appsflyer.internal;

import android.net.TrafficStats;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class AFd1uSDK<Result> implements Comparable<AFd1uSDK<?>>, Callable<AFc1bSDK> {
    private static final AtomicInteger AFLogger = new AtomicInteger();
    @NonNull
    public final AFd1tSDK AFInAppEventParameterName;
    public volatile int AFInAppEventType;
    @Nullable
    public AFc1bSDK AFKeystoreWrapper;
    private boolean AFVersionDeclaration;
    private final int afDebugLog;
    private final String afErrorLog;
    @Nullable
    private Throwable afInfoLog;
    private long afRDLog;
    @NonNull
    public final Set<AFd1tSDK> valueOf;
    @NonNull
    public final Set<AFd1tSDK> values = new HashSet();

    public AFd1uSDK(@NonNull AFd1tSDK aFd1tSDK, @NonNull AFd1tSDK[] aFd1tSDKArr, @Nullable String str) {
        HashSet hashSet = new HashSet();
        this.valueOf = hashSet;
        int incrementAndGet = AFLogger.incrementAndGet();
        this.afDebugLog = incrementAndGet;
        this.AFVersionDeclaration = false;
        this.AFInAppEventType = 0;
        this.AFInAppEventParameterName = aFd1tSDK;
        Collections.addAll(hashSet, aFd1tSDKArr);
        if (str != null) {
            this.afErrorLog = str;
        } else {
            this.afErrorLog = String.valueOf(incrementAndGet);
        }
    }

    public void AFInAppEventParameterName() {
        this.AFVersionDeclaration = true;
    }

    /* access modifiers changed from: protected */
    public abstract long AFInAppEventType();

    /* access modifiers changed from: protected */
    @NonNull
    public abstract AFc1bSDK AFKeystoreWrapper() throws Exception;

    /* renamed from: afDebugLog */
    public final AFc1bSDK call() throws Exception {
        TrafficStats.setThreadStatsTag("AppsFlyer".hashCode());
        this.AFKeystoreWrapper = null;
        this.afInfoLog = null;
        long currentTimeMillis = System.currentTimeMillis();
        this.AFInAppEventType++;
        try {
            AFc1bSDK AFKeystoreWrapper2 = AFKeystoreWrapper();
            this.AFKeystoreWrapper = AFKeystoreWrapper2;
            this.afRDLog = System.currentTimeMillis() - currentTimeMillis;
            values();
            return AFKeystoreWrapper2;
        } catch (Throwable th2) {
            this.afRDLog = System.currentTimeMillis() - currentTimeMillis;
            values();
            throw th2;
        }
    }

    /* access modifiers changed from: protected */
    public final boolean afErrorLog() {
        return this.AFVersionDeclaration;
    }

    @Nullable
    public final Throwable afInfoLog() {
        return this.afInfoLog;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AFd1uSDK aFd1uSDK = (AFd1uSDK) obj;
        if (this.AFInAppEventParameterName != aFd1uSDK.AFInAppEventParameterName) {
            return false;
        }
        return this.afErrorLog.equals(aFd1uSDK.afErrorLog);
    }

    public final int hashCode() {
        return (this.AFInAppEventParameterName.hashCode() * 31) + this.afErrorLog.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.AFInAppEventParameterName);
        sb2.append("-");
        sb2.append(this.afErrorLog);
        String obj = sb2.toString();
        if (String.valueOf(this.afDebugLog).equals(this.afErrorLog)) {
            return obj;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(obj);
        sb3.append("-");
        sb3.append(this.afDebugLog);
        return sb3.toString();
    }

    /* access modifiers changed from: protected */
    public abstract boolean valueOf();

    /* renamed from: values */
    public final int compareTo(AFd1uSDK<?> aFd1uSDK) {
        int i10 = this.AFInAppEventParameterName.onInstallConversionFailureNative - aFd1uSDK.AFInAppEventParameterName.onInstallConversionFailureNative;
        if (i10 != 0) {
            return i10;
        }
        if (this.afErrorLog.equals(aFd1uSDK.afErrorLog)) {
            return 0;
        }
        return this.afDebugLog - aFd1uSDK.afDebugLog;
    }

    /* access modifiers changed from: protected */
    public void values() {
    }

    /* access modifiers changed from: protected */
    public void values(Throwable th2) {
    }
}
