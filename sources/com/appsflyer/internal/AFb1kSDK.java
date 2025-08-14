package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public abstract class AFb1kSDK<T> {
    private final String[] AFInAppEventParameterName;
    public final FutureTask<T> AFInAppEventType = new FutureTask<>(new Callable<T>() {
        public final T call() {
            if (AFb1kSDK.this.valueOf()) {
                return AFb1kSDK.this.AFKeystoreWrapper();
            }
            return null;
        }
    });
    public final String AFKeystoreWrapper;
    public final Context valueOf;
    public final AFc1ySDK values;

    public AFb1kSDK(Context context, AFc1ySDK aFc1ySDK, String str, String... strArr) {
        this.valueOf = context;
        this.AFKeystoreWrapper = str;
        this.AFInAppEventParameterName = strArr;
        this.values = aFc1ySDK;
    }

    @Nullable
    public T AFInAppEventParameterName() {
        try {
            return this.AFInAppEventType.get(500, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            AFLogger.afErrorLog(e10.getMessage(), e10);
            return null;
        }
    }

    /* access modifiers changed from: protected */
    public abstract T AFKeystoreWrapper();

    public final boolean valueOf() {
        try {
            ProviderInfo resolveContentProvider = this.valueOf.getPackageManager().resolveContentProvider(this.AFKeystoreWrapper, 128);
            if (resolveContentProvider == null || !Arrays.asList(this.AFInAppEventParameterName).contains(AFa1fSDK.AFInAppEventParameterName(this.valueOf.getPackageManager(), resolveContentProvider.packageName))) {
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException | CertificateException e10) {
            AFLogger.afErrorLog(e10.getMessage(), e10);
            return false;
        }
    }
}
