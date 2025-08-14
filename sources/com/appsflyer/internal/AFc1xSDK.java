package com.appsflyer.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.PurchaseHandler;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public final class AFc1xSDK implements AFc1ySDK {
    private static final int AFKeystoreWrapper = ((int) TimeUnit.SECONDS.toMillis(30));
    private ExecutorService AFInAppEventParameterName;
    private ExecutorService AFInAppEventType;
    private AFb1wSDK AFLogger;
    private AFf1cSDK AFLogger$LogLevel;
    private AFd1xSDK AFVersionDeclaration;
    private AFe1pSDK AppsFlyer2dXConversionCallback;
    private PurchaseHandler afDebugLog;
    private AFe1hSDK afErrorLog;
    private AFf1iSDK afErrorLogForExcManagerOnly;
    private AFc1sSDK afInfoLog;
    private AFb1gSDK afRDLog;
    private AFb1ySDK afWarnLog;
    private AFe1rSDK getLevel;
    private AFa1cSDK init;
    private AFf1rSDK onAppOpenAttribution;
    private AFc1wSDK onAppOpenAttributionNative;
    private AFb1cSDK onAttributionFailureNative;
    private AFb1sSDK onConversionDataSuccess;
    private AFb1iSDK onDeepLinkingNative;
    private AFf1tSDK onInstallConversionDataLoadedNative;
    private AFd1ySDK onInstallConversionFailureNative;
    private AFb1tSDK onResponse;
    private AFa1kSDK onResponseErrorNative;
    private AFa1gSDK onResponseNative;
    public final AFc1zSDK valueOf = new AFc1zSDK();
    private ScheduledExecutorService values;

    static class AFa1vSDK implements ThreadFactory {
        private static final AtomicInteger AFInAppEventType = new AtomicInteger();
        private final AtomicInteger valueOf = new AtomicInteger();

        public AFa1vSDK() {
            AFInAppEventType.incrementAndGet();
        }

        public final Thread newThread(Runnable runnable) {
            int i10 = AFInAppEventType.get();
            int incrementAndGet = this.valueOf.incrementAndGet();
            StringBuilder sb2 = new StringBuilder("queue-");
            sb2.append(i10);
            sb2.append("-");
            sb2.append(incrementAndGet);
            return new Thread(runnable, sb2.toString());
        }
    }

    @NonNull
    private synchronized AFb1tSDK onConversionDataSuccess() {
        if (this.onResponse == null) {
            this.onResponse = new AFb1tSDK(afWarnLog(), AFInAppEventParameterName());
        }
        return this.onResponse;
    }

    /* access modifiers changed from: private */
    @NonNull
    /* renamed from: onDeepLinking */
    public synchronized AFc1wSDK onResponseErrorNative() {
        if (this.onAppOpenAttributionNative == null) {
            this.onAppOpenAttributionNative = new AFc1wSDK(this);
        }
        return this.onAppOpenAttributionNative;
    }

    @NonNull
    private synchronized AFc1sSDK onDeepLinkingNative() {
        if (this.afInfoLog == null) {
            this.afInfoLog = new AFc1sSDK(new AFc1lSDK(AFKeystoreWrapper), AFInAppEventType());
        }
        return this.afInfoLog;
    }

    @NonNull
    private synchronized ExecutorService onResponseNative() {
        if (this.AFInAppEventParameterName == null) {
            this.AFInAppEventParameterName = Executors.newSingleThreadExecutor();
        }
        return this.AFInAppEventParameterName;
    }

    @NonNull
    public final synchronized AFb1gSDK AFInAppEventParameterName() {
        if (this.afRDLog == null) {
            AFc1zSDK afWarnLog2 = afWarnLog();
            Context context = this.valueOf.values;
            if (context != null) {
                this.afRDLog = new AFb1gSDK(afWarnLog2, new AFb1eSDK(AFa1bSDK.valueOf(context)));
            } else {
                throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
            }
        }
        return this.afRDLog;
    }

    @NonNull
    public final synchronized ExecutorService AFInAppEventType() {
        if (this.AFInAppEventType == null) {
            this.AFInAppEventType = Executors.newCachedThreadPool();
        }
        return this.AFInAppEventType;
    }

    @NonNull
    public final AFb1fSDK AFKeystoreWrapper() {
        Context context = this.valueOf.values;
        if (context != null) {
            return new AFb1eSDK(AFa1bSDK.valueOf(context));
        }
        throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
    }

    @NonNull
    public final AFe1rSDK AFLogger() {
        if (this.getLevel == null) {
            Context context = this.valueOf.values;
            if (context != null) {
                if (this.onInstallConversionDataLoadedNative == null) {
                    this.onInstallConversionDataLoadedNative = new AFf1mSDK();
                }
                AFf1tSDK aFf1tSDK = this.onInstallConversionDataLoadedNative;
                if (this.onAttributionFailureNative == null) {
                    this.onAttributionFailureNative = new AFa1vSDK();
                }
                AFb1cSDK aFb1cSDK = this.onAttributionFailureNative;
                if (this.AFLogger$LogLevel == null) {
                    Context context2 = this.valueOf.values;
                    if (context2 != null) {
                        this.AFLogger$LogLevel = new AFf1dSDK(context2);
                    } else {
                        throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
                    }
                }
                AFf1cSDK aFf1cSDK = this.AFLogger$LogLevel;
                if (this.onResponseErrorNative == null) {
                    this.onResponseErrorNative = new AFa1jSDK();
                }
                AFa1kSDK aFa1kSDK = this.onResponseErrorNative;
                AFe1hSDK afErrorLog2 = afErrorLog();
                AFb1fSDK AFKeystoreWrapper2 = AFKeystoreWrapper();
                AFb1gSDK AFInAppEventParameterName2 = AFInAppEventParameterName();
                if (this.onResponseNative == null) {
                    this.onResponseNative = new AFa1gSDK();
                }
                this.getLevel = new AFe1tSDK(context, aFf1tSDK, aFb1cSDK, aFf1cSDK, aFa1kSDK, afErrorLog2, AFKeystoreWrapper2, AFInAppEventParameterName2, this.onResponseNative, getLevel(), new AFb1xSDK(), afWarnLog(), onConversionDataSuccess());
            } else {
                throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
            }
        }
        return this.getLevel;
    }

    @NonNull
    public final synchronized AFd1xSDK AFLogger$LogLevel() {
        if (this.AFVersionDeclaration == null) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 6, 300, TimeUnit.SECONDS, new LinkedBlockingQueue<Runnable>() {
                /* access modifiers changed from: private */
                /* renamed from: values */
                public boolean offer(Runnable runnable) {
                    if (isEmpty()) {
                        return super.offer(runnable);
                    }
                    return false;
                }
            }, new AFa1vSDK());
            threadPoolExecutor.setRejectedExecutionHandler(new p());
            this.AFVersionDeclaration = new AFd1xSDK(threadPoolExecutor);
        }
        return this.AFVersionDeclaration;
    }

    @NonNull
    public final synchronized AFf1iSDK AFVersionDeclaration() {
        if (this.afErrorLogForExcManagerOnly == null) {
            this.afErrorLogForExcManagerOnly = new AFf1iSDK();
        }
        return this.afErrorLogForExcManagerOnly;
    }

    @NonNull
    public final synchronized AFa1cSDK AppsFlyer2dXConversionCallback() {
        if (this.init == null) {
            this.init = new AFa1hSDK(afWarnLog());
        }
        return this.init;
    }

    @NonNull
    public final synchronized PurchaseHandler afDebugLog() {
        if (this.afDebugLog == null) {
            this.afDebugLog = new PurchaseHandler(this);
        }
        return this.afDebugLog;
    }

    @NonNull
    public final synchronized AFe1hSDK afErrorLog() {
        if (this.afErrorLog == null) {
            this.afErrorLog = new AFe1hSDK(AFKeystoreWrapper());
        }
        return this.afErrorLog;
    }

    @NonNull
    public final synchronized AFb1ySDK afErrorLogForExcManagerOnly() {
        if (this.afWarnLog == null) {
            this.afWarnLog = new AFb1vSDK();
        }
        return this.afWarnLog;
    }

    @NonNull
    public final synchronized AFb1wSDK afInfoLog() {
        if (this.AFLogger == null) {
            AFb1uSDK aFb1uSDK = new AFb1uSDK(AFKeystoreWrapper());
            this.AFLogger = new AFb1wSDK(new AFe1xSDK(), AFInAppEventParameterName(), getLevel(), aFb1uSDK, new AFc1oSDK(onDeepLinkingNative(), AFInAppEventParameterName(), AppsFlyerProperties.getInstance(), onAppOpenAttributionNative()), new AFe1uSDK(AFInAppEventParameterName(), aFb1uSDK), AFLogger$LogLevel());
        }
        return this.AFLogger;
    }

    @NonNull
    public final AFf1cSDK afRDLog() {
        if (this.AFLogger$LogLevel == null) {
            Context context = this.valueOf.values;
            if (context != null) {
                this.AFLogger$LogLevel = new AFf1dSDK(context);
            } else {
                throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
            }
        }
        return this.AFLogger$LogLevel;
    }

    @NonNull
    public final synchronized AFc1zSDK afWarnLog() {
        return this.valueOf;
    }

    @NonNull
    public final synchronized AFe1pSDK getLevel() {
        if (this.AppsFlyer2dXConversionCallback == null) {
            this.AppsFlyer2dXConversionCallback = new AFe1pSDK(afWarnLog(), new AFe1ySDK());
        }
        return this.AppsFlyer2dXConversionCallback;
    }

    @NonNull
    public final AFf1rSDK init() {
        if (this.onAppOpenAttribution == null) {
            this.onAppOpenAttribution = new AFf1sSDK();
        }
        return this.onAppOpenAttribution;
    }

    @NonNull
    public final synchronized AFd1ySDK onAppOpenAttributionNative() {
        if (this.onInstallConversionFailureNative == null) {
            this.onInstallConversionFailureNative = new AFd1ySDK(AFInAppEventParameterName(), AFKeystoreWrapper());
        }
        return this.onInstallConversionFailureNative;
    }

    @NonNull
    public final AFb1iSDK onAttributionFailureNative() {
        if (this.onDeepLinkingNative == null) {
            ExecutorService onResponseNative2 = onResponseNative();
            AFb1sSDK onInstallConversionDataLoadedNative2 = onInstallConversionDataLoadedNative();
            if (this.onAppOpenAttribution == null) {
                this.onAppOpenAttribution = new AFf1sSDK();
            }
            this.onDeepLinkingNative = new AFb1lSDK(onResponseNative2, onInstallConversionDataLoadedNative2, this.onAppOpenAttribution);
        }
        return this.onDeepLinkingNative;
    }

    @NonNull
    public final synchronized AFb1sSDK onInstallConversionDataLoadedNative() {
        if (this.onConversionDataSuccess == null) {
            this.onConversionDataSuccess = new AFb1sSDK(this);
        }
        return this.onConversionDataSuccess;
    }

    @NonNull
    public final AFf1tSDK onInstallConversionFailureNative() {
        if (this.onInstallConversionDataLoadedNative == null) {
            this.onInstallConversionDataLoadedNative = new AFf1mSDK();
        }
        return this.onInstallConversionDataLoadedNative;
    }

    @NonNull
    public final AFc1oSDK valueOf() {
        return new AFc1oSDK(onDeepLinkingNative(), AFInAppEventParameterName(), AppsFlyerProperties.getInstance(), onAppOpenAttributionNative());
    }

    @NonNull
    public final synchronized ScheduledExecutorService values() {
        if (this.values == null) {
            this.values = Executors.newScheduledThreadPool(2);
        }
        return this.values;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void AFInAppEventParameterName(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        try {
            threadPoolExecutor.getQueue().put(runnable);
        } catch (InterruptedException e10) {
            AFLogger.afErrorLogForExcManagerOnly("could not create executor for queue", e10);
            Thread.currentThread().interrupt();
        }
    }
}
