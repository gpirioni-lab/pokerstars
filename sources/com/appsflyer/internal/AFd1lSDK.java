package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import com.appsflyer.internal.components.queue.exceptions.CreateHttpCallException;
import java.io.IOException;

public abstract class AFd1lSDK<Result> extends AFd1uSDK<AFc1dSDK<Result>> {
    private AFa1cSDK AFLogger;
    @Nullable
    private String AFLogger$LogLevel;
    @Nullable
    public AFc1dSDK<Result> afDebugLog;
    protected final AFc1oSDK afErrorLog;
    protected final AFb1ySDK afInfoLog;
    public final AFe1pSDK afRDLog;

    private AFd1lSDK(@NonNull AFd1tSDK aFd1tSDK, @NonNull AFd1tSDK[] aFd1tSDKArr, @NonNull AFc1oSDK aFc1oSDK, @NonNull AFe1pSDK aFe1pSDK, @NonNull AFb1ySDK aFb1ySDK, @NonNull AFa1cSDK aFa1cSDK, @Nullable String str) {
        super(aFd1tSDK, aFd1tSDKArr, str);
        this.afErrorLog = aFc1oSDK;
        this.afRDLog = aFe1pSDK;
        this.afInfoLog = aFb1ySDK;
        this.AFLogger = aFa1cSDK;
    }

    public final void AFInAppEventParameterName() {
        String str;
        super.AFInAppEventParameterName();
        if (afRDLog() && (str = this.afRDLog.values) != null && !str.trim().isEmpty()) {
            AFc1qSDK AFInAppEventType = AFInAppEventType(str);
            if (AFInAppEventType != null) {
                valueOf(AFInAppEventType.AFInAppEventParameterName);
            } else {
                AFLogger.afErrorLogForExcManagerOnly("Failed to create a cached HTTP call", new CreateHttpCallException("createHttpCall returned null"));
            }
        }
    }

    public long AFInAppEventType() {
        return 60000;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public abstract AFc1qSDK<Result> AFInAppEventType(@NonNull String str);

    @NonNull
    public AFc1bSDK AFKeystoreWrapper() throws Exception {
        if (!afWarnLog() || !this.afRDLog.AFKeystoreWrapper()) {
            String str = this.afRDLog.values;
            if (str == null || str.trim().isEmpty()) {
                AppsFlyerRequestListener AFLogger2 = AFLogger();
                if (AFLogger2 != null) {
                    AFLogger2.onError(41, "No dev key");
                }
                throw new AFd1sSDK();
            }
            AFc1qSDK AFInAppEventType = AFInAppEventType(str);
            if (AFInAppEventType == null) {
                AFLogger.afErrorLogForExcManagerOnly("Failed to create a cached HTTP call", new CreateHttpCallException("createHttpCall returned null"));
                return AFc1bSDK.FAILURE;
            }
            if (afRDLog()) {
                valueOf(AFInAppEventType.AFInAppEventParameterName);
            }
            AFc1dSDK<Result> AFKeystoreWrapper = AFInAppEventType.AFKeystoreWrapper();
            this.afDebugLog = AFKeystoreWrapper;
            this.afInfoLog.values(AFInAppEventType.AFInAppEventParameterName.AFKeystoreWrapper, AFKeystoreWrapper.getStatusCode(), AFKeystoreWrapper.getBody().toString());
            AppsFlyerRequestListener AFLogger3 = AFLogger();
            if (AFLogger3 != null) {
                if (AFKeystoreWrapper.isSuccessful()) {
                    AFLogger3.onSuccess();
                } else {
                    StringBuilder sb2 = new StringBuilder("Status code failure ");
                    sb2.append(AFKeystoreWrapper.getStatusCode());
                    AFLogger3.onError(50, sb2.toString());
                }
            }
            if (AFKeystoreWrapper.isSuccessful()) {
                return AFc1bSDK.SUCCESS;
            }
            return AFc1bSDK.FAILURE;
        }
        AppsFlyerRequestListener AFLogger4 = AFLogger();
        if (AFLogger4 != null) {
            AFLogger4.onError(11, "Skipping event because 'isStopped' is true");
        }
        throw new AFd1oSDK();
    }

    /* access modifiers changed from: protected */
    @Nullable
    public abstract AppsFlyerRequestListener AFLogger();

    /* access modifiers changed from: protected */
    public abstract boolean afRDLog();

    /* access modifiers changed from: protected */
    public boolean afWarnLog() {
        return true;
    }

    public boolean valueOf() {
        if (afInfoLog() instanceof AFd1oSDK) {
            return false;
        }
        if (this.AFKeystoreWrapper == AFc1bSDK.TIMEOUT) {
            return true;
        }
        Throwable afInfoLog2 = afInfoLog();
        if (!(afInfoLog2 instanceof IOException) || (afInfoLog2 instanceof ParsingException)) {
            return false;
        }
        return true;
    }

    public final void values(Throwable th2) {
        AFLogger.afErrorLog("Error while sending request to server: ".concat(String.valueOf(th2)), th2, true, !(th2 instanceof HttpException));
        AppsFlyerRequestListener AFLogger2 = AFLogger();
        if (AFLogger2 != null) {
            String message = th2.getMessage();
            if (message == null) {
                message = "";
            }
            AFLogger2.onError(40, message);
        }
    }

    public AFd1lSDK(@NonNull AFd1tSDK aFd1tSDK, @NonNull AFd1tSDK[] aFd1tSDKArr, @NonNull AFc1ySDK aFc1ySDK, @Nullable String str) {
        this(aFd1tSDK, aFd1tSDKArr, aFc1ySDK.valueOf(), aFc1ySDK.getLevel(), aFc1ySDK.afErrorLogForExcManagerOnly(), aFc1ySDK.AppsFlyer2dXConversionCallback(), str);
    }

    @VisibleForTesting
    private void valueOf(AFb1zSDK aFb1zSDK) {
        String str = this.AFLogger$LogLevel;
        this.AFLogger$LogLevel = this.AFLogger.AFInAppEventType(new AFa1uSDK(aFb1zSDK.AFKeystoreWrapper, aFb1zSDK.AFInAppEventType(), "6.12.3", this.AFInAppEventParameterName));
        if (str != null) {
            this.AFLogger.valueOf(str);
        }
    }

    public void values() {
        String str;
        if (this.AFKeystoreWrapper == AFc1bSDK.SUCCESS) {
            String str2 = this.AFLogger$LogLevel;
            if (str2 != null) {
                this.AFLogger.valueOf(str2);
            }
        } else if (!valueOf() && (str = this.AFLogger$LogLevel) != null) {
            this.AFLogger.valueOf(str);
        }
    }

    public AFd1lSDK(@NonNull AFd1tSDK aFd1tSDK, @NonNull AFd1tSDK[] aFd1tSDKArr, @NonNull AFc1ySDK aFc1ySDK, @Nullable String str, @Nullable String str2) {
        this(aFd1tSDK, aFd1tSDKArr, aFc1ySDK.valueOf(), aFc1ySDK.getLevel(), aFc1ySDK.afErrorLogForExcManagerOnly(), aFc1ySDK.AppsFlyer2dXConversionCallback(), str);
        this.AFLogger$LogLevel = str2;
    }
}
