package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AFInAppEventType;
import com.appsflyer.AFLogger;
import com.appsflyer.AFVersionDeclaration;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerInAppPurchaseValidatorListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.PurchaseHandler;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.AFa1sSDK;
import com.appsflyer.internal.AFb1iSDK;
import com.appsflyer.internal.AFd1gSDK;
import com.appsflyer.internal.AFf1jSDK;
import com.appsflyer.internal.platform_extension.PluginInfo;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.firebase.messaging.Constants;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.URI;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p9.c;

public final class AFa1bSDK extends AppsFlyerLib {
    static AppsFlyerInAppPurchaseValidatorListener AFInAppEventParameterName = null;
    public static final String AFInAppEventType = "6.12";
    @VisibleForTesting
    private static AFa1bSDK afErrorLog = new AFa1bSDK();
    private static int onAppOpenAttribution = 1;
    private static int onAttributionFailureNative;
    private static int onConversionDataFail;
    private static char[] onConversionDataSuccess;
    private static boolean onDeepLinking;
    private static boolean onResponseNative;
    static final String valueOf = "265";
    public static final String values;
    public volatile AppsFlyerConversionListener AFKeystoreWrapper = null;
    private long AFLogger = -1;
    private boolean AFLogger$LogLevel = false;
    private String AFVersionDeclaration;
    private SharedPreferences AppsFlyer2dXConversionCallback;
    public AFa1fSDK afDebugLog;
    private boolean afErrorLogForExcManagerOnly;
    private long afInfoLog = -1;
    String afRDLog;
    private long afWarnLog = TimeUnit.SECONDS.toMillis(5);
    private Map<Long, String> getLevel;
    private Map<String, Object> init;
    private Application onAppOpenAttributionNative;
    @NonNull
    private final AFc1xSDK onDeepLinkingNative;
    private boolean onInstallConversionDataLoadedNative = false;
    private String onInstallConversionFailureNative;
    private AFb1hSDK onResponseErrorNative;

    /* renamed from: com.appsflyer.internal.AFa1bSDK$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] AFInAppEventType;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.appsflyer.AppsFlyerProperties$EmailsCryptType[] r0 = com.appsflyer.AppsFlyerProperties.EmailsCryptType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                AFInAppEventType = r0
                com.appsflyer.AppsFlyerProperties$EmailsCryptType r1 = com.appsflyer.AppsFlyerProperties.EmailsCryptType.SHA256     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = AFInAppEventType     // Catch:{ NoSuchFieldError -> 0x001d }
                com.appsflyer.AppsFlyerProperties$EmailsCryptType r1 = com.appsflyer.AppsFlyerProperties.EmailsCryptType.NONE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1bSDK.AnonymousClass1.<clinit>():void");
        }
    }

    class AFa1wSDK implements Runnable {
        private final AFa1tSDK values;

        /* synthetic */ AFa1wSDK(AFa1bSDK aFa1bSDK, AFa1tSDK aFa1tSDK, byte b10) {
            this(aFa1tSDK);
        }

        public final void run() {
            AFa1bSDK.AFInAppEventType(AFa1bSDK.this, this.values);
        }

        private AFa1wSDK(AFa1tSDK aFa1tSDK) {
            this.values = aFa1tSDK;
        }
    }

    class AFa1ySDK implements AFd1vSDK {
        private AFa1ySDK() {
        }

        private boolean valueOf() {
            return AFa1bSDK.this.AFKeystoreWrapper != null;
        }

        public final void AFInAppEventType(AFd1uSDK<?> aFd1uSDK) {
            if (aFd1uSDK instanceof AFd1hSDK) {
                AFa1bSDK.this.valueOf().afErrorLog().AFInAppEventParameterName(((AFd1fSDK) aFd1uSDK).AFLogger.afInfoLog);
            }
        }

        public final void AFKeystoreWrapper(AFd1uSDK<?> aFd1uSDK, AFc1bSDK aFc1bSDK) {
            JSONObject AFKeystoreWrapper;
            AFb1pSDK AFInAppEventType;
            if (aFd1uSDK instanceof AFd1fSDK) {
                AFd1fSDK aFd1fSDK = (AFd1fSDK) aFd1uSDK;
                boolean z10 = aFd1uSDK instanceof AFd1hSDK;
                if (z10 && valueOf()) {
                    AFd1hSDK aFd1hSDK = (AFd1hSDK) aFd1uSDK;
                    boolean z11 = true;
                    if (!(aFd1hSDK.AFKeystoreWrapper == AFc1bSDK.SUCCESS || aFd1hSDK.AFInAppEventType == 1)) {
                        z11 = false;
                    }
                    if (z11) {
                        AFe1lSDK aFe1lSDK = new AFe1lSDK(aFd1hSDK, AFa1bSDK.this.valueOf().AFKeystoreWrapper());
                        AFd1xSDK AFLogger$LogLevel = AFa1bSDK.this.valueOf().AFLogger$LogLevel();
                        AFLogger$LogLevel.valueOf.execute(new Runnable(aFe1lSDK) {
                            private /* synthetic */ AFd1uSDK AFInAppEventType;

                            {
                                this.AFInAppEventType = r2;
                            }

                            /* Code decompiled incorrectly, please refer to instructions dump. */
                            public final void run() {
                                /*
                                    r6 = this;
                                    com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r0 = r0.afRDLog
                                    monitor-enter(r0)
                                    com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                                    java.util.Set<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.afErrorLog     // Catch:{ all -> 0x018f }
                                    com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                                    boolean r1 = r1.contains(r2)     // Catch:{ all -> 0x018f }
                                    if (r1 == 0) goto L_0x0026
                                    java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                                    java.lang.String r2 = "QUEUE: tried to add already running task: "
                                    r1.<init>(r2)     // Catch:{ all -> 0x018f }
                                    com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                                    r1.append(r2)     // Catch:{ all -> 0x018f }
                                    java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x018f }
                                    com.appsflyer.AFLogger.afDebugLog(r1)     // Catch:{ all -> 0x018f }
                                    monitor-exit(r0)     // Catch:{ all -> 0x018f }
                                    return
                                L_0x0026:
                                    com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.afRDLog     // Catch:{ all -> 0x018f }
                                    com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                                    boolean r1 = r1.contains(r2)     // Catch:{ all -> 0x018f }
                                    if (r1 != 0) goto L_0x017a
                                    com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.AFLogger     // Catch:{ all -> 0x018f }
                                    com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                                    boolean r1 = r1.contains(r2)     // Catch:{ all -> 0x018f }
                                    if (r1 == 0) goto L_0x0040
                                    goto L_0x017a
                                L_0x0040:
                                    com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                                    com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                                    java.util.Set<com.appsflyer.internal.AFd1tSDK> r3 = r2.values     // Catch:{ all -> 0x018f }
                                    java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x018f }
                                L_0x004a:
                                    boolean r4 = r3.hasNext()     // Catch:{ all -> 0x018f }
                                    if (r4 == 0) goto L_0x0064
                                    java.lang.Object r4 = r3.next()     // Catch:{ all -> 0x018f }
                                    com.appsflyer.internal.AFd1tSDK r4 = (com.appsflyer.internal.AFd1tSDK) r4     // Catch:{ all -> 0x018f }
                                    java.util.Set<com.appsflyer.internal.AFd1tSDK> r5 = r1.AFInAppEventParameterName     // Catch:{ all -> 0x018f }
                                    boolean r5 = r5.contains(r4)     // Catch:{ all -> 0x018f }
                                    if (r5 == 0) goto L_0x004a
                                    java.util.Set<com.appsflyer.internal.AFd1tSDK> r5 = r2.valueOf     // Catch:{ all -> 0x018f }
                                    r5.add(r4)     // Catch:{ all -> 0x018f }
                                    goto L_0x004a
                                L_0x0064:
                                    com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                                    com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                                    boolean r1 = r1.AFInAppEventType(r2)     // Catch:{ all -> 0x018f }
                                    if (r1 == 0) goto L_0x0079
                                    com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.afRDLog     // Catch:{ all -> 0x018f }
                                    com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                                    boolean r1 = r1.add(r2)     // Catch:{ all -> 0x018f }
                                    goto L_0x009d
                                L_0x0079:
                                    com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.AFLogger     // Catch:{ all -> 0x018f }
                                    com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                                    boolean r1 = r1.add(r2)     // Catch:{ all -> 0x018f }
                                    if (r1 == 0) goto L_0x009d
                                    java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                                    java.lang.String r3 = "QUEUE: new task was blocked: "
                                    r2.<init>(r3)     // Catch:{ all -> 0x018f }
                                    com.appsflyer.internal.AFd1uSDK r3 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                                    r2.append(r3)     // Catch:{ all -> 0x018f }
                                    java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x018f }
                                    com.appsflyer.AFLogger.afDebugLog(r2)     // Catch:{ all -> 0x018f }
                                    com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                                    r2.AFInAppEventParameterName()     // Catch:{ all -> 0x018f }
                                L_0x009d:
                                    if (r1 == 0) goto L_0x00b0
                                    com.appsflyer.internal.AFd1xSDK r2 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r2.afRDLog     // Catch:{ all -> 0x018f }
                                    java.util.List<com.appsflyer.internal.AFd1uSDK<?>> r2 = r2.afDebugLog     // Catch:{ all -> 0x018f }
                                    r3.addAll(r2)     // Catch:{ all -> 0x018f }
                                    com.appsflyer.internal.AFd1xSDK r2 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                                    java.util.List<com.appsflyer.internal.AFd1uSDK<?>> r2 = r2.afDebugLog     // Catch:{ all -> 0x018f }
                                    r2.clear()     // Catch:{ all -> 0x018f }
                                    goto L_0x00c3
                                L_0x00b0:
                                    java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                                    java.lang.String r3 = "QUEUE: task not added, it's already in the queue: "
                                    r2.<init>(r3)     // Catch:{ all -> 0x018f }
                                    com.appsflyer.internal.AFd1uSDK r3 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                                    r2.append(r3)     // Catch:{ all -> 0x018f }
                                    java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x018f }
                                    com.appsflyer.AFLogger.afDebugLog(r2)     // Catch:{ all -> 0x018f }
                                L_0x00c3:
                                    monitor-exit(r0)     // Catch:{ all -> 0x018f }
                                    if (r1 == 0) goto L_0x0166
                                    com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                                    java.util.Set<com.appsflyer.internal.AFd1tSDK> r0 = r0.AFInAppEventParameterName
                                    com.appsflyer.internal.AFd1uSDK r1 = r6.AFInAppEventType
                                    com.appsflyer.internal.AFd1tSDK r1 = r1.AFInAppEventParameterName
                                    r0.add(r1)
                                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                                    java.lang.String r1 = "QUEUE: new task added: "
                                    r0.<init>(r1)
                                    com.appsflyer.internal.AFd1uSDK r1 = r6.AFInAppEventType
                                    r0.append(r1)
                                    java.lang.String r0 = r0.toString()
                                    com.appsflyer.AFLogger.afDebugLog(r0)
                                    com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                                    java.util.List<com.appsflyer.internal.AFd1vSDK> r0 = r0.AFKeystoreWrapper
                                    java.util.Iterator r0 = r0.iterator()
                                L_0x00ec:
                                    boolean r1 = r0.hasNext()
                                    if (r1 == 0) goto L_0x00f9
                                    java.lang.Object r1 = r0.next()
                                    com.appsflyer.internal.AFd1vSDK r1 = (com.appsflyer.internal.AFd1vSDK) r1
                                    goto L_0x00ec
                                L_0x00f9:
                                    com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                                    java.util.concurrent.ExecutorService r1 = r0.AFInAppEventType
                                    r1.submit(r0)
                                    com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r0.afRDLog
                                    monitor-enter(r1)
                                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r2 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                                    int r2 = r2.size()     // Catch:{ all -> 0x0163 }
                                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                                    int r3 = r3.size()     // Catch:{ all -> 0x0163 }
                                    int r2 = r2 + r3
                                    int r2 = r2 + -40
                                L_0x0114:
                                    if (r2 <= 0) goto L_0x0161
                                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                                    boolean r3 = r3.isEmpty()     // Catch:{ all -> 0x0163 }
                                    r4 = 1
                                    if (r3 != 0) goto L_0x0121
                                    r3 = 1
                                    goto L_0x0122
                                L_0x0121:
                                    r3 = 0
                                L_0x0122:
                                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r5 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                                    boolean r5 = r5.isEmpty()     // Catch:{ all -> 0x0163 }
                                    r4 = r4 ^ r5
                                    if (r4 == 0) goto L_0x014f
                                    if (r3 == 0) goto L_0x014f
                                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                                    java.lang.Object r3 = r3.first()     // Catch:{ all -> 0x0163 }
                                    com.appsflyer.internal.AFd1uSDK r3 = (com.appsflyer.internal.AFd1uSDK) r3     // Catch:{ all -> 0x0163 }
                                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r4 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                                    java.lang.Object r4 = r4.first()     // Catch:{ all -> 0x0163 }
                                    com.appsflyer.internal.AFd1uSDK r4 = (com.appsflyer.internal.AFd1uSDK) r4     // Catch:{ all -> 0x0163 }
                                    int r3 = r3.compareTo((com.appsflyer.internal.AFd1uSDK<?>) r4)     // Catch:{ all -> 0x0163 }
                                    if (r3 <= 0) goto L_0x0149
                                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                                    r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                                    goto L_0x015e
                                L_0x0149:
                                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                                    r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                                    goto L_0x015e
                                L_0x014f:
                                    if (r4 == 0) goto L_0x0157
                                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                                    r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                                    goto L_0x015e
                                L_0x0157:
                                    if (r3 == 0) goto L_0x015e
                                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                                    r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                                L_0x015e:
                                    int r2 = r2 + -1
                                    goto L_0x0114
                                L_0x0161:
                                    monitor-exit(r1)     // Catch:{ all -> 0x0163 }
                                    return
                                L_0x0163:
                                    r0 = move-exception
                                    monitor-exit(r1)
                                    throw r0
                                L_0x0166:
                                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                                    java.lang.String r1 = "QUEUE: tried to add already pending task: "
                                    r0.<init>(r1)
                                    com.appsflyer.internal.AFd1uSDK r1 = r6.AFInAppEventType
                                    r0.append(r1)
                                    java.lang.String r0 = r0.toString()
                                    com.appsflyer.AFLogger.afWarnLog(r0)
                                    return
                                L_0x017a:
                                    java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                                    java.lang.String r2 = "QUEUE: tried to add already scheduled task: "
                                    r1.<init>(r2)     // Catch:{ all -> 0x018f }
                                    com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                                    r1.append(r2)     // Catch:{ all -> 0x018f }
                                    java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x018f }
                                    com.appsflyer.AFLogger.afDebugLog(r1)     // Catch:{ all -> 0x018f }
                                    monitor-exit(r0)     // Catch:{ all -> 0x018f }
                                    return
                                L_0x018f:
                                    r1 = move-exception
                                    monitor-exit(r0)
                                    throw r1
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1xSDK.AnonymousClass4.run():void");
                            }
                        });
                    }
                }
                if (aFc1bSDK == AFc1bSDK.SUCCESS) {
                    AFa1bSDK aFa1bSDK = AFa1bSDK.this;
                    aFa1bSDK.AFKeystoreWrapper((Context) AFa1bSDK.AFKeystoreWrapper(aFa1bSDK)).values("sentSuccessfully", mpsrvConstants.PYRC2LTrue);
                    if (!(aFd1uSDK instanceof AFd1bSDK) && (AFInAppEventType = new AFe1sSDK(AFa1bSDK.AFKeystoreWrapper(AFa1bSDK.this)).AFInAppEventType()) != null && AFInAppEventType.AFInAppEventParameterName()) {
                        String str = AFInAppEventType.AFInAppEventType;
                        AFLogger.afDebugLog("Resending Uninstall token to AF servers: ".concat(String.valueOf(str)));
                        AFe1sSDK.AFKeystoreWrapper(str);
                    }
                    AFc1dSDK<Result> aFc1dSDK = aFd1fSDK.afDebugLog;
                    if (!(aFc1dSDK == null || (AFKeystoreWrapper = AFb1uSDK.AFKeystoreWrapper((String) aFc1dSDK.getBody())) == null)) {
                        AFa1bSDK.valueOf(AFa1bSDK.this, AFKeystoreWrapper.optBoolean("send_background", false));
                    }
                    if (z10) {
                        AFa1bSDK.values(AFa1bSDK.this, System.currentTimeMillis());
                    }
                }
            } else if ((aFd1uSDK instanceof AFe1lSDK) && aFc1bSDK != AFc1bSDK.SUCCESS) {
                AFe1nSDK aFe1nSDK = new AFe1nSDK(AFa1bSDK.this.valueOf());
                AFd1xSDK AFLogger$LogLevel2 = AFa1bSDK.this.valueOf().AFLogger$LogLevel();
                AFLogger$LogLevel2.valueOf.execute(new Runnable(aFe1nSDK) {
                    private /* synthetic */ AFd1uSDK AFInAppEventType;

                    {
                        this.AFInAppEventType = r2;
                    }

                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public final void run() {
                        /*
                            r6 = this;
                            com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                            java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r0 = r0.afRDLog
                            monitor-enter(r0)
                            com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                            java.util.Set<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.afErrorLog     // Catch:{ all -> 0x018f }
                            com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                            boolean r1 = r1.contains(r2)     // Catch:{ all -> 0x018f }
                            if (r1 == 0) goto L_0x0026
                            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                            java.lang.String r2 = "QUEUE: tried to add already running task: "
                            r1.<init>(r2)     // Catch:{ all -> 0x018f }
                            com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                            r1.append(r2)     // Catch:{ all -> 0x018f }
                            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x018f }
                            com.appsflyer.AFLogger.afDebugLog(r1)     // Catch:{ all -> 0x018f }
                            monitor-exit(r0)     // Catch:{ all -> 0x018f }
                            return
                        L_0x0026:
                            com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                            java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.afRDLog     // Catch:{ all -> 0x018f }
                            com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                            boolean r1 = r1.contains(r2)     // Catch:{ all -> 0x018f }
                            if (r1 != 0) goto L_0x017a
                            com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                            java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.AFLogger     // Catch:{ all -> 0x018f }
                            com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                            boolean r1 = r1.contains(r2)     // Catch:{ all -> 0x018f }
                            if (r1 == 0) goto L_0x0040
                            goto L_0x017a
                        L_0x0040:
                            com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                            com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                            java.util.Set<com.appsflyer.internal.AFd1tSDK> r3 = r2.values     // Catch:{ all -> 0x018f }
                            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x018f }
                        L_0x004a:
                            boolean r4 = r3.hasNext()     // Catch:{ all -> 0x018f }
                            if (r4 == 0) goto L_0x0064
                            java.lang.Object r4 = r3.next()     // Catch:{ all -> 0x018f }
                            com.appsflyer.internal.AFd1tSDK r4 = (com.appsflyer.internal.AFd1tSDK) r4     // Catch:{ all -> 0x018f }
                            java.util.Set<com.appsflyer.internal.AFd1tSDK> r5 = r1.AFInAppEventParameterName     // Catch:{ all -> 0x018f }
                            boolean r5 = r5.contains(r4)     // Catch:{ all -> 0x018f }
                            if (r5 == 0) goto L_0x004a
                            java.util.Set<com.appsflyer.internal.AFd1tSDK> r5 = r2.valueOf     // Catch:{ all -> 0x018f }
                            r5.add(r4)     // Catch:{ all -> 0x018f }
                            goto L_0x004a
                        L_0x0064:
                            com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                            com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                            boolean r1 = r1.AFInAppEventType(r2)     // Catch:{ all -> 0x018f }
                            if (r1 == 0) goto L_0x0079
                            com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                            java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.afRDLog     // Catch:{ all -> 0x018f }
                            com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                            boolean r1 = r1.add(r2)     // Catch:{ all -> 0x018f }
                            goto L_0x009d
                        L_0x0079:
                            com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                            java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.AFLogger     // Catch:{ all -> 0x018f }
                            com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                            boolean r1 = r1.add(r2)     // Catch:{ all -> 0x018f }
                            if (r1 == 0) goto L_0x009d
                            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                            java.lang.String r3 = "QUEUE: new task was blocked: "
                            r2.<init>(r3)     // Catch:{ all -> 0x018f }
                            com.appsflyer.internal.AFd1uSDK r3 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                            r2.append(r3)     // Catch:{ all -> 0x018f }
                            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x018f }
                            com.appsflyer.AFLogger.afDebugLog(r2)     // Catch:{ all -> 0x018f }
                            com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                            r2.AFInAppEventParameterName()     // Catch:{ all -> 0x018f }
                        L_0x009d:
                            if (r1 == 0) goto L_0x00b0
                            com.appsflyer.internal.AFd1xSDK r2 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                            java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r2.afRDLog     // Catch:{ all -> 0x018f }
                            java.util.List<com.appsflyer.internal.AFd1uSDK<?>> r2 = r2.afDebugLog     // Catch:{ all -> 0x018f }
                            r3.addAll(r2)     // Catch:{ all -> 0x018f }
                            com.appsflyer.internal.AFd1xSDK r2 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                            java.util.List<com.appsflyer.internal.AFd1uSDK<?>> r2 = r2.afDebugLog     // Catch:{ all -> 0x018f }
                            r2.clear()     // Catch:{ all -> 0x018f }
                            goto L_0x00c3
                        L_0x00b0:
                            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                            java.lang.String r3 = "QUEUE: task not added, it's already in the queue: "
                            r2.<init>(r3)     // Catch:{ all -> 0x018f }
                            com.appsflyer.internal.AFd1uSDK r3 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                            r2.append(r3)     // Catch:{ all -> 0x018f }
                            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x018f }
                            com.appsflyer.AFLogger.afDebugLog(r2)     // Catch:{ all -> 0x018f }
                        L_0x00c3:
                            monitor-exit(r0)     // Catch:{ all -> 0x018f }
                            if (r1 == 0) goto L_0x0166
                            com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                            java.util.Set<com.appsflyer.internal.AFd1tSDK> r0 = r0.AFInAppEventParameterName
                            com.appsflyer.internal.AFd1uSDK r1 = r6.AFInAppEventType
                            com.appsflyer.internal.AFd1tSDK r1 = r1.AFInAppEventParameterName
                            r0.add(r1)
                            java.lang.StringBuilder r0 = new java.lang.StringBuilder
                            java.lang.String r1 = "QUEUE: new task added: "
                            r0.<init>(r1)
                            com.appsflyer.internal.AFd1uSDK r1 = r6.AFInAppEventType
                            r0.append(r1)
                            java.lang.String r0 = r0.toString()
                            com.appsflyer.AFLogger.afDebugLog(r0)
                            com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                            java.util.List<com.appsflyer.internal.AFd1vSDK> r0 = r0.AFKeystoreWrapper
                            java.util.Iterator r0 = r0.iterator()
                        L_0x00ec:
                            boolean r1 = r0.hasNext()
                            if (r1 == 0) goto L_0x00f9
                            java.lang.Object r1 = r0.next()
                            com.appsflyer.internal.AFd1vSDK r1 = (com.appsflyer.internal.AFd1vSDK) r1
                            goto L_0x00ec
                        L_0x00f9:
                            com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                            java.util.concurrent.ExecutorService r1 = r0.AFInAppEventType
                            r1.submit(r0)
                            com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                            java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r0.afRDLog
                            monitor-enter(r1)
                            java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r2 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                            int r2 = r2.size()     // Catch:{ all -> 0x0163 }
                            java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                            int r3 = r3.size()     // Catch:{ all -> 0x0163 }
                            int r2 = r2 + r3
                            int r2 = r2 + -40
                        L_0x0114:
                            if (r2 <= 0) goto L_0x0161
                            java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                            boolean r3 = r3.isEmpty()     // Catch:{ all -> 0x0163 }
                            r4 = 1
                            if (r3 != 0) goto L_0x0121
                            r3 = 1
                            goto L_0x0122
                        L_0x0121:
                            r3 = 0
                        L_0x0122:
                            java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r5 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                            boolean r5 = r5.isEmpty()     // Catch:{ all -> 0x0163 }
                            r4 = r4 ^ r5
                            if (r4 == 0) goto L_0x014f
                            if (r3 == 0) goto L_0x014f
                            java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                            java.lang.Object r3 = r3.first()     // Catch:{ all -> 0x0163 }
                            com.appsflyer.internal.AFd1uSDK r3 = (com.appsflyer.internal.AFd1uSDK) r3     // Catch:{ all -> 0x0163 }
                            java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r4 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                            java.lang.Object r4 = r4.first()     // Catch:{ all -> 0x0163 }
                            com.appsflyer.internal.AFd1uSDK r4 = (com.appsflyer.internal.AFd1uSDK) r4     // Catch:{ all -> 0x0163 }
                            int r3 = r3.compareTo((com.appsflyer.internal.AFd1uSDK<?>) r4)     // Catch:{ all -> 0x0163 }
                            if (r3 <= 0) goto L_0x0149
                            java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                            r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                            goto L_0x015e
                        L_0x0149:
                            java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                            r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                            goto L_0x015e
                        L_0x014f:
                            if (r4 == 0) goto L_0x0157
                            java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                            r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                            goto L_0x015e
                        L_0x0157:
                            if (r3 == 0) goto L_0x015e
                            java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                            r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                        L_0x015e:
                            int r2 = r2 + -1
                            goto L_0x0114
                        L_0x0161:
                            monitor-exit(r1)     // Catch:{ all -> 0x0163 }
                            return
                        L_0x0163:
                            r0 = move-exception
                            monitor-exit(r1)
                            throw r0
                        L_0x0166:
                            java.lang.StringBuilder r0 = new java.lang.StringBuilder
                            java.lang.String r1 = "QUEUE: tried to add already pending task: "
                            r0.<init>(r1)
                            com.appsflyer.internal.AFd1uSDK r1 = r6.AFInAppEventType
                            r0.append(r1)
                            java.lang.String r0 = r0.toString()
                            com.appsflyer.AFLogger.afWarnLog(r0)
                            return
                        L_0x017a:
                            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                            java.lang.String r2 = "QUEUE: tried to add already scheduled task: "
                            r1.<init>(r2)     // Catch:{ all -> 0x018f }
                            com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                            r1.append(r2)     // Catch:{ all -> 0x018f }
                            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x018f }
                            com.appsflyer.AFLogger.afDebugLog(r1)     // Catch:{ all -> 0x018f }
                            monitor-exit(r0)     // Catch:{ all -> 0x018f }
                            return
                        L_0x018f:
                            r1 = move-exception
                            monitor-exit(r0)
                            throw r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1xSDK.AnonymousClass4.run():void");
                    }
                });
            }
        }

        public final void valueOf(AFd1uSDK<?> aFd1uSDK) {
        }

        /* synthetic */ AFa1ySDK(AFa1bSDK aFa1bSDK, byte b10) {
            this();
        }
    }

    static {
        boolean z10;
        AFInAppEventParameterName();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("6.12");
        sb2.append("/androidevent?buildnumber=6.12.3&app_id=");
        values = sb2.toString();
        int i10 = onAppOpenAttribution + 81;
        onConversionDataFail = i10 % 128;
        if (i10 % 2 != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            throw null;
        }
    }

    @VisibleForTesting
    public AFa1bSDK() {
        AFVersionDeclaration.init();
        this.onDeepLinkingNative = new AFc1xSDK();
        AFd1xSDK AFLogger$LogLevel2 = valueOf().AFLogger$LogLevel();
        AFLogger$LogLevel2.AFKeystoreWrapper.add(new AFa1ySDK(this, (byte) 0));
    }

    static void AFInAppEventParameterName() {
        onResponseNative = true;
        onConversionDataSuccess = new char[]{389, 394, 387, 408, 397, 401, 393, 407, 404};
        onDeepLinking = true;
        onAttributionFailureNative = 292;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void AFInAppEventParameterName(AFd1dSDK aFd1dSDK) {
        if (aFd1dSDK == AFd1dSDK.SUCCESS) {
            int i10 = onConversionDataFail + 67;
            onAppOpenAttribution = i10 % 128;
            if ((i10 % 2 == 0 ? '$' : '7') == '7') {
                valueOf().onResponseErrorNative().AFKeystoreWrapper();
            } else {
                valueOf().onResponseErrorNative().AFKeystoreWrapper();
                throw null;
            }
        }
        int i11 = onAppOpenAttribution + 103;
        onConversionDataFail = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 75 / 0;
        }
    }

    static /* synthetic */ void AFInAppEventType(AFa1bSDK aFa1bSDK, AFa1tSDK aFa1tSDK) {
        int i10 = onAppOpenAttribution + 87;
        onConversionDataFail = i10 % 128;
        boolean z10 = i10 % 2 == 0;
        aFa1bSDK.valueOf(aFa1tSDK);
        if (z10) {
            int i11 = onConversionDataFail + 87;
            onAppOpenAttribution = i11 % 128;
            int i12 = i11 % 2;
            return;
        }
        throw null;
    }

    static /* synthetic */ Application AFKeystoreWrapper(AFa1bSDK aFa1bSDK) {
        int i10 = onConversionDataFail;
        int i11 = i10 + 5;
        onAppOpenAttribution = i11 % 128;
        boolean z10 = i11 % 2 != 0;
        Application application = aFa1bSDK.onAppOpenAttributionNative;
        if (z10) {
            int i12 = i10 + 105;
            onAppOpenAttribution = i12 % 128;
            int i13 = i12 % 2;
            return application;
        }
        throw null;
    }

    private static void AFLogger(Context context) {
        int i10 = onConversionDataFail + 31;
        onAppOpenAttribution = i10 % 128;
        if (i10 % 2 == 0) {
            try {
                if ((context.getPackageManager().getPackageInfo(context.getPackageName(), 1).applicationInfo.flags & 32768) == 0) {
                    return;
                }
            } catch (Exception e10) {
                AFLogger.afErrorLogForExcManagerOnly("checkBackupRules Exception", e10);
                AFLogger.afRDLog("checkBackupRules Exception: ".concat(String.valueOf(e10)));
                return;
            }
        } else if ((context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.flags & 32768) == 0) {
            return;
        }
        if (!(context.getResources().getIdentifier("appsflyer_backup_rules", "xml", context.getPackageName()) != 0)) {
            AFLogger.AFKeystoreWrapper("'allowBackup' is set to true; appsflyer_backup_rules.xml not detected.\nAppsFlyer shared preferences should be excluded from auto backup by adding: <exclude domain=\"sharedpref\" path=\"appsflyer-data\"/> to the Application's <full-backup-content> rules");
            int i11 = onAppOpenAttribution + 39;
            onConversionDataFail = i11 % 128;
            int i12 = i11 % 2;
            return;
        }
        int i13 = onAppOpenAttribution + 41;
        onConversionDataFail = i13 % 128;
        if ((i13 % 2 != 0 ? (char) 5 : 13) != 5) {
            AFLogger.afInfoLog("appsflyer_backup_rules.xml detected, using AppsFlyer defined backup rules for AppsFlyer SDK data", true);
        } else {
            AFLogger.afInfoLog("appsflyer_backup_rules.xml detected, using AppsFlyer defined backup rules for AppsFlyer SDK data", false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void AFLogger$LogLevel() {
        char c10;
        boolean z10;
        try {
            AFe1iSDK aFe1iSDK = new AFe1iSDK();
            if (valueOf((AFa1tSDK) aFe1iSDK, AFKeystoreWrapper((Context) this.onAppOpenAttributionNative))) {
                int i10 = onConversionDataFail + 11;
                onAppOpenAttribution = i10 % 128;
                if (i10 % 2 == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    valueOf((AFa1tSDK) aFe1iSDK);
                } else {
                    valueOf((AFa1tSDK) aFe1iSDK);
                    throw null;
                }
            }
            int i11 = onConversionDataFail + 115;
            onAppOpenAttribution = i11 % 128;
            if (i11 % 2 == 0) {
                c10 = '%';
            } else {
                c10 = ';';
            }
            if (c10 == '%') {
                throw null;
            }
        } catch (Throwable th2) {
            AFLogger.afErrorLog(th2.getMessage(), th2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void AFVersionDeclaration() {
        char c10;
        int i10 = onAppOpenAttribution + 1;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        values(valueOf().values(), new g(this), 0, TimeUnit.MILLISECONDS);
        int i12 = onAppOpenAttribution + 57;
        onConversionDataFail = i12 % 128;
        if (i12 % 2 != 0) {
            c10 = 30;
        } else {
            c10 = '=';
        }
        if (c10 != '=') {
            int i13 = 22 / 0;
        }
    }

    private void afDebugLog() {
        AFf1iSDK AFVersionDeclaration2 = valueOf().AFVersionDeclaration();
        AFf1lSDK afInfoLog2 = afInfoLog();
        Runnable AFKeystoreWrapper2 = AFKeystoreWrapper(afInfoLog2);
        AFVersionDeclaration2.valueOf(afInfoLog2);
        AFVersionDeclaration2.valueOf(new AFf1gSDK(AFKeystoreWrapper2));
        AFVersionDeclaration2.valueOf(new AFf1oSDK(AFKeystoreWrapper2, valueOf()));
        AFVersionDeclaration2.valueOf(new AFf1kSDK(AFKeystoreWrapper2, valueOf()));
        if (!(afErrorLog())) {
            int i10 = onAppOpenAttribution + 5;
            onConversionDataFail = i10 % 128;
            if (i10 % 2 == 0) {
                AFVersionDeclaration2.AFInAppEventParameterName(this.onAppOpenAttributionNative, AFKeystoreWrapper2, valueOf());
            } else {
                AFVersionDeclaration2.AFInAppEventParameterName(this.onAppOpenAttributionNative, AFKeystoreWrapper2, valueOf());
                throw null;
            }
        }
        AFf1jSDK[] AFKeystoreWrapper3 = AFVersionDeclaration2.AFKeystoreWrapper();
        int length = AFKeystoreWrapper3.length;
        int i11 = 0;
        while (true) {
            if (i11 < length) {
                int i12 = onAppOpenAttribution + 37;
                onConversionDataFail = i12 % 128;
                int i13 = i12 % 2;
                AFKeystoreWrapper3[i11].valueOf(this.onAppOpenAttributionNative);
                i11++;
            } else {
                int i14 = onConversionDataFail + 107;
                onAppOpenAttribution = i14 % 128;
                int i15 = i14 % 2;
                return;
            }
        }
    }

    @VisibleForTesting
    private boolean afErrorLog() {
        int i10 = onConversionDataFail + 63;
        onAppOpenAttribution = i10 % 128;
        int i11 = i10 % 2;
        boolean AFInAppEventType2 = valueOf().AFInAppEventParameterName().AFInAppEventType("AF_PREINSTALL_DISABLED");
        int i12 = onAppOpenAttribution + 41;
        onConversionDataFail = i12 % 128;
        if ((i12 % 2 != 0 ? (char) 0 : 14) != 0) {
            return AFInAppEventType2;
        }
        throw null;
    }

    private void afErrorLogForExcManagerOnly() {
        boolean z10;
        int i10 = onConversionDataFail + 89;
        onAppOpenAttribution = i10 % 128;
        if (i10 % 2 == 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            AFd1nSDK.afRDLog();
            throw null;
        } else if (!AFd1nSDK.afRDLog()) {
            AFc1ySDK valueOf2 = valueOf();
            AFd1xSDK AFLogger$LogLevel2 = valueOf2.AFLogger$LogLevel();
            AFLogger$LogLevel2.valueOf.execute(new Runnable(new AFd1nSDK(valueOf2)) {
                private /* synthetic */ AFd1uSDK AFInAppEventType;

                {
                    this.AFInAppEventType = r2;
                }

                /* Code decompiled incorrectly, please refer to instructions dump. */
                public final void run() {
                    /*
                        r6 = this;
                        com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r0 = r0.afRDLog
                        monitor-enter(r0)
                        com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        java.util.Set<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.afErrorLog     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        boolean r1 = r1.contains(r2)     // Catch:{ all -> 0x018f }
                        if (r1 == 0) goto L_0x0026
                        java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                        java.lang.String r2 = "QUEUE: tried to add already running task: "
                        r1.<init>(r2)     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        r1.append(r2)     // Catch:{ all -> 0x018f }
                        java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x018f }
                        com.appsflyer.AFLogger.afDebugLog(r1)     // Catch:{ all -> 0x018f }
                        monitor-exit(r0)     // Catch:{ all -> 0x018f }
                        return
                    L_0x0026:
                        com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.afRDLog     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        boolean r1 = r1.contains(r2)     // Catch:{ all -> 0x018f }
                        if (r1 != 0) goto L_0x017a
                        com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.AFLogger     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        boolean r1 = r1.contains(r2)     // Catch:{ all -> 0x018f }
                        if (r1 == 0) goto L_0x0040
                        goto L_0x017a
                    L_0x0040:
                        com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        java.util.Set<com.appsflyer.internal.AFd1tSDK> r3 = r2.values     // Catch:{ all -> 0x018f }
                        java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x018f }
                    L_0x004a:
                        boolean r4 = r3.hasNext()     // Catch:{ all -> 0x018f }
                        if (r4 == 0) goto L_0x0064
                        java.lang.Object r4 = r3.next()     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1tSDK r4 = (com.appsflyer.internal.AFd1tSDK) r4     // Catch:{ all -> 0x018f }
                        java.util.Set<com.appsflyer.internal.AFd1tSDK> r5 = r1.AFInAppEventParameterName     // Catch:{ all -> 0x018f }
                        boolean r5 = r5.contains(r4)     // Catch:{ all -> 0x018f }
                        if (r5 == 0) goto L_0x004a
                        java.util.Set<com.appsflyer.internal.AFd1tSDK> r5 = r2.valueOf     // Catch:{ all -> 0x018f }
                        r5.add(r4)     // Catch:{ all -> 0x018f }
                        goto L_0x004a
                    L_0x0064:
                        com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        boolean r1 = r1.AFInAppEventType(r2)     // Catch:{ all -> 0x018f }
                        if (r1 == 0) goto L_0x0079
                        com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.afRDLog     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        boolean r1 = r1.add(r2)     // Catch:{ all -> 0x018f }
                        goto L_0x009d
                    L_0x0079:
                        com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.AFLogger     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        boolean r1 = r1.add(r2)     // Catch:{ all -> 0x018f }
                        if (r1 == 0) goto L_0x009d
                        java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                        java.lang.String r3 = "QUEUE: new task was blocked: "
                        r2.<init>(r3)     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r3 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        r2.append(r3)     // Catch:{ all -> 0x018f }
                        java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x018f }
                        com.appsflyer.AFLogger.afDebugLog(r2)     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        r2.AFInAppEventParameterName()     // Catch:{ all -> 0x018f }
                    L_0x009d:
                        if (r1 == 0) goto L_0x00b0
                        com.appsflyer.internal.AFd1xSDK r2 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r2.afRDLog     // Catch:{ all -> 0x018f }
                        java.util.List<com.appsflyer.internal.AFd1uSDK<?>> r2 = r2.afDebugLog     // Catch:{ all -> 0x018f }
                        r3.addAll(r2)     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1xSDK r2 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        java.util.List<com.appsflyer.internal.AFd1uSDK<?>> r2 = r2.afDebugLog     // Catch:{ all -> 0x018f }
                        r2.clear()     // Catch:{ all -> 0x018f }
                        goto L_0x00c3
                    L_0x00b0:
                        java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                        java.lang.String r3 = "QUEUE: task not added, it's already in the queue: "
                        r2.<init>(r3)     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r3 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        r2.append(r3)     // Catch:{ all -> 0x018f }
                        java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x018f }
                        com.appsflyer.AFLogger.afDebugLog(r2)     // Catch:{ all -> 0x018f }
                    L_0x00c3:
                        monitor-exit(r0)     // Catch:{ all -> 0x018f }
                        if (r1 == 0) goto L_0x0166
                        com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                        java.util.Set<com.appsflyer.internal.AFd1tSDK> r0 = r0.AFInAppEventParameterName
                        com.appsflyer.internal.AFd1uSDK r1 = r6.AFInAppEventType
                        com.appsflyer.internal.AFd1tSDK r1 = r1.AFInAppEventParameterName
                        r0.add(r1)
                        java.lang.StringBuilder r0 = new java.lang.StringBuilder
                        java.lang.String r1 = "QUEUE: new task added: "
                        r0.<init>(r1)
                        com.appsflyer.internal.AFd1uSDK r1 = r6.AFInAppEventType
                        r0.append(r1)
                        java.lang.String r0 = r0.toString()
                        com.appsflyer.AFLogger.afDebugLog(r0)
                        com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                        java.util.List<com.appsflyer.internal.AFd1vSDK> r0 = r0.AFKeystoreWrapper
                        java.util.Iterator r0 = r0.iterator()
                    L_0x00ec:
                        boolean r1 = r0.hasNext()
                        if (r1 == 0) goto L_0x00f9
                        java.lang.Object r1 = r0.next()
                        com.appsflyer.internal.AFd1vSDK r1 = (com.appsflyer.internal.AFd1vSDK) r1
                        goto L_0x00ec
                    L_0x00f9:
                        com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                        java.util.concurrent.ExecutorService r1 = r0.AFInAppEventType
                        r1.submit(r0)
                        com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r0.afRDLog
                        monitor-enter(r1)
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r2 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                        int r2 = r2.size()     // Catch:{ all -> 0x0163 }
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                        int r3 = r3.size()     // Catch:{ all -> 0x0163 }
                        int r2 = r2 + r3
                        int r2 = r2 + -40
                    L_0x0114:
                        if (r2 <= 0) goto L_0x0161
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                        boolean r3 = r3.isEmpty()     // Catch:{ all -> 0x0163 }
                        r4 = 1
                        if (r3 != 0) goto L_0x0121
                        r3 = 1
                        goto L_0x0122
                    L_0x0121:
                        r3 = 0
                    L_0x0122:
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r5 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                        boolean r5 = r5.isEmpty()     // Catch:{ all -> 0x0163 }
                        r4 = r4 ^ r5
                        if (r4 == 0) goto L_0x014f
                        if (r3 == 0) goto L_0x014f
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                        java.lang.Object r3 = r3.first()     // Catch:{ all -> 0x0163 }
                        com.appsflyer.internal.AFd1uSDK r3 = (com.appsflyer.internal.AFd1uSDK) r3     // Catch:{ all -> 0x0163 }
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r4 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                        java.lang.Object r4 = r4.first()     // Catch:{ all -> 0x0163 }
                        com.appsflyer.internal.AFd1uSDK r4 = (com.appsflyer.internal.AFd1uSDK) r4     // Catch:{ all -> 0x0163 }
                        int r3 = r3.compareTo((com.appsflyer.internal.AFd1uSDK<?>) r4)     // Catch:{ all -> 0x0163 }
                        if (r3 <= 0) goto L_0x0149
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                        r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                        goto L_0x015e
                    L_0x0149:
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                        r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                        goto L_0x015e
                    L_0x014f:
                        if (r4 == 0) goto L_0x0157
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                        r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                        goto L_0x015e
                    L_0x0157:
                        if (r3 == 0) goto L_0x015e
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                        r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                    L_0x015e:
                        int r2 = r2 + -1
                        goto L_0x0114
                    L_0x0161:
                        monitor-exit(r1)     // Catch:{ all -> 0x0163 }
                        return
                    L_0x0163:
                        r0 = move-exception
                        monitor-exit(r1)
                        throw r0
                    L_0x0166:
                        java.lang.StringBuilder r0 = new java.lang.StringBuilder
                        java.lang.String r1 = "QUEUE: tried to add already pending task: "
                        r0.<init>(r1)
                        com.appsflyer.internal.AFd1uSDK r1 = r6.AFInAppEventType
                        r0.append(r1)
                        java.lang.String r0 = r0.toString()
                        com.appsflyer.AFLogger.afWarnLog(r0)
                        return
                    L_0x017a:
                        java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                        java.lang.String r2 = "QUEUE: tried to add already scheduled task: "
                        r1.<init>(r2)     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        r1.append(r2)     // Catch:{ all -> 0x018f }
                        java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x018f }
                        com.appsflyer.AFLogger.afDebugLog(r1)     // Catch:{ all -> 0x018f }
                        monitor-exit(r0)     // Catch:{ all -> 0x018f }
                        return
                    L_0x018f:
                        r1 = move-exception
                        monitor-exit(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1xSDK.AnonymousClass4.run():void");
                }
            });
            int i11 = onConversionDataFail + 99;
            onAppOpenAttribution = i11 % 128;
            int i12 = i11 % 2;
        }
    }

    private AFf1lSDK afInfoLog() {
        AFf1lSDK aFf1lSDK = new AFf1lSDK(new e(this), valueOf().AFInAppEventType());
        int i10 = onAppOpenAttribution + 29;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        return aFf1lSDK;
    }

    private boolean afRDLog() {
        boolean z10;
        char c10;
        if (this.AFLogger > 0) {
            long currentTimeMillis = System.currentTimeMillis() - this.AFLogger;
            Locale locale = Locale.US;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss.SSS Z", locale);
            String valueOf2 = valueOf(simpleDateFormat, this.AFLogger);
            String valueOf3 = valueOf(simpleDateFormat, this.afInfoLog);
            if (currentTimeMillis < this.afWarnLog && !isStopped()) {
                int i10 = onAppOpenAttribution + 11;
                onConversionDataFail = i10 % 128;
                int i11 = i10 % 2;
                AFLogger.afInfoLog(String.format(locale, "Last Launch attempt: %s;\nLast successful Launch event: %s;\nThis launch is blocked: %s ms < %s ms", new Object[]{valueOf2, valueOf3, Long.valueOf(currentTimeMillis), Long.valueOf(this.afWarnLog)}));
                int i12 = onConversionDataFail + 97;
                onAppOpenAttribution = i12 % 128;
                if (i12 % 2 != 0) {
                    return true;
                }
                throw null;
            } else if (!isStopped()) {
                int i13 = onConversionDataFail + 121;
                onAppOpenAttribution = i13 % 128;
                int i14 = i13 % 2;
                AFLogger.afInfoLog(String.format(locale, "Last Launch attempt: %s;\nLast successful Launch event: %s;\nSending launch (+%s ms)", new Object[]{valueOf2, valueOf3, Long.valueOf(currentTimeMillis)}));
            }
        } else {
            if (!isStopped()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                int i15 = onAppOpenAttribution + 93;
                onConversionDataFail = i15 % 128;
                if (i15 % 2 != 0) {
                    c10 = 18;
                } else {
                    c10 = 'F';
                }
                AFLogger.afInfoLog("Sending first launch for this session!");
                if (c10 == 18) {
                    throw null;
                }
            }
        }
        return false;
    }

    @NonNull
    private AFf1jSDK[] getLevel() {
        int i10 = onAppOpenAttribution + 51;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        AFf1jSDK[] AFKeystoreWrapper2 = valueOf().AFVersionDeclaration().AFKeystoreWrapper();
        int i12 = onAppOpenAttribution + 85;
        onConversionDataFail = i12 % 128;
        if (!(i12 % 2 != 0)) {
            return AFKeystoreWrapper2;
        }
        int i13 = 20 / 0;
        return AFKeystoreWrapper2;
    }

    static /* synthetic */ Map valueOf(AFa1bSDK aFa1bSDK) {
        int i10 = onConversionDataFail + 17;
        int i11 = i10 % 128;
        onAppOpenAttribution = i11;
        boolean z10 = i10 % 2 != 0;
        Map<String, Object> map = aFa1bSDK.init;
        if (z10) {
            int i12 = i11 + 83;
            onConversionDataFail = i12 % 128;
            if ((i12 % 2 != 0 ? ':' : 8) != ':') {
                return map;
            }
            throw null;
        }
        throw null;
    }

    static /* synthetic */ long values(AFa1bSDK aFa1bSDK, long j10) {
        char c10 = 29;
        int i10 = onConversionDataFail + 29;
        int i11 = i10 % 128;
        onAppOpenAttribution = i11;
        if (i10 % 2 != 0) {
            c10 = 'V';
        }
        aFa1bSDK.afInfoLog = j10;
        if (c10 == 'V') {
            int i12 = i11 + 27;
            onConversionDataFail = i12 % 128;
            int i13 = i12 % 2;
            return j10;
        }
        throw null;
    }

    public final void addPushNotificationDeepLinkPath(String... strArr) {
        boolean z10;
        char c10;
        int i10 = onAppOpenAttribution + 43;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        List asList = Arrays.asList(strArr);
        List<List<String>> list = valueOf().onInstallConversionDataLoadedNative().AFKeystoreWrapper;
        if (!list.contains(asList)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            int i12 = onAppOpenAttribution + 97;
            onConversionDataFail = i12 % 128;
            if (i12 % 2 != 0) {
                c10 = '(';
            } else {
                c10 = 13;
            }
            list.add(asList);
            if (c10 == '(') {
                throw null;
            }
        }
    }

    public final void anonymizeUser(boolean z10) {
        int i10 = onAppOpenAttribution + 17;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("anonymizeUser", String.valueOf(z10));
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, z10);
        int i12 = onAppOpenAttribution + 57;
        onConversionDataFail = i12 % 128;
        int i13 = i12 % 2;
    }

    public final void appendParametersToDeepLinkingURL(String str, Map<String, String> map) {
        char c10;
        char c11;
        int i10 = onConversionDataFail + 123;
        onAppOpenAttribution = i10 % 128;
        if (i10 % 2 == 0) {
            c10 = 8;
        } else {
            c10 = 'A';
        }
        if (c10 == 'A') {
            AFb1sSDK onInstallConversionDataLoadedNative2 = valueOf().onInstallConversionDataLoadedNative();
            onInstallConversionDataLoadedNative2.AFInAppEventParameterName = str;
            onInstallConversionDataLoadedNative2.AFInAppEventType = map;
            int i11 = onConversionDataFail + 29;
            onAppOpenAttribution = i11 % 128;
            if (i11 % 2 == 0) {
                c11 = 10;
            } else {
                c11 = 'X';
            }
            if (c11 == 10) {
                int i12 = 7 / 0;
                return;
            }
            return;
        }
        AFb1sSDK onInstallConversionDataLoadedNative3 = valueOf().onInstallConversionDataLoadedNative();
        onInstallConversionDataLoadedNative3.AFInAppEventParameterName = str;
        onInstallConversionDataLoadedNative3.AFInAppEventType = map;
        throw null;
    }

    public final void enableFacebookDeferredApplinks(boolean z10) {
        int i10 = onAppOpenAttribution;
        int i11 = i10 + 23;
        onConversionDataFail = i11 % 128;
        int i12 = i11 % 2;
        this.onInstallConversionDataLoadedNative = z10;
        int i13 = i10 + 31;
        onConversionDataFail = i13 % 128;
        if ((i13 % 2 != 0 ? 18 : 'M') != 'M') {
            throw null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0050, code lost:
        AFInAppEventType(r5);
        r5 = valueOf().AFInAppEventParameterName();
        r5 = com.appsflyer.internal.AFa1aSDK.valueOf(r5.values, r5.valueOf);
        r0 = onConversionDataFail + 93;
        onAppOpenAttribution = r0 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006d, code lost:
        if ((r0 % 2) != 0) goto L_0x0075;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        r0 = 91 / 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0072, code lost:
        return r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0075, code lost:
        return r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0025, code lost:
        if (r5 == null) goto L_0x0037;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0035, code lost:
        if (r5 == null) goto L_0x0037;
     */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getAppsFlyerUID(@androidx.annotation.NonNull android.content.Context r5) {
        /*
            r4 = this;
            int r0 = onConversionDataFail
            int r0 = r0 + 119
            int r1 = r0 % 128
            onAppOpenAttribution = r1
            int r0 = r0 % 2
            r1 = 16
            if (r0 != 0) goto L_0x0011
            r0 = 51
            goto L_0x0013
        L_0x0011:
            r0 = 16
        L_0x0013:
            java.lang.String r2 = "getAppsFlyerUID"
            r3 = 0
            if (r0 == r1) goto L_0x0028
            com.appsflyer.internal.AFc1ySDK r0 = r4.valueOf()
            com.appsflyer.internal.AFb1ySDK r0 = r0.afErrorLogForExcManagerOnly()
            java.lang.String[] r1 = new java.lang.String[r3]
            r0.AFInAppEventParameterName((java.lang.String) r2, (java.lang.String[]) r1)
            if (r5 != 0) goto L_0x0050
            goto L_0x0037
        L_0x0028:
            com.appsflyer.internal.AFc1ySDK r0 = r4.valueOf()
            com.appsflyer.internal.AFb1ySDK r0 = r0.afErrorLogForExcManagerOnly()
            java.lang.String[] r1 = new java.lang.String[r3]
            r0.AFInAppEventParameterName((java.lang.String) r2, (java.lang.String[]) r1)
            if (r5 != 0) goto L_0x0050
        L_0x0037:
            int r5 = onAppOpenAttribution
            int r5 = r5 + 123
            int r0 = r5 % 128
            onConversionDataFail = r0
            int r5 = r5 % 2
            r0 = 1
            if (r5 == 0) goto L_0x0046
            r5 = 1
            goto L_0x0047
        L_0x0046:
            r5 = 0
        L_0x0047:
            r1 = 0
            if (r5 == r0) goto L_0x004b
            return r1
        L_0x004b:
            r5 = 7
            int r5 = r5 / r3
            return r1
        L_0x004e:
            r5 = move-exception
            throw r5
        L_0x0050:
            r4.AFInAppEventType((android.content.Context) r5)
            com.appsflyer.internal.AFc1ySDK r5 = r4.valueOf()
            com.appsflyer.internal.AFb1gSDK r5 = r5.AFInAppEventParameterName()
            com.appsflyer.internal.AFc1zSDK r0 = r5.values
            com.appsflyer.internal.AFb1fSDK r5 = r5.valueOf
            java.lang.String r5 = com.appsflyer.internal.AFa1aSDK.valueOf(r0, r5)
            int r0 = onConversionDataFail
            int r0 = r0 + 93
            int r1 = r0 % 128
            onAppOpenAttribution = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0075
            r0 = 91
            int r0 = r0 / r3
            return r5
        L_0x0073:
            r5 = move-exception
            throw r5
        L_0x0075:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1bSDK.getAppsFlyerUID(android.content.Context):java.lang.String");
    }

    public final String getAttributionId(Context context) {
        try {
            String values2 = new AFa1dSDK(context, valueOf()).values();
            int i10 = onAppOpenAttribution + 103;
            onConversionDataFail = i10 % 128;
            int i11 = i10 % 2;
            return values2;
        } catch (Throwable th2) {
            AFLogger.afErrorLog("Could not collect facebook attribution id. ", th2);
            return null;
        }
    }

    public final String getHostName() {
        int i10 = onAppOpenAttribution + 117;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        String valueOf2 = valueOf().onAppOpenAttributionNative().valueOf();
        int i12 = onConversionDataFail + 27;
        onAppOpenAttribution = i12 % 128;
        int i13 = i12 % 2;
        return valueOf2;
    }

    public final String getHostPrefix() {
        int i10 = onConversionDataFail + 117;
        onAppOpenAttribution = i10 % 128;
        int i11 = i10 % 2;
        String AFInAppEventType2 = valueOf().onAppOpenAttributionNative().AFInAppEventType();
        int i12 = onAppOpenAttribution + 45;
        onConversionDataFail = i12 % 128;
        int i13 = i12 % 2;
        return AFInAppEventType2;
    }

    public final String getOutOfStore(Context context) {
        char c10;
        char c11;
        String string = AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.AF_STORE_FROM_API);
        if (string != null) {
            c10 = 'c';
        } else {
            c10 = Matrix.MATRIX_TYPE_RANDOM_LT;
        }
        if (c10 != 'L') {
            int i10 = onConversionDataFail + 89;
            onAppOpenAttribution = i10 % 128;
            int i11 = i10 % 2;
            return string;
        }
        String AFKeystoreWrapper2 = AFKeystoreWrapper(context, "AF_STORE");
        if (AFKeystoreWrapper2 != null) {
            c11 = 8;
        } else {
            c11 = 19;
        }
        if (c11 != 8) {
            AFLogger.afInfoLog("No out-of-store value set");
            return null;
        }
        int i12 = onAppOpenAttribution + 3;
        onConversionDataFail = i12 % 128;
        int i13 = i12 % 2;
        return AFKeystoreWrapper2;
    }

    public final String getSdkVersion() {
        char c10;
        AFc1ySDK valueOf2;
        int i10 = onAppOpenAttribution + 41;
        onConversionDataFail = i10 % 128;
        if (i10 % 2 != 0) {
            c10 = ']';
        } else {
            c10 = 'T';
        }
        if (c10 != ']') {
            valueOf2 = valueOf();
            valueOf2.afErrorLogForExcManagerOnly().AFInAppEventParameterName("getSdkVersion", new String[0]);
        } else {
            valueOf2 = valueOf();
            valueOf2.afErrorLogForExcManagerOnly().AFInAppEventParameterName("getSdkVersion", new String[0]);
        }
        valueOf2.AFInAppEventParameterName();
        return AFb1gSDK.valueOf();
    }

    public final AppsFlyerLib init(@NonNull String str, AppsFlyerConversionListener appsFlyerConversionListener, @NonNull Context context) {
        boolean z10;
        boolean z11;
        String str2;
        boolean z12;
        boolean z13;
        if (this.afErrorLogForExcManagerOnly) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            this.afErrorLogForExcManagerOnly = true;
            valueOf().getLevel().values = str;
            AFc1sSDK.AFInAppEventParameterName(str);
            if (context != null) {
                this.onAppOpenAttributionNative = (Application) context.getApplicationContext();
                AFInAppEventType(context);
                valueOf().afErrorLog().values = System.currentTimeMillis();
                valueOf().onResponseErrorNative().AFInAppEventParameterName();
                valueOf().afInfoLog().valueOf((AFe1zSDK) new d(this));
                afDebugLog();
                AFe1pSDK level = this.onDeepLinkingNative.getLevel();
                AFb1gSDK AFInAppEventParameterName2 = valueOf().AFInAppEventParameterName();
                level.AFKeystoreWrapper = System.currentTimeMillis();
                AFe1ySDK aFe1ySDK = level.AFInAppEventParameterName;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(AFa1aSDK.valueOf(AFInAppEventParameterName2.values, AFInAppEventParameterName2.valueOf));
                sb2.append(level.AFKeystoreWrapper);
                byte[] AFKeystoreWrapper2 = AFc1rSDK.AFKeystoreWrapper(sb2.toString());
                long j10 = -1;
                if (AFKeystoreWrapper2 != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    if (AFKeystoreWrapper2.length > 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z13) {
                        if (AFKeystoreWrapper2.length > 8) {
                            AFKeystoreWrapper2 = Arrays.copyOfRange(AFKeystoreWrapper2, 0, 8);
                        }
                        ByteBuffer allocate = ByteBuffer.allocate(8);
                        allocate.put(AFKeystoreWrapper2);
                        allocate.flip();
                        j10 = allocate.getLong();
                        int i10 = onConversionDataFail + 87;
                        onAppOpenAttribution = i10 % 128;
                        int i11 = i10 % 2;
                    }
                }
                level.AFInAppEventType = aFe1ySDK.values(j10, level.valueOf.values, level);
            } else {
                AFLogger.afWarnLog("context is null, Google Install Referrer will be not initialized");
            }
            AFb1ySDK afErrorLogForExcManagerOnly2 = valueOf().afErrorLogForExcManagerOnly();
            String[] strArr = new String[2];
            strArr[0] = str;
            if (appsFlyerConversionListener == null) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (!z11) {
                str2 = "null";
            } else {
                str2 = "conversionDataListener";
            }
            strArr[1] = str2;
            afErrorLogForExcManagerOnly2.AFInAppEventParameterName("init", strArr);
            AFLogger.AFInAppEventType(String.format("Initializing AppsFlyer SDK: (v%s.%s)", new Object[]{"6.12.3", valueOf}));
            this.AFKeystoreWrapper = appsFlyerConversionListener;
            return this;
        }
        int i12 = onConversionDataFail + 85;
        onAppOpenAttribution = i12 % 128;
        int i13 = i12 % 2;
        return this;
    }

    public final boolean isPreInstalledApp(Context context) {
        char c10;
        char c11;
        try {
            if ((context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).flags & 1) != 0) {
                c11 = '.';
            } else {
                c11 = 'W';
            }
            if (c11 == '.') {
                int i10 = onConversionDataFail + 125;
                onAppOpenAttribution = i10 % 128;
                int i11 = i10 % 2;
                return true;
            }
        } catch (PackageManager.NameNotFoundException e10) {
            AFLogger.afErrorLog("Could not check if app is pre installed", e10);
        }
        int i12 = onConversionDataFail + 3;
        onAppOpenAttribution = i12 % 128;
        if (i12 % 2 == 0) {
            c10 = '4';
        } else {
            c10 = 'B';
        }
        if (c10 == 'B') {
            return false;
        }
        int i13 = 2 / 0;
        return false;
    }

    @Deprecated
    public final boolean isStopped() {
        boolean z10;
        int i10 = onConversionDataFail + 73;
        onAppOpenAttribution = i10 % 128;
        if (!(i10 % 2 == 0)) {
            z10 = valueOf().getLevel().AFKeystoreWrapper();
        } else {
            z10 = valueOf().getLevel().AFKeystoreWrapper();
            int i11 = 91 / 0;
        }
        int i12 = onAppOpenAttribution + 117;
        onConversionDataFail = i12 % 128;
        int i13 = i12 % 2;
        return z10;
    }

    public final void logEvent(Context context, String str, Map<String, Object> map) {
        int i10 = onAppOpenAttribution + 75;
        onConversionDataFail = i10 % 128;
        boolean z10 = false;
        boolean z11 = i10 % 2 == 0;
        logEvent(context, str, map, (AppsFlyerRequestListener) null);
        if (z11) {
            int i11 = onAppOpenAttribution + 49;
            onConversionDataFail = i11 % 128;
            if (i11 % 2 != 0) {
                z10 = true;
            }
            if (z10) {
                throw null;
            }
            return;
        }
        throw null;
    }

    public final void logLocation(Context context, double d10, double d11) {
        valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("logLocation", String.valueOf(d10), String.valueOf(d11));
        HashMap hashMap = new HashMap();
        hashMap.put(AFInAppEventParameterName.LONGITUDE, Double.toString(d11));
        hashMap.put(AFInAppEventParameterName.LATITUDE, Double.toString(d10));
        AFInAppEventType(context, AFInAppEventType.LOCATION_COORDINATES, (Map<String, Object>) hashMap);
        int i10 = onAppOpenAttribution + 77;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
    }

    public final void logSession(Context context) {
        int i10 = onAppOpenAttribution + 65;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        boolean z10 = false;
        valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("logSession", new String[0]);
        valueOf().afErrorLogForExcManagerOnly().valueOf();
        values(context, AFe1fSDK.logSession);
        AFInAppEventType(context, (String) null, (Map<String, Object>) null);
        int i12 = onConversionDataFail + 81;
        onAppOpenAttribution = i12 % 128;
        if (i12 % 2 != 0) {
            z10 = true;
        }
        if (!z10) {
            throw null;
        }
    }

    public final void onPause(Context context) {
        int i10 = onAppOpenAttribution + 125;
        onConversionDataFail = i10 % 128;
        if (!(i10 % 2 != 0)) {
            valueOf().onAttributionFailureNative().AFKeystoreWrapper(context);
            return;
        }
        valueOf().onAttributionFailureNative().AFKeystoreWrapper(context);
        int i11 = 99 / 0;
    }

    @Deprecated
    public final void performOnAppAttribution(@NonNull Context context, @NonNull URI uri) {
        char c10;
        if (uri != null) {
            c10 = '8';
        } else {
            c10 = '[';
        }
        if (c10 != '[') {
            int i10 = onConversionDataFail + 35;
            onAppOpenAttribution = i10 % 128;
            int i11 = i10 % 2;
            if (!uri.toString().isEmpty()) {
                if (context == null) {
                    AFb1sSDK onInstallConversionDataLoadedNative2 = valueOf().onInstallConversionDataLoadedNative();
                    StringBuilder sb2 = new StringBuilder("Context is \"");
                    sb2.append(context);
                    sb2.append("\"");
                    onInstallConversionDataLoadedNative2.valueOf(sb2.toString(), DeepLinkResult.Error.NETWORK);
                    return;
                }
                valueOf().onInstallConversionDataLoadedNative().AFInAppEventType(context, new HashMap(), Uri.parse(uri.toString()));
                return;
            }
        }
        AFb1sSDK onInstallConversionDataLoadedNative3 = valueOf().onInstallConversionDataLoadedNative();
        StringBuilder sb3 = new StringBuilder("Link is \"");
        sb3.append(uri);
        sb3.append("\"");
        onInstallConversionDataLoadedNative3.valueOf(sb3.toString(), DeepLinkResult.Error.NETWORK);
        int i12 = onAppOpenAttribution + 119;
        onConversionDataFail = i12 % 128;
        int i13 = i12 % 2;
    }

    public final void performOnDeepLinking(@NonNull Intent intent, @NonNull Context context) {
        char c10;
        boolean z10;
        if (intent == null) {
            c10 = 'Q';
        } else {
            c10 = '5';
        }
        if (c10 != '5') {
            int i10 = onAppOpenAttribution + 121;
            onConversionDataFail = i10 % 128;
            int i11 = i10 % 2;
            valueOf().onInstallConversionDataLoadedNative().valueOf("performOnDeepLinking was called with null intent", DeepLinkResult.Error.DEVELOPER_ERROR);
            return;
        }
        if (context == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            int i12 = onConversionDataFail + 79;
            onAppOpenAttribution = i12 % 128;
            int i13 = i12 % 2;
            valueOf().onInstallConversionDataLoadedNative().valueOf("performOnDeepLinking was called with null context", DeepLinkResult.Error.DEVELOPER_ERROR);
            return;
        }
        Context applicationContext = context.getApplicationContext();
        AFInAppEventType(applicationContext);
        valueOf().AFInAppEventType().execute(new f(this, applicationContext, intent));
    }

    public final void registerConversionListener(Context context, AppsFlyerConversionListener appsFlyerConversionListener) {
        boolean z10;
        int i10 = onConversionDataFail + 25;
        onAppOpenAttribution = i10 % 128;
        int i11 = i10 % 2;
        valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("registerConversionListener", new String[0]);
        values(appsFlyerConversionListener);
        int i12 = onAppOpenAttribution + 87;
        onConversionDataFail = i12 % 128;
        if (i12 % 2 != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            int i13 = 37 / 0;
        }
    }

    public final void registerValidatorListener(Context context, AppsFlyerInAppPurchaseValidatorListener appsFlyerInAppPurchaseValidatorListener) {
        char c10;
        int i10 = onConversionDataFail + 5;
        onAppOpenAttribution = i10 % 128;
        int i11 = i10 % 2;
        valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("registerValidatorListener", new String[0]);
        AFLogger.afDebugLog("registerValidatorListener called");
        if (appsFlyerInAppPurchaseValidatorListener == null) {
            c10 = 'Y';
        } else {
            c10 = 20;
        }
        if (c10 != 20) {
            int i12 = onAppOpenAttribution + 19;
            onConversionDataFail = i12 % 128;
            int i13 = i12 % 2;
            AFLogger.afDebugLog("registerValidatorListener null listener");
            return;
        }
        AFInAppEventParameterName = appsFlyerInAppPurchaseValidatorListener;
    }

    public final void sendAdImpression(Context context, Map<String, Object> map) {
        int values2 = values(AFKeystoreWrapper(context));
        HashMap hashMap = new HashMap();
        hashMap.put("ad_network", map);
        hashMap.put("adimpression_counter", Integer.valueOf(values2));
        AFInAppEventParameterName(context, hashMap, new AFe1gSDK());
        int i10 = onConversionDataFail + 51;
        onAppOpenAttribution = i10 % 128;
        int i11 = i10 % 2;
    }

    public final void sendAdRevenue(Context context, Map<String, Object> map) {
        boolean z10;
        int AFInAppEventParameterName2 = AFInAppEventParameterName(AFKeystoreWrapper(context));
        HashMap hashMap = new HashMap();
        hashMap.put("ad_network", map);
        hashMap.put("adrevenue_counter", Integer.valueOf(AFInAppEventParameterName2));
        AFInAppEventParameterName(context, hashMap, new AFe1jSDK());
        int i10 = onConversionDataFail + 75;
        onAppOpenAttribution = i10 % 128;
        if (i10 % 2 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            int i11 = 43 / 0;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x002c, code lost:
        if (r4.AFInAppEventType(r5, r6, r0) != false) goto L_0x0044;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0042, code lost:
        if (r4.AFInAppEventType(r5, r6, "purchases") != false) goto L_0x0044;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void sendInAppPurchaseData(android.content.Context r4, java.util.Map<java.lang.String, java.lang.Object> r5, com.appsflyer.PurchaseHandler.PurchaseValidationCallback r6) {
        /*
            r3 = this;
            int r0 = onAppOpenAttribution
            int r0 = r0 + 67
            int r1 = r0 % 128
            onConversionDataFail = r1
            int r0 = r0 % 2
            r1 = 89
            if (r0 == 0) goto L_0x0011
            r0 = 29
            goto L_0x0013
        L_0x0011:
            r0 = 89
        L_0x0013:
            java.lang.String r2 = "purchases"
            if (r0 == r1) goto L_0x002f
            r3.AFInAppEventType((android.content.Context) r4)
            com.appsflyer.internal.AFc1ySDK r4 = r3.valueOf()
            com.appsflyer.PurchaseHandler r4 = r4.afDebugLog()
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 1
            r0[r1] = r2
            boolean r0 = r4.AFInAppEventType(r5, r6, r0)
            if (r0 == 0) goto L_0x0057
            goto L_0x0044
        L_0x002f:
            r3.AFInAppEventType((android.content.Context) r4)
            com.appsflyer.internal.AFc1ySDK r4 = r3.valueOf()
            com.appsflyer.PurchaseHandler r4 = r4.afDebugLog()
            java.lang.String[] r0 = new java.lang.String[]{r2}
            boolean r0 = r4.AFInAppEventType(r5, r6, r0)
            if (r0 == 0) goto L_0x0057
        L_0x0044:
            com.appsflyer.internal.AFd1kSDK r0 = new com.appsflyer.internal.AFd1kSDK
            com.appsflyer.internal.AFc1ySDK r1 = r4.AFInAppEventParameterName
            r0.<init>(r5, r6, r1)
            com.appsflyer.internal.AFd1xSDK r4 = r4.valueOf
            java.util.concurrent.Executor r5 = r4.valueOf
            com.appsflyer.internal.AFd1xSDK$4 r6 = new com.appsflyer.internal.AFd1xSDK$4
            r6.<init>(r0)
            r5.execute(r6)
        L_0x0057:
            int r4 = onAppOpenAttribution
            int r4 = r4 + 109
            int r5 = r4 % 128
            onConversionDataFail = r5
            int r4 = r4 % 2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1bSDK.sendInAppPurchaseData(android.content.Context, java.util.Map, com.appsflyer.PurchaseHandler$PurchaseValidationCallback):void");
    }

    public final void sendPurchaseData(Context context, Map<String, Object> map, PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback) {
        int i10 = onConversionDataFail + 123;
        onAppOpenAttribution = i10 % 128;
        int i11 = i10 % 2;
        AFInAppEventType(context);
        PurchaseHandler afDebugLog2 = valueOf().afDebugLog();
        if (afDebugLog2.AFInAppEventType(map, purchaseValidationCallback, "subscriptions")) {
            AFd1rSDK aFd1rSDK = new AFd1rSDK(map, purchaseValidationCallback, afDebugLog2.AFInAppEventParameterName);
            AFd1xSDK aFd1xSDK = afDebugLog2.valueOf;
            aFd1xSDK.valueOf.execute(new Runnable(aFd1rSDK) {
                private /* synthetic */ AFd1uSDK AFInAppEventType;

                {
                    this.AFInAppEventType = r2;
                }

                /* Code decompiled incorrectly, please refer to instructions dump. */
                public final void run() {
                    /*
                        r6 = this;
                        com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r0 = r0.afRDLog
                        monitor-enter(r0)
                        com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        java.util.Set<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.afErrorLog     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        boolean r1 = r1.contains(r2)     // Catch:{ all -> 0x018f }
                        if (r1 == 0) goto L_0x0026
                        java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                        java.lang.String r2 = "QUEUE: tried to add already running task: "
                        r1.<init>(r2)     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        r1.append(r2)     // Catch:{ all -> 0x018f }
                        java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x018f }
                        com.appsflyer.AFLogger.afDebugLog(r1)     // Catch:{ all -> 0x018f }
                        monitor-exit(r0)     // Catch:{ all -> 0x018f }
                        return
                    L_0x0026:
                        com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.afRDLog     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        boolean r1 = r1.contains(r2)     // Catch:{ all -> 0x018f }
                        if (r1 != 0) goto L_0x017a
                        com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.AFLogger     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        boolean r1 = r1.contains(r2)     // Catch:{ all -> 0x018f }
                        if (r1 == 0) goto L_0x0040
                        goto L_0x017a
                    L_0x0040:
                        com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        java.util.Set<com.appsflyer.internal.AFd1tSDK> r3 = r2.values     // Catch:{ all -> 0x018f }
                        java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x018f }
                    L_0x004a:
                        boolean r4 = r3.hasNext()     // Catch:{ all -> 0x018f }
                        if (r4 == 0) goto L_0x0064
                        java.lang.Object r4 = r3.next()     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1tSDK r4 = (com.appsflyer.internal.AFd1tSDK) r4     // Catch:{ all -> 0x018f }
                        java.util.Set<com.appsflyer.internal.AFd1tSDK> r5 = r1.AFInAppEventParameterName     // Catch:{ all -> 0x018f }
                        boolean r5 = r5.contains(r4)     // Catch:{ all -> 0x018f }
                        if (r5 == 0) goto L_0x004a
                        java.util.Set<com.appsflyer.internal.AFd1tSDK> r5 = r2.valueOf     // Catch:{ all -> 0x018f }
                        r5.add(r4)     // Catch:{ all -> 0x018f }
                        goto L_0x004a
                    L_0x0064:
                        com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        boolean r1 = r1.AFInAppEventType(r2)     // Catch:{ all -> 0x018f }
                        if (r1 == 0) goto L_0x0079
                        com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.afRDLog     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        boolean r1 = r1.add(r2)     // Catch:{ all -> 0x018f }
                        goto L_0x009d
                    L_0x0079:
                        com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.AFLogger     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        boolean r1 = r1.add(r2)     // Catch:{ all -> 0x018f }
                        if (r1 == 0) goto L_0x009d
                        java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                        java.lang.String r3 = "QUEUE: new task was blocked: "
                        r2.<init>(r3)     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r3 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        r2.append(r3)     // Catch:{ all -> 0x018f }
                        java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x018f }
                        com.appsflyer.AFLogger.afDebugLog(r2)     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        r2.AFInAppEventParameterName()     // Catch:{ all -> 0x018f }
                    L_0x009d:
                        if (r1 == 0) goto L_0x00b0
                        com.appsflyer.internal.AFd1xSDK r2 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r2.afRDLog     // Catch:{ all -> 0x018f }
                        java.util.List<com.appsflyer.internal.AFd1uSDK<?>> r2 = r2.afDebugLog     // Catch:{ all -> 0x018f }
                        r3.addAll(r2)     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1xSDK r2 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        java.util.List<com.appsflyer.internal.AFd1uSDK<?>> r2 = r2.afDebugLog     // Catch:{ all -> 0x018f }
                        r2.clear()     // Catch:{ all -> 0x018f }
                        goto L_0x00c3
                    L_0x00b0:
                        java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                        java.lang.String r3 = "QUEUE: task not added, it's already in the queue: "
                        r2.<init>(r3)     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r3 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        r2.append(r3)     // Catch:{ all -> 0x018f }
                        java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x018f }
                        com.appsflyer.AFLogger.afDebugLog(r2)     // Catch:{ all -> 0x018f }
                    L_0x00c3:
                        monitor-exit(r0)     // Catch:{ all -> 0x018f }
                        if (r1 == 0) goto L_0x0166
                        com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                        java.util.Set<com.appsflyer.internal.AFd1tSDK> r0 = r0.AFInAppEventParameterName
                        com.appsflyer.internal.AFd1uSDK r1 = r6.AFInAppEventType
                        com.appsflyer.internal.AFd1tSDK r1 = r1.AFInAppEventParameterName
                        r0.add(r1)
                        java.lang.StringBuilder r0 = new java.lang.StringBuilder
                        java.lang.String r1 = "QUEUE: new task added: "
                        r0.<init>(r1)
                        com.appsflyer.internal.AFd1uSDK r1 = r6.AFInAppEventType
                        r0.append(r1)
                        java.lang.String r0 = r0.toString()
                        com.appsflyer.AFLogger.afDebugLog(r0)
                        com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                        java.util.List<com.appsflyer.internal.AFd1vSDK> r0 = r0.AFKeystoreWrapper
                        java.util.Iterator r0 = r0.iterator()
                    L_0x00ec:
                        boolean r1 = r0.hasNext()
                        if (r1 == 0) goto L_0x00f9
                        java.lang.Object r1 = r0.next()
                        com.appsflyer.internal.AFd1vSDK r1 = (com.appsflyer.internal.AFd1vSDK) r1
                        goto L_0x00ec
                    L_0x00f9:
                        com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                        java.util.concurrent.ExecutorService r1 = r0.AFInAppEventType
                        r1.submit(r0)
                        com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r0.afRDLog
                        monitor-enter(r1)
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r2 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                        int r2 = r2.size()     // Catch:{ all -> 0x0163 }
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                        int r3 = r3.size()     // Catch:{ all -> 0x0163 }
                        int r2 = r2 + r3
                        int r2 = r2 + -40
                    L_0x0114:
                        if (r2 <= 0) goto L_0x0161
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                        boolean r3 = r3.isEmpty()     // Catch:{ all -> 0x0163 }
                        r4 = 1
                        if (r3 != 0) goto L_0x0121
                        r3 = 1
                        goto L_0x0122
                    L_0x0121:
                        r3 = 0
                    L_0x0122:
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r5 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                        boolean r5 = r5.isEmpty()     // Catch:{ all -> 0x0163 }
                        r4 = r4 ^ r5
                        if (r4 == 0) goto L_0x014f
                        if (r3 == 0) goto L_0x014f
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                        java.lang.Object r3 = r3.first()     // Catch:{ all -> 0x0163 }
                        com.appsflyer.internal.AFd1uSDK r3 = (com.appsflyer.internal.AFd1uSDK) r3     // Catch:{ all -> 0x0163 }
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r4 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                        java.lang.Object r4 = r4.first()     // Catch:{ all -> 0x0163 }
                        com.appsflyer.internal.AFd1uSDK r4 = (com.appsflyer.internal.AFd1uSDK) r4     // Catch:{ all -> 0x0163 }
                        int r3 = r3.compareTo((com.appsflyer.internal.AFd1uSDK<?>) r4)     // Catch:{ all -> 0x0163 }
                        if (r3 <= 0) goto L_0x0149
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                        r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                        goto L_0x015e
                    L_0x0149:
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                        r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                        goto L_0x015e
                    L_0x014f:
                        if (r4 == 0) goto L_0x0157
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                        r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                        goto L_0x015e
                    L_0x0157:
                        if (r3 == 0) goto L_0x015e
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                        r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                    L_0x015e:
                        int r2 = r2 + -1
                        goto L_0x0114
                    L_0x0161:
                        monitor-exit(r1)     // Catch:{ all -> 0x0163 }
                        return
                    L_0x0163:
                        r0 = move-exception
                        monitor-exit(r1)
                        throw r0
                    L_0x0166:
                        java.lang.StringBuilder r0 = new java.lang.StringBuilder
                        java.lang.String r1 = "QUEUE: tried to add already pending task: "
                        r0.<init>(r1)
                        com.appsflyer.internal.AFd1uSDK r1 = r6.AFInAppEventType
                        r0.append(r1)
                        java.lang.String r0 = r0.toString()
                        com.appsflyer.AFLogger.afWarnLog(r0)
                        return
                    L_0x017a:
                        java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                        java.lang.String r2 = "QUEUE: tried to add already scheduled task: "
                        r1.<init>(r2)     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        r1.append(r2)     // Catch:{ all -> 0x018f }
                        java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x018f }
                        com.appsflyer.AFLogger.afDebugLog(r1)     // Catch:{ all -> 0x018f }
                        monitor-exit(r0)     // Catch:{ all -> 0x018f }
                        return
                    L_0x018f:
                        r1 = move-exception
                        monitor-exit(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1xSDK.AnonymousClass4.run():void");
                }
            });
            int i12 = onConversionDataFail + 79;
            onAppOpenAttribution = i12 % 128;
            int i13 = i12 % 2;
        }
        int i14 = onConversionDataFail + 109;
        onAppOpenAttribution = i14 % 128;
        int i15 = i14 % 2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:54:0x018e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void sendPushNotificationData(@androidx.annotation.Nullable android.app.Activity r17) {
        /*
            r16 = this;
            r1 = r16
            java.lang.String r0 = "c"
            java.lang.String r2 = "pid"
            int r3 = onConversionDataFail
            int r3 = r3 + 89
            int r4 = r3 % 128
            onAppOpenAttribution = r4
            r4 = 2
            int r3 = r3 % r4
            if (r3 == 0) goto L_0x01ba
            java.lang.String r3 = "sendPushNotificationData"
            r6 = 0
            r7 = 1
            if (r17 == 0) goto L_0x004a
            android.content.Intent r8 = r17.getIntent()
            if (r8 == 0) goto L_0x004a
            com.appsflyer.internal.AFc1ySDK r8 = r16.valueOf()
            com.appsflyer.internal.AFb1ySDK r8 = r8.afErrorLogForExcManagerOnly()
            java.lang.String[] r9 = new java.lang.String[r4]
            java.lang.String r10 = r17.getLocalClassName()
            r9[r6] = r10
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r10 = "activity_intent_"
            r6.<init>(r10)
            android.content.Intent r10 = r17.getIntent()
            java.lang.String r10 = r10.toString()
            r6.append(r10)
            java.lang.String r6 = r6.toString()
            r9[r7] = r6
            r8.AFInAppEventParameterName((java.lang.String) r3, (java.lang.String[]) r9)
            goto L_0x007a
        L_0x004a:
            if (r17 == 0) goto L_0x004e
            r8 = 0
            goto L_0x004f
        L_0x004e:
            r8 = 1
        L_0x004f:
            if (r8 == 0) goto L_0x0063
            com.appsflyer.internal.AFc1ySDK r6 = r16.valueOf()
            com.appsflyer.internal.AFb1ySDK r6 = r6.afErrorLogForExcManagerOnly()
            java.lang.String r7 = "activity_null"
            java.lang.String[] r7 = new java.lang.String[]{r7}
            r6.AFInAppEventParameterName((java.lang.String) r3, (java.lang.String[]) r7)
            goto L_0x007a
        L_0x0063:
            com.appsflyer.internal.AFc1ySDK r8 = r16.valueOf()
            com.appsflyer.internal.AFb1ySDK r8 = r8.afErrorLogForExcManagerOnly()
            java.lang.String[] r9 = new java.lang.String[r4]
            java.lang.String r10 = r17.getLocalClassName()
            r9[r6] = r10
            java.lang.String r6 = "activity_intent_null"
            r9[r7] = r6
            r8.AFInAppEventParameterName((java.lang.String) r3, (java.lang.String[]) r9)
        L_0x007a:
            java.lang.String r3 = AFInAppEventType((android.app.Activity) r17)
            r1.AFVersionDeclaration = r3
            r6 = 62
            if (r3 == 0) goto L_0x0087
            r3 = 62
            goto L_0x0089
        L_0x0087:
            r3 = 73
        L_0x0089:
            if (r3 == r6) goto L_0x008d
            goto L_0x01b9
        L_0x008d:
            int r3 = onConversionDataFail
            int r3 = r3 + 35
            int r6 = r3 % 128
            onAppOpenAttribution = r6
            int r3 = r3 % r4
            long r6 = java.lang.System.currentTimeMillis()
            java.util.Map<java.lang.Long, java.lang.String> r3 = r1.getLevel
            java.lang.String r8 = ")"
            if (r3 != 0) goto L_0x00af
            java.lang.String r0 = "pushes: initializing pushes history.."
            com.appsflyer.AFLogger.afInfoLog(r0)
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.getLevel = r0
            r11 = r6
            goto L_0x017b
        L_0x00af:
            com.appsflyer.AppsFlyerProperties r3 = com.appsflyer.AppsFlyerProperties.getInstance()     // Catch:{ all -> 0x0160 }
            java.lang.String r9 = "pushPayloadMaxAging"
            r10 = 1800000(0x1b7740, double:8.89318E-318)
            long r9 = r3.getLong(r9, r10)     // Catch:{ all -> 0x0160 }
            java.util.Map<java.lang.Long, java.lang.String> r3 = r1.getLevel     // Catch:{ all -> 0x0160 }
            java.util.Set r3 = r3.keySet()     // Catch:{ all -> 0x0160 }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x0160 }
            r11 = r6
        L_0x00c7:
            boolean r13 = r3.hasNext()     // Catch:{ all -> 0x015e }
            if (r13 == 0) goto L_0x017b
            java.lang.Object r13 = r3.next()     // Catch:{ all -> 0x015e }
            java.lang.Long r13 = (java.lang.Long) r13     // Catch:{ all -> 0x015e }
            org.json.JSONObject r14 = new org.json.JSONObject     // Catch:{ all -> 0x015e }
            java.lang.String r15 = r1.AFVersionDeclaration     // Catch:{ all -> 0x015e }
            r14.<init>(r15)     // Catch:{ all -> 0x015e }
            org.json.JSONObject r15 = new org.json.JSONObject     // Catch:{ all -> 0x015e }
            java.util.Map<java.lang.Long, java.lang.String> r4 = r1.getLevel     // Catch:{ all -> 0x015e }
            java.lang.Object r4 = r4.get(r13)     // Catch:{ all -> 0x015e }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x015e }
            r15.<init>(r4)     // Catch:{ all -> 0x015e }
            java.lang.Object r4 = r14.opt(r2)     // Catch:{ all -> 0x015e }
            java.lang.Object r5 = r15.opt(r2)     // Catch:{ all -> 0x015e }
            boolean r4 = r4.equals(r5)     // Catch:{ all -> 0x015e }
            if (r4 == 0) goto L_0x0123
            java.lang.Object r4 = r14.opt(r0)     // Catch:{ all -> 0x015e }
            java.lang.Object r5 = r15.opt(r0)     // Catch:{ all -> 0x015e }
            boolean r4 = r4.equals(r5)     // Catch:{ all -> 0x015e }
            if (r4 == 0) goto L_0x0123
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x015e }
            java.lang.String r2 = "PushNotificationMeasurement: A previous payload with same PID and campaign was already acknowledged! (old: "
            r0.<init>(r2)     // Catch:{ all -> 0x015e }
            r0.append(r15)     // Catch:{ all -> 0x015e }
            java.lang.String r2 = ", new: "
            r0.append(r2)     // Catch:{ all -> 0x015e }
            r0.append(r14)     // Catch:{ all -> 0x015e }
            r0.append(r8)     // Catch:{ all -> 0x015e }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x015e }
            com.appsflyer.AFLogger.afInfoLog(r0)     // Catch:{ all -> 0x015e }
            r0 = 0
            r1.AFVersionDeclaration = r0     // Catch:{ all -> 0x015e }
            return
        L_0x0123:
            long r4 = r13.longValue()     // Catch:{ all -> 0x015e }
            long r4 = r6 - r4
            r14 = 45
            int r15 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r15 <= 0) goto L_0x0132
            r4 = 74
            goto L_0x0134
        L_0x0132:
            r4 = 45
        L_0x0134:
            if (r4 == r14) goto L_0x014f
            int r4 = onConversionDataFail
            int r4 = r4 + 21
            int r5 = r4 % 128
            onAppOpenAttribution = r5
            r5 = 2
            int r4 = r4 % r5
            java.util.Map<java.lang.Long, java.lang.String> r4 = r1.getLevel     // Catch:{ all -> 0x015e }
            r4.remove(r13)     // Catch:{ all -> 0x015e }
            int r4 = onAppOpenAttribution
            int r4 = r4 + 117
            int r5 = r4 % 128
            onConversionDataFail = r5
            r5 = 2
            int r4 = r4 % r5
        L_0x014f:
            long r4 = r13.longValue()     // Catch:{ all -> 0x015e }
            int r14 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r14 > 0) goto L_0x015b
            long r11 = r13.longValue()     // Catch:{ all -> 0x015e }
        L_0x015b:
            r4 = 2
            goto L_0x00c7
        L_0x015e:
            r0 = move-exception
            goto L_0x0162
        L_0x0160:
            r0 = move-exception
            r11 = r6
        L_0x0162:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Error while handling push notification measurement: "
            r2.<init>(r3)
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.appsflyer.AFLogger.afErrorLog(r2, r0)
        L_0x017b:
            com.appsflyer.AppsFlyerProperties r0 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r2 = "pushPayloadHistorySize"
            r3 = 2
            int r0 = r0.getInt(r2, r3)
            java.util.Map<java.lang.Long, java.lang.String> r2 = r1.getLevel
            int r2 = r2.size()
            if (r2 != r0) goto L_0x01ab
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "pushes: removing oldest overflowing push (oldest push:"
            r0.<init>(r2)
            r0.append(r11)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            com.appsflyer.AFLogger.afInfoLog(r0)
            java.util.Map<java.lang.Long, java.lang.String> r0 = r1.getLevel
            java.lang.Long r2 = java.lang.Long.valueOf(r11)
            r0.remove(r2)
        L_0x01ab:
            java.util.Map<java.lang.Long, java.lang.String> r0 = r1.getLevel
            java.lang.Long r2 = java.lang.Long.valueOf(r6)
            java.lang.String r3 = r1.AFVersionDeclaration
            r0.put(r2, r3)
            r16.start(r17)
        L_0x01b9:
            return
        L_0x01ba:
            r0 = 0
            throw r0     // Catch:{ all -> 0x01bc }
        L_0x01bc:
            r0 = move-exception
            r2 = r0
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1bSDK.sendPushNotificationData(android.app.Activity):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0013, code lost:
        if (r6 != null) goto L_0x001b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0019, code lost:
        if (r6 != null) goto L_0x001b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setAdditionalData(java.util.Map<java.lang.String, java.lang.Object> r6) {
        /*
            r5 = this;
            int r0 = onAppOpenAttribution
            int r0 = r0 + 25
            int r1 = r0 % 128
            onConversionDataFail = r1
            int r0 = r0 % 2
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0010
            r0 = 0
            goto L_0x0011
        L_0x0010:
            r0 = 1
        L_0x0011:
            if (r0 == 0) goto L_0x0016
            if (r6 == 0) goto L_0x0040
            goto L_0x001b
        L_0x0016:
            r0 = 12
            int r0 = r0 / r2
            if (r6 == 0) goto L_0x0040
        L_0x001b:
            com.appsflyer.internal.AFc1ySDK r0 = r5.valueOf()
            com.appsflyer.internal.AFb1ySDK r0 = r0.afErrorLogForExcManagerOnly()
            java.lang.String[] r3 = new java.lang.String[r1]
            java.lang.String r4 = r6.toString()
            r3[r2] = r4
            java.lang.String r4 = "setAdditionalData"
            r0.AFInAppEventParameterName((java.lang.String) r4, (java.lang.String[]) r3)
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r6)
            com.appsflyer.AppsFlyerProperties r6 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r0 = r0.toString()
            r6.setCustomData(r0)
        L_0x0040:
            int r6 = onConversionDataFail
            int r6 = r6 + 67
            int r0 = r6 % 128
            onAppOpenAttribution = r0
            int r6 = r6 % 2
            if (r6 != 0) goto L_0x004d
            r1 = 0
        L_0x004d:
            if (r1 == 0) goto L_0x0050
            return
        L_0x0050:
            r6 = 0
            throw r6     // Catch:{ all -> 0x0052 }
        L_0x0052:
            r6 = move-exception
            throw r6
        L_0x0054:
            r6 = move-exception
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1bSDK.setAdditionalData(java.util.Map):void");
    }

    public final void setAndroidIdData(String str) {
        boolean z10;
        int i10 = onAppOpenAttribution + 81;
        onConversionDataFail = i10 % 128;
        if (i10 % 2 != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("setAndroidIdData", str);
        } else {
            AFb1ySDK afErrorLogForExcManagerOnly2 = valueOf().afErrorLogForExcManagerOnly();
            String[] strArr = new String[1];
            strArr[1] = str;
            afErrorLogForExcManagerOnly2.AFInAppEventParameterName("setAndroidIdData", strArr);
        }
        this.afRDLog = str;
    }

    public final void setAppId(String str) {
        boolean z10;
        int i10 = onAppOpenAttribution + 107;
        onConversionDataFail = i10 % 128;
        if (i10 % 2 != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            AFb1ySDK afErrorLogForExcManagerOnly2 = valueOf().afErrorLogForExcManagerOnly();
            String[] strArr = new String[1];
            strArr[1] = str;
            afErrorLogForExcManagerOnly2.AFInAppEventParameterName("setAppId", strArr);
        } else {
            valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("setAppId", str);
        }
        values(AppsFlyerProperties.APP_ID, str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0043, code lost:
        if (r1 != 26) goto L_0x0045;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setAppInviteOneLink(java.lang.String r4) {
        /*
            r3 = this;
            int r0 = onAppOpenAttribution
            int r0 = r0 + 121
            int r1 = r0 % 128
            onConversionDataFail = r1
            int r0 = r0 % 2
            com.appsflyer.internal.AFc1ySDK r0 = r3.valueOf()
            com.appsflyer.internal.AFb1ySDK r0 = r0.afErrorLogForExcManagerOnly()
            r1 = 1
            java.lang.String[] r1 = new java.lang.String[r1]
            r2 = 0
            r1[r2] = r4
            java.lang.String r2 = "setAppInviteOneLink"
            r0.AFInAppEventParameterName((java.lang.String) r2, (java.lang.String[]) r1)
            java.lang.String r0 = java.lang.String.valueOf(r4)
            java.lang.String r1 = "setAppInviteOneLink = "
            java.lang.String r0 = r1.concat(r0)
            com.appsflyer.AFLogger.afInfoLog(r0)
            java.lang.String r0 = "oneLinkSlug"
            if (r4 == 0) goto L_0x0045
            com.appsflyer.AppsFlyerProperties r1 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r1 = r1.getString(r0)
            boolean r1 = r4.equals(r1)
            r2 = 26
            if (r1 != 0) goto L_0x0041
            r1 = 23
            goto L_0x0043
        L_0x0041:
            r1 = 26
        L_0x0043:
            if (r1 == r2) goto L_0x006a
        L_0x0045:
            com.appsflyer.AppsFlyerProperties r1 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r2 = "onelinkDomain"
            r1.remove(r2)
            com.appsflyer.AppsFlyerProperties r1 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r2 = "onelinkVersion"
            r1.remove(r2)
            com.appsflyer.AppsFlyerProperties r1 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r2 = "onelinkScheme"
            r1.remove(r2)
            int r1 = onAppOpenAttribution
            int r1 = r1 + 37
            int r2 = r1 % 128
            onConversionDataFail = r2
            int r1 = r1 % 2
        L_0x006a:
            values((java.lang.String) r0, (java.lang.String) r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1bSDK.setAppInviteOneLink(java.lang.String):void");
    }

    public final void setCollectAndroidID(boolean z10) {
        boolean z11;
        int i10 = onAppOpenAttribution + 115;
        onConversionDataFail = i10 % 128;
        if (i10 % 2 != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("setCollectAndroidID", String.valueOf(z10));
        } else {
            valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("setCollectAndroidID", String.valueOf(z10));
        }
        values(AppsFlyerProperties.COLLECT_ANDROID_ID, Boolean.toString(z10));
        values(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, Boolean.toString(z10));
    }

    public final void setCollectIMEI(boolean z10) {
        int i10 = onAppOpenAttribution + 7;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        boolean z11 = true;
        valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("setCollectIMEI", String.valueOf(z10));
        values(AppsFlyerProperties.COLLECT_IMEI, Boolean.toString(z10));
        values(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, Boolean.toString(z10));
        int i12 = onConversionDataFail + 69;
        onAppOpenAttribution = i12 % 128;
        if (i12 % 2 == 0) {
            z11 = false;
        }
        if (!z11) {
            throw null;
        }
    }

    @Deprecated
    public final void setCollectOaid(boolean z10) {
        int i10 = onConversionDataFail + 63;
        onAppOpenAttribution = i10 % 128;
        int i11 = i10 % 2;
        valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("setCollectOaid", String.valueOf(z10));
        values(AppsFlyerProperties.COLLECT_OAID, Boolean.toString(z10));
        int i12 = onAppOpenAttribution + 39;
        onConversionDataFail = i12 % 128;
        int i13 = i12 % 2;
    }

    public final void setCurrencyCode(String str) {
        char c10;
        int i10 = onAppOpenAttribution + 87;
        onConversionDataFail = i10 % 128;
        if (i10 % 2 != 0) {
            c10 = '9';
        } else {
            c10 = 25;
        }
        if (c10 != 25) {
            AFb1ySDK afErrorLogForExcManagerOnly2 = valueOf().afErrorLogForExcManagerOnly();
            String[] strArr = new String[0];
            strArr[0] = str;
            afErrorLogForExcManagerOnly2.AFInAppEventParameterName("setCurrencyCode", strArr);
        } else {
            valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("setCurrencyCode", str);
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.CURRENCY_CODE, str);
        int i11 = onConversionDataFail + 105;
        onAppOpenAttribution = i11 % 128;
        int i12 = i11 % 2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0025, code lost:
        if (AFKeystoreWrapper() != false) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002e, code lost:
        if (AFKeystoreWrapper() != false) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0087, code lost:
        setCustomerUserId(r8);
        com.appsflyer.AFLogger.afInfoLog("waitForCustomerUserId is false; setting CustomerUserID: ".concat(java.lang.String.valueOf(r8)), true);
        r8 = onAppOpenAttribution + 71;
        onConversionDataFail = r8 % 128;
        r8 = r8 % 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setCustomerIdAndLogSession(java.lang.String r8, @androidx.annotation.NonNull android.content.Context r9) {
        /*
            r7 = this;
            r0 = 31
            if (r9 == 0) goto L_0x0007
            r1 = 63
            goto L_0x0009
        L_0x0007:
            r1 = 31
        L_0x0009:
            if (r1 == r0) goto L_0x00a1
            int r0 = onConversionDataFail
            int r0 = r0 + 77
            int r1 = r0 % 128
            onAppOpenAttribution = r1
            int r0 = r0 % 2
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L_0x001b
            r0 = 1
            goto L_0x001c
        L_0x001b:
            r0 = 0
        L_0x001c:
            if (r0 == 0) goto L_0x002a
            boolean r0 = r7.AFKeystoreWrapper()
            r3 = 72
            int r3 = r3 / r1
            if (r0 == 0) goto L_0x0087
            goto L_0x0030
        L_0x0028:
            r8 = move-exception
            throw r8
        L_0x002a:
            boolean r0 = r7.AFKeystoreWrapper()
            if (r0 == 0) goto L_0x0087
        L_0x0030:
            r7.setCustomerUserId(r8)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CustomerUserId set: "
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r8 = " - Initializing AppsFlyer Tacking"
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            com.appsflyer.AFLogger.afInfoLog(r8, r2)
            com.appsflyer.AppsFlyerProperties r8 = com.appsflyer.AppsFlyerProperties.getInstance()
            com.appsflyer.internal.AFc1ySDK r0 = r7.valueOf()
            com.appsflyer.internal.AFb1fSDK r0 = r0.AFKeystoreWrapper()
            java.lang.String r8 = r8.getReferrer(r0)
            com.appsflyer.internal.AFe1fSDK r0 = com.appsflyer.internal.AFe1fSDK.setCustomerIdAndLogSession
            r7.values((android.content.Context) r9, (com.appsflyer.internal.AFe1fSDK) r0)
            com.appsflyer.internal.AFc1ySDK r0 = r7.valueOf()
            com.appsflyer.internal.AFe1pSDK r0 = r0.getLevel()
            java.lang.String r0 = r0.values
            r3 = 0
            r4 = 0
            if (r8 != 0) goto L_0x006e
            java.lang.String r8 = ""
        L_0x006e:
            r5 = r8
            boolean r8 = r9 instanceof android.app.Activity
            r0 = 3
            if (r8 == 0) goto L_0x0076
            r8 = 3
            goto L_0x0077
        L_0x0076:
            r8 = 5
        L_0x0077:
            if (r8 == r0) goto L_0x007a
            goto L_0x0080
        L_0x007a:
            r8 = r9
            android.app.Activity r8 = (android.app.Activity) r8
            r8.getIntent()
        L_0x0080:
            r6 = 0
            r1 = r7
            r2 = r9
            r1.AFInAppEventParameterName(r2, r3, r4, r5, r6)
            return
        L_0x0087:
            r7.setCustomerUserId(r8)
            java.lang.String r8 = java.lang.String.valueOf(r8)
            java.lang.String r9 = "waitForCustomerUserId is false; setting CustomerUserID: "
            java.lang.String r8 = r9.concat(r8)
            com.appsflyer.AFLogger.afInfoLog(r8, r2)
            int r8 = onAppOpenAttribution
            int r8 = r8 + 71
            int r9 = r8 % 128
            onConversionDataFail = r9
            int r8 = r8 % 2
        L_0x00a1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1bSDK.setCustomerIdAndLogSession(java.lang.String, android.content.Context):void");
    }

    public final void setCustomerUserId(String str) {
        int i10 = onConversionDataFail + 11;
        onAppOpenAttribution = i10 % 128;
        int i11 = i10 % 2;
        valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("setCustomerUserId", str);
        AFLogger.afInfoLog("setCustomerUserId = ".concat(String.valueOf(str)));
        values(AppsFlyerProperties.APP_USER_ID, str);
        values(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false);
        int i12 = onConversionDataFail + 55;
        onAppOpenAttribution = i12 % 128;
        int i13 = i12 % 2;
    }

    public final void setDebugLog(boolean z10) {
        AFLogger.LogLevel logLevel;
        if ((z10 ? 23 : '&') != 23) {
            logLevel = AFLogger.LogLevel.NONE;
            int i10 = onAppOpenAttribution + 1;
            onConversionDataFail = i10 % 128;
            int i11 = i10 % 2;
        } else {
            logLevel = AFLogger.LogLevel.DEBUG;
        }
        setLogLevel(logLevel);
        int i12 = onAppOpenAttribution + 101;
        onConversionDataFail = i12 % 128;
        int i13 = i12 % 2;
    }

    public final void setDisableAdvertisingIdentifiers(boolean z10) {
        boolean z11;
        int i10 = onAppOpenAttribution + 27;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        AFLogger.afDebugLog("setDisableAdvertisingIdentifiers: ".concat(String.valueOf(z10)));
        boolean z12 = true;
        if (!z10) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            int i12 = onAppOpenAttribution + 61;
            onConversionDataFail = i12 % 128;
            int i13 = i12 % 2;
        } else {
            z12 = false;
        }
        AFa1eSDK.AFInAppEventParameterName = Boolean.valueOf(z12);
        AppsFlyerProperties.getInstance().remove("advertiserIdEnabled");
        AppsFlyerProperties.getInstance().remove("advertiserId");
    }

    public final void setDisableNetworkData(boolean z10) {
        char c10;
        char c11;
        int i10 = onConversionDataFail + 13;
        onAppOpenAttribution = i10 % 128;
        if (i10 % 2 == 0) {
            c10 = 18;
        } else {
            c10 = 11;
        }
        if (c10 != 18) {
            AFLogger.afDebugLog("setDisableNetworkData: ".concat(String.valueOf(z10)));
            values(AppsFlyerProperties.DISABLE_NETWORK_DATA, z10);
        } else {
            AFLogger.afDebugLog("setDisableNetworkData: ".concat(String.valueOf(z10)));
            values(AppsFlyerProperties.DISABLE_NETWORK_DATA, z10);
            int i11 = 69 / 0;
        }
        int i12 = onAppOpenAttribution + 31;
        onConversionDataFail = i12 % 128;
        if (i12 % 2 != 0) {
            c11 = '\"';
        } else {
            c11 = 25;
        }
        if (c11 != 25) {
            throw null;
        }
    }

    public final void setExtension(String str) {
        int i10 = onAppOpenAttribution + 33;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("setExtension", str);
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.EXTENSION, str);
        int i12 = onConversionDataFail + 39;
        onAppOpenAttribution = i12 % 128;
        int i13 = i12 % 2;
    }

    public final void setHost(@Nullable String str, @NonNull String str2) {
        boolean z10;
        char c10;
        String str3;
        int i10 = onConversionDataFail + 25;
        onAppOpenAttribution = i10 % 128;
        int i11 = i10 % 2;
        if (!AFb1tSDK.AFInAppEventParameterName(str2)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            AFLogger.afWarnLog("hostname was empty or null - call for setHost is skipped");
            return;
        }
        int i12 = onAppOpenAttribution + 95;
        onConversionDataFail = i12 % 128;
        int i13 = i12 % 2;
        if (str != null) {
            c10 = 22;
        } else {
            c10 = ']';
        }
        if (c10 != ']') {
            str3 = str.trim();
        } else {
            str3 = "";
        }
        AFd1ySDK.AFInAppEventType(new AFc1cSDK(str3, str2.trim()));
        int i14 = onAppOpenAttribution + 29;
        onConversionDataFail = i14 % 128;
        if (i14 % 2 != 0) {
            throw null;
        }
    }

    public final void setImeiData(String str) {
        int i10 = onConversionDataFail + 83;
        onAppOpenAttribution = i10 % 128;
        int i11 = i10 % 2;
        valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("setImeiData", str);
        valueOf().getLevel().AFLogger = str;
        int i12 = onConversionDataFail + 103;
        onAppOpenAttribution = i12 % 128;
        int i13 = i12 % 2;
    }

    public final void setIsUpdate(boolean z10) {
        int i10 = onAppOpenAttribution + 121;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("setIsUpdate", String.valueOf(z10));
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.IS_UPDATE, z10);
        int i12 = onAppOpenAttribution + 107;
        onConversionDataFail = i12 % 128;
        int i13 = i12 % 2;
    }

    public final void setLogLevel(@NonNull AFLogger.LogLevel logLevel) {
        char c10;
        boolean z10;
        int i10 = onAppOpenAttribution + 45;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        if (logLevel.getLevel() > AFLogger.LogLevel.NONE.getLevel()) {
            c10 = '_';
        } else {
            c10 = 'D';
        }
        if (c10 != '_') {
            z10 = false;
        } else {
            int i12 = onConversionDataFail + 91;
            onAppOpenAttribution = i12 % 128;
            int i13 = i12 % 2;
            z10 = true;
        }
        valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("log", String.valueOf(z10));
        AppsFlyerProperties.getInstance().set("logLevel", logLevel.getLevel());
        int i14 = onConversionDataFail + 47;
        onAppOpenAttribution = i14 % 128;
        int i15 = i14 % 2;
    }

    public final void setMinTimeBetweenSessions(int i10) {
        int i11 = onAppOpenAttribution + 13;
        onConversionDataFail = i11 % 128;
        int i12 = i11 % 2;
        this.afWarnLog = TimeUnit.SECONDS.toMillis((long) i10);
        int i13 = onConversionDataFail + 23;
        onAppOpenAttribution = i13 % 128;
        if ((i13 % 2 == 0 ? (char) 16 : 13) != 13) {
            int i14 = 14 / 0;
        }
    }

    public final void setOaidData(String str) {
        char c10;
        int i10 = onAppOpenAttribution + 19;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("setOaidData", str);
        AFa1eSDK.values = str;
        int i12 = onConversionDataFail + 125;
        onAppOpenAttribution = i12 % 128;
        if (i12 % 2 == 0) {
            c10 = 'I';
        } else {
            c10 = '`';
        }
        if (c10 == 'I') {
            throw null;
        }
    }

    public final void setOneLinkCustomDomain(String... strArr) {
        char c10;
        int i10 = onAppOpenAttribution + 69;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        AFLogger.afDebugLog(String.format("setOneLinkCustomDomain %s", new Object[]{Arrays.toString(strArr)}));
        valueOf().onInstallConversionDataLoadedNative().afDebugLog = strArr;
        int i12 = onConversionDataFail + 73;
        onAppOpenAttribution = i12 % 128;
        if (i12 % 2 == 0) {
            c10 = '1';
        } else {
            c10 = '$';
        }
        if (c10 == '1') {
            throw null;
        }
    }

    public final void setOutOfStore(String str) {
        boolean z10;
        if (str != null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            int i10 = onConversionDataFail + 111;
            onAppOpenAttribution = i10 % 128;
            int i11 = i10 % 2;
            String lowerCase = str.toLowerCase(Locale.getDefault());
            AppsFlyerProperties.getInstance().set(AppsFlyerProperties.AF_STORE_FROM_API, lowerCase);
            AFLogger.afInfoLog("Store API set with value: ".concat(String.valueOf(lowerCase)), true);
            return;
        }
        AFLogger.AFKeystoreWrapper("Cannot set setOutOfStore with null");
        int i12 = onAppOpenAttribution + 121;
        onConversionDataFail = i12 % 128;
        int i13 = i12 % 2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0034, code lost:
        if (r6.isEmpty() != false) goto L_0x003f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003d, code lost:
        if (r6.isEmpty() != false) goto L_0x003f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setPartnerData(@androidx.annotation.NonNull java.lang.String r6, java.util.Map<java.lang.String, java.lang.Object> r7) {
        /*
            r5 = this;
            int r0 = onConversionDataFail
            int r0 = r0 + 37
            int r1 = r0 % 128
            onAppOpenAttribution = r1
            int r0 = r0 % 2
            com.appsflyer.internal.AFb1hSDK r0 = r5.onResponseErrorNative
            if (r0 != 0) goto L_0x0015
            com.appsflyer.internal.AFb1hSDK r0 = new com.appsflyer.internal.AFb1hSDK
            r0.<init>()
            r5.onResponseErrorNative = r0
        L_0x0015:
            com.appsflyer.internal.AFb1hSDK r0 = r5.onResponseErrorNative
            r1 = 1
            r2 = 0
            if (r6 == 0) goto L_0x001d
            r3 = 0
            goto L_0x001e
        L_0x001d:
            r3 = 1
        L_0x001e:
            if (r3 == 0) goto L_0x0021
            goto L_0x003f
        L_0x0021:
            int r3 = onAppOpenAttribution
            int r3 = r3 + 69
            int r4 = r3 % 128
            onConversionDataFail = r4
            int r3 = r3 % 2
            if (r3 == 0) goto L_0x0039
            boolean r3 = r6.isEmpty()
            r4 = 61
            int r4 = r4 / r2
            if (r3 == 0) goto L_0x0045
            goto L_0x003f
        L_0x0037:
            r6 = move-exception
            throw r6
        L_0x0039:
            boolean r3 = r6.isEmpty()
            if (r3 == 0) goto L_0x0045
        L_0x003f:
            java.lang.String r6 = "Partner ID is missing or `null`"
            com.appsflyer.AFLogger.afWarnLog(r6)
            return
        L_0x0045:
            if (r7 == 0) goto L_0x00ca
            int r3 = onAppOpenAttribution
            int r3 = r3 + 95
            int r4 = r3 % 128
            onConversionDataFail = r4
            int r3 = r3 % 2
            if (r3 != 0) goto L_0x00c3
            boolean r3 = r7.isEmpty()
            if (r3 == 0) goto L_0x005a
            goto L_0x00ca
        L_0x005a:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Setting partner data for "
            r3.<init>(r4)
            r3.append(r6)
            java.lang.String r4 = ": "
            r3.append(r4)
            r3.append(r7)
            java.lang.String r3 = r3.toString()
            com.appsflyer.AFLogger.afDebugLog(r3)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>(r7)
            java.lang.String r3 = r3.toString()
            int r3 = r3.length()
            r4 = 1000(0x3e8, float:1.401E-42)
            if (r3 <= r4) goto L_0x00a3
            java.lang.String r7 = "Partner data 1000 characters limit exceeded"
            com.appsflyer.AFLogger.afWarnLog(r7)
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            java.lang.String r1 = java.lang.String.valueOf(r3)
            java.lang.String r2 = "limit exceeded: "
            java.lang.String r1 = r2.concat(r1)
            java.lang.String r2 = "error"
            r7.put(r2, r1)
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.values
            r0.put(r6, r7)
            return
        L_0x00a3:
            java.util.Map<java.lang.String, java.lang.Object> r3 = r0.valueOf
            r3.put(r6, r7)
            java.util.Map<java.lang.String, java.lang.Object> r7 = r0.values
            r7.remove(r6)
            int r6 = onConversionDataFail
            int r6 = r6 + 123
            int r7 = r6 % 128
            onAppOpenAttribution = r7
            int r6 = r6 % 2
            if (r6 != 0) goto L_0x00ba
            r1 = 0
        L_0x00ba:
            if (r1 == 0) goto L_0x00bd
            return
        L_0x00bd:
            r6 = 54
            int r6 = r6 / r2
            return
        L_0x00c1:
            r6 = move-exception
            throw r6
        L_0x00c3:
            r7.isEmpty()
            r6 = 0
            throw r6     // Catch:{ all -> 0x00c8 }
        L_0x00c8:
            r6 = move-exception
            throw r6
        L_0x00ca:
            java.util.Map<java.lang.String, java.lang.Object> r7 = r0.valueOf
            java.lang.Object r7 = r7.remove(r6)
            if (r7 != 0) goto L_0x00d5
            java.lang.String r6 = "Partner data is missing or `null`"
            goto L_0x00df
        L_0x00d5:
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r7 = "Cleared partner data for "
            java.lang.String r6 = r7.concat(r6)
        L_0x00df:
            com.appsflyer.AFLogger.afWarnLog(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1bSDK.setPartnerData(java.lang.String, java.util.Map):void");
    }

    public final void setPhoneNumber(String str) {
        int i10 = onAppOpenAttribution + 47;
        onConversionDataFail = i10 % 128;
        boolean z10 = i10 % 2 != 0;
        this.onInstallConversionFailureNative = AFc1rSDK.values(str);
        if (z10) {
            int i11 = 54 / 0;
        }
    }

    public final void setPluginInfo(@NonNull PluginInfo pluginInfo) {
        boolean z10;
        int i10 = onConversionDataFail + 49;
        onAppOpenAttribution = i10 % 128;
        if (i10 % 2 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            Objects.requireNonNull(pluginInfo);
            valueOf().onInstallConversionFailureNative().values(pluginInfo);
            return;
        }
        Objects.requireNonNull(pluginInfo);
        valueOf().onInstallConversionFailureNative().values(pluginInfo);
        throw null;
    }

    public final void setPreinstallAttribution(String str, String str2, String str3) {
        char c10;
        char c11;
        char c12;
        char c13;
        boolean z10;
        AFLogger.afDebugLog("setPreinstallAttribution API called");
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            c10 = 'V';
        } else {
            c10 = 24;
        }
        boolean z11 = false;
        if (c10 == 'V') {
            try {
                jSONObject.put("pid", str);
            } catch (JSONException e10) {
                AFLogger.afErrorLog(e10.getMessage(), e10);
            }
        }
        if (str2 != null) {
            c12 = '_';
        } else {
            c12 = 'A';
        }
        if (c12 == '_') {
            jSONObject.put(c.f27618a, str2);
        }
        if (str3 != null) {
            c13 = 'J';
        } else {
            c13 = '5';
        }
        if (c13 == 'J') {
            int i10 = onConversionDataFail + 25;
            onAppOpenAttribution = i10 % 128;
            if (i10 % 2 == 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                jSONObject.put("af_siteid", str3);
                int i11 = 1 / 0;
            } else {
                jSONObject.put("af_siteid", str3);
            }
        }
        if (jSONObject.has("pid")) {
            c11 = 25;
        } else {
            c11 = 'X';
        }
        if (c11 != 25) {
            AFLogger.afWarnLog("Cannot set preinstall attribution data without a media source");
            int i12 = onConversionDataFail + 29;
            onAppOpenAttribution = i12 % 128;
            int i13 = i12 % 2;
            return;
        }
        values("preInstallName", jSONObject.toString());
        int i14 = onAppOpenAttribution + 55;
        onConversionDataFail = i14 % 128;
        if (i14 % 2 != 0) {
            z11 = true;
        }
        if (z11) {
            throw null;
        }
    }

    public final void setResolveDeepLinkURLs(String... strArr) {
        int i10 = onAppOpenAttribution + 69;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        AFLogger.afDebugLog(String.format("setResolveDeepLinkURLs %s", new Object[]{Arrays.toString(strArr)}));
        AFb1sSDK onInstallConversionDataLoadedNative2 = valueOf().onInstallConversionDataLoadedNative();
        onInstallConversionDataLoadedNative2.AFLogger.clear();
        onInstallConversionDataLoadedNative2.AFLogger.addAll(Arrays.asList(strArr));
        int i12 = onConversionDataFail + 15;
        onAppOpenAttribution = i12 % 128;
        int i13 = i12 % 2;
    }

    @Deprecated
    public final void setSharingFilter(@NonNull String... strArr) {
        int i10 = onConversionDataFail + 67;
        onAppOpenAttribution = i10 % 128;
        int i11 = i10 % 2;
        setSharingFilterForPartners(strArr);
        int i12 = onConversionDataFail + 121;
        onAppOpenAttribution = i12 % 128;
        if ((i12 % 2 == 0 ? 'b' : 27) == 'b') {
            int i13 = 46 / 0;
        }
    }

    @Deprecated
    public final void setSharingFilterForAllPartners() {
        int i10 = onAppOpenAttribution + 123;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        setSharingFilterForPartners("all");
        int i12 = onConversionDataFail + 91;
        onAppOpenAttribution = i12 % 128;
        if (!(i12 % 2 != 0)) {
            throw null;
        }
    }

    public final void setSharingFilterForPartners(String... strArr) {
        this.afDebugLog = new AFa1fSDK(strArr);
        int i10 = onConversionDataFail + 123;
        onAppOpenAttribution = i10 % 128;
        int i11 = i10 % 2;
    }

    public final void setUserEmails(String... strArr) {
        int i10 = onConversionDataFail + 19;
        onAppOpenAttribution = i10 % 128;
        if (!(i10 % 2 == 0)) {
            valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("setUserEmails", strArr);
            setUserEmails(AppsFlyerProperties.EmailsCryptType.NONE, strArr);
            return;
        }
        valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("setUserEmails", strArr);
        setUserEmails(AppsFlyerProperties.EmailsCryptType.NONE, strArr);
        throw null;
    }

    public final void start(@NonNull Context context) {
        int i10 = onAppOpenAttribution + 107;
        onConversionDataFail = i10 % 128;
        boolean z10 = i10 % 2 == 0;
        start(context, (String) null);
        if (z10) {
            int i11 = onConversionDataFail + 91;
            onAppOpenAttribution = i11 % 128;
            int i12 = i11 % 2;
            return;
        }
        throw null;
    }

    public final void stop(boolean z10, Context context) {
        boolean z11;
        AFInAppEventType(context);
        AFc1ySDK valueOf2 = valueOf();
        valueOf2.getLevel().afRDLog = z10;
        valueOf2.AFInAppEventType().submit(new a(valueOf2));
        if (z10) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z11) {
            int i10 = onAppOpenAttribution + 25;
            onConversionDataFail = i10 % 128;
            int i11 = i10 % 2;
            valueOf2.AFKeystoreWrapper().valueOf("is_stop_tracking_used", true);
            int i12 = onConversionDataFail + 15;
            onAppOpenAttribution = i12 % 128;
            int i13 = i12 % 2;
        }
    }

    public final void subscribeForDeepLink(@NonNull DeepLinkListener deepLinkListener) {
        int i10 = onConversionDataFail + 61;
        onAppOpenAttribution = i10 % 128;
        int i11 = i10 % 2;
        subscribeForDeepLink(deepLinkListener, TimeUnit.SECONDS.toMillis(3));
        int i12 = onConversionDataFail + 61;
        onAppOpenAttribution = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
    }

    public final void unregisterConversionListener() {
        boolean z10;
        int i10 = onAppOpenAttribution + 27;
        onConversionDataFail = i10 % 128;
        if (i10 % 2 != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("unregisterConversionListener", new String[0]);
        } else {
            valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("unregisterConversionListener", new String[1]);
        }
        this.AFKeystoreWrapper = null;
        int i11 = onAppOpenAttribution + 83;
        onConversionDataFail = i11 % 128;
        int i12 = i11 % 2;
    }

    public final void updateServerUninstallToken(Context context, String str) {
        boolean z10;
        AFInAppEventType(context);
        AFe1sSDK aFe1sSDK = new AFe1sSDK(context);
        if (str == null || str.trim().isEmpty()) {
            AFLogger.afWarnLog("[register] Firebase Token is either empty or null and was not registered.");
            return;
        }
        AFLogger.afInfoLog("[register] Firebase Refreshed Token = ".concat(str));
        AFb1pSDK AFInAppEventType2 = aFe1sSDK.AFInAppEventType();
        if (AFInAppEventType2 == null || !str.equals(AFInAppEventType2.AFInAppEventType)) {
            long currentTimeMillis = System.currentTimeMillis();
            if (AFInAppEventType2 == null || currentTimeMillis - AFInAppEventType2.values > TimeUnit.SECONDS.toMillis(2)) {
                z10 = true;
            } else {
                z10 = false;
            }
            AFb1pSDK aFb1pSDK = new AFb1pSDK(str, currentTimeMillis, !z10);
            aFe1sSDK.AFInAppEventParameterName.values("afUninstallToken", aFb1pSDK.AFInAppEventType);
            aFe1sSDK.AFInAppEventParameterName.AFInAppEventType("afUninstallToken_received_time", aFb1pSDK.values);
            aFe1sSDK.AFInAppEventParameterName.valueOf("afUninstallToken_queued", aFb1pSDK.AFInAppEventParameterName());
            if (z10) {
                AFe1sSDK.AFKeystoreWrapper(str);
            }
        }
    }

    public final void validateAndLogInAppPurchase(Context context, String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        char c10;
        String str6;
        char c11;
        String str7 = str3;
        String str8 = str4;
        String str9 = str5;
        int i10 = onAppOpenAttribution + 25;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        AFb1ySDK afErrorLogForExcManagerOnly2 = valueOf().afErrorLogForExcManagerOnly();
        String[] strArr = new String[6];
        boolean z10 = false;
        strArr[0] = str;
        strArr[1] = str2;
        strArr[2] = str7;
        strArr[3] = str8;
        strArr[4] = str9;
        if (map == null) {
            c10 = 31;
        } else {
            c10 = 'a';
        }
        if (c10 != 31) {
            str6 = map.toString();
        } else {
            str6 = "";
        }
        strArr[5] = str6;
        afErrorLogForExcManagerOnly2.AFInAppEventParameterName("validateAndTrackInAppPurchase", strArr);
        if (!isStopped()) {
            StringBuilder sb2 = new StringBuilder("Validate in app called with parameters: ");
            sb2.append(str7);
            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            sb2.append(str8);
            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            sb2.append(str9);
            AFLogger.afInfoLog(sb2.toString());
        }
        if (str != null) {
            if (str8 != null) {
                z10 = true;
            }
            if (z10) {
                int i12 = onAppOpenAttribution;
                int i13 = i12 + 73;
                onConversionDataFail = i13 % 128;
                int i14 = i13 % 2;
                if (str2 != null) {
                    int i15 = i12 + 79;
                    onConversionDataFail = i15 % 128;
                    if (i15 % 2 == 0) {
                        if (str9 != null) {
                            c11 = '@';
                        } else {
                            c11 = '2';
                        }
                        if (!(c11 == '2' || str7 == null)) {
                            new Thread(new AFa1iSDK(context.getApplicationContext(), valueOf().getLevel().values, valueOf().AFInAppEventParameterName(), str, str2, str3, str4, str5, map)).start();
                            return;
                        }
                    } else {
                        try {
                            throw null;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
        }
        AppsFlyerInAppPurchaseValidatorListener appsFlyerInAppPurchaseValidatorListener = AFInAppEventParameterName;
        if (appsFlyerInAppPurchaseValidatorListener != null) {
            int i16 = onAppOpenAttribution + 25;
            onConversionDataFail = i16 % 128;
            int i17 = i16 % 2;
            appsFlyerInAppPurchaseValidatorListener.onValidateInAppFailure("Please provide purchase parameters");
        }
    }

    public final void waitForCustomerUserId(boolean z10) {
        char c10;
        String str;
        int i10 = onConversionDataFail + 47;
        onAppOpenAttribution = i10 % 128;
        boolean z11 = true;
        if (i10 % 2 == 0) {
            c10 = 'B';
        } else {
            c10 = 1;
        }
        if (c10 != 1) {
            str = "initAfterCustomerUserID: ".concat(String.valueOf(z10));
            z11 = false;
        } else {
            str = "initAfterCustomerUserID: ".concat(String.valueOf(z10));
        }
        AFLogger.afInfoLog(str, z11);
        values(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, z10);
        int i11 = onConversionDataFail + 3;
        onAppOpenAttribution = i11 % 128;
        int i12 = i11 % 2;
    }

    private static String AFKeystoreWrapper(String str) {
        int i10 = onAppOpenAttribution + 101;
        onConversionDataFail = i10 % 128;
        if ((i10 % 2 != 0 ? '(' : ';') == ';') {
            String string = AppsFlyerProperties.getInstance().getString(str);
            int i11 = onAppOpenAttribution + 57;
            onConversionDataFail = i11 % 128;
            if (!(i11 % 2 != 0)) {
                return string;
            }
            int i12 = 45 / 0;
            return string;
        }
        AppsFlyerProperties.getInstance().getString(str);
        throw null;
    }

    private static void afErrorLog(Context context) {
        int i10 = onConversionDataFail + 29;
        onAppOpenAttribution = i10 % 128;
        int i11 = i10 % 2;
        try {
            List asList = Arrays.asList(context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions);
            if (!asList.contains("android.permission.INTERNET")) {
                int i12 = onAppOpenAttribution + 29;
                onConversionDataFail = i12 % 128;
                if ((i12 % 2 != 0 ? '\"' : '`') != '\"') {
                    AFLogger.afWarnLog("Permission android.permission.INTERNET is missing in the AndroidManifest.xml");
                } else {
                    AFLogger.afWarnLog("Permission android.permission.INTERNET is missing in the AndroidManifest.xml");
                    throw null;
                }
            }
            if (!asList.contains("android.permission.ACCESS_NETWORK_STATE")) {
                int i13 = onAppOpenAttribution + 39;
                onConversionDataFail = i13 % 128;
                if (i13 % 2 == 0) {
                    AFLogger.afWarnLog("Permission android.permission.ACCESS_NETWORK_STATE is missing in the AndroidManifest.xml");
                } else {
                    AFLogger.afWarnLog("Permission android.permission.ACCESS_NETWORK_STATE is missing in the AndroidManifest.xml");
                    throw null;
                }
            }
            if (Build.VERSION.SDK_INT > 32) {
                if ((!asList.contains("com.google.android.gms.permission.AD_ID") ? 'F' : 30) == 'F') {
                    AFLogger.afWarnLog("Permission com.google.android.gms.permission.AD_ID is missing in the AndroidManifest.xml");
                }
            }
        } catch (Exception e10) {
            AFLogger.afErrorLog("Exception while validation permissions. ", e10);
        }
    }

    static /* synthetic */ boolean valueOf(AFa1bSDK aFa1bSDK, boolean z10) {
        int i10 = onConversionDataFail + 25;
        onAppOpenAttribution = i10 % 128;
        boolean z11 = i10 % 2 != 0;
        aFa1bSDK.AFLogger$LogLevel = z10;
        if (z11) {
            return z10;
        }
        throw null;
    }

    static /* synthetic */ void values(AFa1bSDK aFa1bSDK) {
        int i10 = onConversionDataFail + 39;
        onAppOpenAttribution = i10 % 128;
        int i11 = i10 % 2;
        aFa1bSDK.afErrorLogForExcManagerOnly();
        int i12 = onConversionDataFail + 61;
        onAppOpenAttribution = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
    }

    public final void AFInAppEventType(@NonNull Context context) {
        AFc1xSDK aFc1xSDK = this.onDeepLinkingNative;
        boolean z10 = false;
        if (!(context == null)) {
            int i10 = onAppOpenAttribution + 57;
            onConversionDataFail = i10 % 128;
            int i11 = i10 % 2;
            AFc1zSDK aFc1zSDK = aFc1xSDK.valueOf;
            if (context != null) {
                z10 = true;
            }
            if (z10) {
                aFc1zSDK.values = context.getApplicationContext();
            }
        }
        int i12 = onAppOpenAttribution + 63;
        onConversionDataFail = i12 % 128;
        int i13 = i12 % 2;
    }

    public final void logEvent(@NonNull Context context, String str, Map<String, Object> map, AppsFlyerRequestListener appsFlyerRequestListener) {
        Activity activity = null;
        HashMap hashMap = map == null ? null : new HashMap(map);
        AFInAppEventType(context);
        AFe1cSDK aFe1cSDK = new AFe1cSDK();
        aFe1cSDK.afErrorLog = str;
        aFe1cSDK.AFKeystoreWrapper = appsFlyerRequestListener;
        if (hashMap != null && hashMap.containsKey(AFInAppEventParameterName.TOUCH_OBJ)) {
            HashMap hashMap2 = new HashMap();
            Object obj = hashMap.get(AFInAppEventParameterName.TOUCH_OBJ);
            if (obj instanceof MotionEvent) {
                MotionEvent motionEvent = (MotionEvent) obj;
                HashMap hashMap3 = new HashMap();
                hashMap3.put("x", Float.valueOf(motionEvent.getX()));
                hashMap3.put("y", Float.valueOf(motionEvent.getY()));
                hashMap2.put("loc", hashMap3);
                hashMap2.put("pf", Float.valueOf(motionEvent.getPressure()));
                hashMap2.put("rad", Float.valueOf(motionEvent.getTouchMajor() / 2.0f));
            } else {
                hashMap2.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Parsing failed due to invalid input in 'af_touch_obj'.");
                AFLogger.AFKeystoreWrapper("Parsing failed due to invalid input in 'af_touch_obj'.");
            }
            Map singletonMap = Collections.singletonMap("tch_data", hashMap2);
            hashMap.remove(AFInAppEventParameterName.TOUCH_OBJ);
            aFe1cSDK.valueOf(singletonMap);
        }
        aFe1cSDK.AFInAppEventType = hashMap;
        AFb1ySDK afErrorLogForExcManagerOnly2 = valueOf().afErrorLogForExcManagerOnly();
        String[] strArr = new String[2];
        strArr[0] = str;
        Map map2 = aFe1cSDK.AFInAppEventType;
        if (map2 == null) {
            map2 = new HashMap();
        }
        strArr[1] = new JSONObject(map2).toString();
        afErrorLogForExcManagerOnly2.AFInAppEventParameterName("logEvent", strArr);
        if (str == null) {
            values(context, AFe1fSDK.logEvent);
        }
        if (context instanceof Activity) {
            activity = (Activity) context;
        }
        AFInAppEventType((AFa1tSDK) aFe1cSDK, activity);
    }

    public final void start(@NonNull Context context, String str) {
        int i10 = onConversionDataFail + 73;
        onAppOpenAttribution = i10 % 128;
        int i11 = i10 % 2;
        start(context, str, (AppsFlyerRequestListener) null);
        int i12 = onAppOpenAttribution + 89;
        onConversionDataFail = i12 % 128;
        if (!(i12 % 2 == 0)) {
            throw null;
        }
    }

    public final void subscribeForDeepLink(@NonNull DeepLinkListener deepLinkListener, long j10) {
        int i10 = onAppOpenAttribution + 11;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        valueOf().onInstallConversionDataLoadedNative().valueOf = deepLinkListener;
        valueOf().onInstallConversionDataLoadedNative().afRDLog = j10;
        int i12 = onConversionDataFail + 113;
        onAppOpenAttribution = i12 % 128;
        int i13 = i12 % 2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void AFInAppEventParameterName(AFf1lSDK aFf1lSDK) {
        int i10 = onConversionDataFail + 105;
        onAppOpenAttribution = i10 % 128;
        int i11 = i10 % 2;
        AFb1fSDK AFKeystoreWrapper2 = AFKeystoreWrapper((Context) this.onAppOpenAttributionNative);
        boolean z10 = false;
        int values2 = valueOf().AFInAppEventParameterName().valueOf.values("appsFlyerCount", 0);
        boolean AFInAppEventType2 = AFKeystoreWrapper2.AFInAppEventType(AppsFlyerProperties.NEW_REFERRER_SENT);
        boolean z11 = aFf1lSDK.afDebugLog == AFf1jSDK.AFa1vSDK.NOT_STARTED;
        if (values2 == 1) {
            int i12 = onConversionDataFail + 107;
            onAppOpenAttribution = i12 % 128;
            int i13 = i12 % 2;
            if (!z11) {
                z10 = true;
            }
            if (!z10 || AFInAppEventType2) {
                valueOf((AFa1tSDK) new AFe1iSDK());
            }
        }
    }

    public static AFa1bSDK values() {
        int i10 = onConversionDataFail;
        int i11 = i10 + 87;
        onAppOpenAttribution = i11 % 128;
        int i12 = i11 % 2;
        AFa1bSDK aFa1bSDK = afErrorLog;
        int i13 = i10 + 1;
        onAppOpenAttribution = i13 % 128;
        int i14 = i13 % 2;
        return aFa1bSDK;
    }

    public final boolean AFKeystoreWrapper() {
        if ((AFInAppEventType(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID) ? 5 : 'W') != 'W') {
            int i10 = onAppOpenAttribution + 77;
            onConversionDataFail = i10 % 128;
            if (i10 % 2 == 0) {
                if (!(AFInAppEventType() != null)) {
                    return true;
                }
            } else {
                AFInAppEventType();
                throw null;
            }
        }
        int i11 = onConversionDataFail + 73;
        onAppOpenAttribution = i11 % 128;
        if ((i11 % 2 == 0 ? '5' : 4) != '5') {
            return false;
        }
        throw null;
    }

    public final void start(@NonNull Context context, String str, final AppsFlyerRequestListener appsFlyerRequestListener) {
        int i10 = onAppOpenAttribution + 85;
        onConversionDataFail = i10 % 128;
        boolean z10 = false;
        if (i10 % 2 != 0) {
            int i11 = 18 / 0;
            if (valueOf().onAttributionFailureNative().AFKeystoreWrapper()) {
                return;
            }
        } else if (valueOf().onAttributionFailureNative().AFKeystoreWrapper()) {
            return;
        }
        if (!this.afErrorLogForExcManagerOnly) {
            int i12 = onConversionDataFail + 71;
            onAppOpenAttribution = i12 % 128;
            int i13 = i12 % 2;
            AFLogger.afWarnLog("ERROR: AppsFlyer SDK is not initialized! The API call 'start()' must be called after the 'init(String, AppsFlyerConversionListener)' API method, which should be called on the Application's onCreate.");
            if (str == null) {
                int i14 = onAppOpenAttribution + 111;
                onConversionDataFail = i14 % 128;
                int i15 = i14 % 2;
                if (appsFlyerRequestListener == null) {
                    z10 = true;
                }
                if (!z10) {
                    appsFlyerRequestListener.onError(41, "No dev key");
                    return;
                }
                return;
            }
        }
        AFInAppEventType(context);
        final AFe1hSDK afErrorLog2 = valueOf().afErrorLog();
        afErrorLog2.values(AFa1uSDK.AFKeystoreWrapper(context));
        this.onAppOpenAttributionNative = (Application) context.getApplicationContext();
        valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName(TtmlNode.START, str);
        String str2 = valueOf;
        AFLogger.afInfoLog(String.format("Starting AppsFlyer: (v%s.%s)", new Object[]{"6.12.3", str2}));
        StringBuilder sb2 = new StringBuilder("Build Number: ");
        sb2.append(str2);
        AFLogger.afInfoLog(sb2.toString());
        AppsFlyerProperties.getInstance().loadProperties(valueOf().AFKeystoreWrapper());
        if ((!TextUtils.isEmpty(str) ? 'C' : 9) == 'C') {
            int i16 = onAppOpenAttribution + 11;
            onConversionDataFail = i16 % 128;
            if (i16 % 2 != 0) {
                valueOf().getLevel().values = str;
                AFc1sSDK.AFInAppEventParameterName(str);
                int i17 = 91 / 0;
            } else {
                valueOf().getLevel().values = str;
                AFc1sSDK.AFInAppEventParameterName(str);
            }
        } else if (TextUtils.isEmpty(valueOf().getLevel().values)) {
            int i18 = onConversionDataFail + 7;
            onAppOpenAttribution = i18 % 128;
            if (i18 % 2 != 0) {
                AFLogger.afWarnLog("ERROR: AppsFlyer SDK is not initialized! You must provide AppsFlyer Dev-Key either in the 'init' API method (should be called on Application's onCreate),or in the start() API (should be called on Activity's onCreate).");
                if (appsFlyerRequestListener != null) {
                    appsFlyerRequestListener.onError(41, "No dev key");
                }
                int i19 = onConversionDataFail + 123;
                onAppOpenAttribution = i19 % 128;
                int i20 = i19 % 2;
                return;
            }
            AFLogger.afWarnLog("ERROR: AppsFlyer SDK is not initialized! You must provide AppsFlyer Dev-Key either in the 'init' API method (should be called on Application's onCreate),or in the start() API (should be called on Activity's onCreate).");
            throw null;
        }
        valueOf().afInfoLog().valueOf((AFe1zSDK) null);
        afErrorLogForExcManagerOnly();
        AFLogger(this.onAppOpenAttributionNative.getBaseContext());
        if (this.onInstallConversionDataLoadedNative) {
            values(this.onAppOpenAttributionNative.getApplicationContext());
        }
        this.onDeepLinkingNative.onAttributionFailureNative().valueOf(context, new AFb1iSDK.AFa1vSDK() {
            public final void AFInAppEventType(@NonNull Activity activity) {
                afErrorLog2.AFKeystoreWrapper();
                AFa1bSDK.this.valueOf().afInfoLog().valueOf((AFe1zSDK) null);
                AFa1bSDK.values(AFa1bSDK.this);
                AFa1bSDK aFa1bSDK = AFa1bSDK.this;
                int values2 = aFa1bSDK.values(aFa1bSDK.AFKeystoreWrapper((Context) activity), false);
                AFLogger.afInfoLog("onBecameForeground");
                if (values2 < 2) {
                    AFa1bSDK.this.valueOf().afRDLog().AFInAppEventType();
                }
                AFe1dSDK aFe1dSDK = new AFe1dSDK();
                if (activity != null) {
                    AFa1bSDK.this.valueOf().onInstallConversionDataLoadedNative().AFKeystoreWrapper(aFe1dSDK.AFKeystoreWrapper(), activity.getIntent(), activity.getApplication());
                }
                AFa1bSDK aFa1bSDK2 = AFa1bSDK.this;
                aFe1dSDK.AFKeystoreWrapper = appsFlyerRequestListener;
                aFa1bSDK2.AFInAppEventType((AFa1tSDK) aFe1dSDK, activity);
            }

            public final void AFInAppEventType(@NonNull Context context) {
                AFLogger.afInfoLog("onBecameBackground");
                AFe1hSDK aFe1hSDK = afErrorLog2;
                long currentTimeMillis = System.currentTimeMillis();
                long j10 = aFe1hSDK.afDebugLog;
                if (j10 != 0) {
                    long j11 = currentTimeMillis - j10;
                    if (j11 > 0 && j11 < 1000) {
                        j11 = 1000;
                    }
                    long seconds = TimeUnit.MILLISECONDS.toSeconds(j11);
                    aFe1hSDK.AFLogger$LogLevel = seconds;
                    aFe1hSDK.AFInAppEventType.AFInAppEventType("prev_session_dur", seconds);
                } else {
                    AFLogger.afInfoLog("Metrics: fg ts is missing");
                }
                AFLogger.afInfoLog("callStatsBackground background call");
                AFa1bSDK.this.valueOf().onResponseErrorNative().AFInAppEventType();
                AFb1ySDK afErrorLogForExcManagerOnly = AFa1bSDK.this.valueOf().afErrorLogForExcManagerOnly();
                if (afErrorLogForExcManagerOnly.afInfoLog()) {
                    afErrorLogForExcManagerOnly.values();
                    if (context != null && !AppsFlyerLib.getInstance().isStopped()) {
                        afErrorLogForExcManagerOnly.AFInAppEventType(context.getPackageName(), context.getPackageManager(), AFa1bSDK.this.valueOf());
                    }
                    afErrorLogForExcManagerOnly.AFKeystoreWrapper();
                } else {
                    AFLogger.afDebugLog("RD status is OFF");
                }
                AFa1bSDK.this.valueOf().afRDLog().AFKeystoreWrapper();
            }
        });
        int i21 = onConversionDataFail + 125;
        onAppOpenAttribution = i21 % 128;
        if (i21 % 2 == 0) {
            int i22 = 87 / 0;
        }
    }

    public final AFc1ySDK valueOf() {
        AFc1xSDK aFc1xSDK;
        int i10 = onConversionDataFail + 63;
        int i11 = i10 % 128;
        onAppOpenAttribution = i11;
        if (!(i10 % 2 == 0)) {
            aFc1xSDK = this.onDeepLinkingNative;
        } else {
            aFc1xSDK = this.onDeepLinkingNative;
            int i12 = 46 / 0;
        }
        int i13 = i11 + 105;
        onConversionDataFail = i13 % 128;
        int i14 = i13 % 2;
        return aFc1xSDK;
    }

    private Runnable AFKeystoreWrapper(AFf1lSDK aFf1lSDK) {
        int i10 = onConversionDataFail + 83;
        onAppOpenAttribution = i10 % 128;
        int i11 = i10 % 2;
        b bVar = new b(this, aFf1lSDK);
        int i12 = onConversionDataFail + 9;
        onAppOpenAttribution = i12 % 128;
        int i13 = i12 % 2;
        return bVar;
    }

    private static void values(String str, String str2) {
        int i10 = onAppOpenAttribution + 7;
        onConversionDataFail = i10 % 128;
        boolean z10 = true;
        if (!(i10 % 2 != 0)) {
            AppsFlyerProperties.getInstance().set(str, str2);
            int i11 = onAppOpenAttribution + 21;
            onConversionDataFail = i11 % 128;
            if (i11 % 2 != 0) {
                z10 = false;
            }
            if (!z10) {
                int i12 = 49 / 0;
                return;
            }
            return;
        }
        AppsFlyerProperties.getInstance().set(str, str2);
        throw null;
    }

    public final void valueOf(Context context, Intent intent) {
        AFf1eSDK aFf1eSDK = new AFf1eSDK(intent);
        if (aFf1eSDK.AFInAppEventParameterName("appsflyer_preinstall") != null) {
            int i10 = onConversionDataFail + 3;
            onAppOpenAttribution = i10 % 128;
            if ((i10 % 2 == 0 ? 31 : 'S') == 'S') {
                valueOf(aFf1eSDK.AFInAppEventParameterName("appsflyer_preinstall"));
            } else {
                valueOf(aFf1eSDK.AFInAppEventParameterName("appsflyer_preinstall"));
                throw null;
            }
        }
        AFLogger.afInfoLog("****** onReceive called *******");
        AppsFlyerProperties.getInstance();
        String AFInAppEventParameterName2 = aFf1eSDK.AFInAppEventParameterName("referrer");
        AFLogger.afInfoLog("Play store referrer: ".concat(String.valueOf(AFInAppEventParameterName2)));
        if (!(AFInAppEventParameterName2 == null)) {
            int i11 = onConversionDataFail + 95;
            onAppOpenAttribution = i11 % 128;
            int i12 = i11 % 2;
            AFKeystoreWrapper(context).values("referrer", AFInAppEventParameterName2);
            AppsFlyerProperties instance = AppsFlyerProperties.getInstance();
            instance.set("AF_REFERRER", AFInAppEventParameterName2);
            instance.AFKeystoreWrapper = AFInAppEventParameterName2;
            if (AppsFlyerProperties.getInstance().AFInAppEventParameterName()) {
                AFLogger.afInfoLog("onReceive: isLaunchCalled");
                values(context, AFe1fSDK.onReceive);
                AFInAppEventType(context, AFInAppEventParameterName2);
            }
        }
    }

    @VisibleForTesting
    @Nullable
    private String AFKeystoreWrapper(Context context, String str) {
        int i10 = onAppOpenAttribution + 71;
        int i11 = i10 % 128;
        onConversionDataFail = i11;
        int i12 = i10 % 2;
        if ((context == null ? 21 : '\"') != '\"') {
            int i13 = i11 + 123;
            onAppOpenAttribution = i13 % 128;
            if ((i13 % 2 == 0 ? '>' : 'D') != '>') {
                return null;
            }
            throw null;
        }
        AFInAppEventType(context);
        return valueOf().AFInAppEventParameterName().AFInAppEventParameterName(str);
    }

    private static void values(String str, boolean z10) {
        int i10 = onConversionDataFail + 17;
        onAppOpenAttribution = i10 % 128;
        int i11 = i10 % 2;
        AppsFlyerProperties.getInstance().set(str, z10);
        int i12 = onConversionDataFail + 93;
        onAppOpenAttribution = i12 % 128;
        if ((i12 % 2 == 0 ? '#' : '^') == '#') {
            int i13 = 22 / 0;
        }
    }

    private static void AFInAppEventType(JSONObject jSONObject) {
        String str;
        ArrayList arrayList = new ArrayList();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            try {
                JSONArray jSONArray = new JSONArray((String) jSONObject.get(keys.next()));
                int i10 = onConversionDataFail + 109;
                onAppOpenAttribution = i10 % 128;
                int i11 = i10 % 2;
                int i12 = 0;
                while (true) {
                    if (!(i12 < jSONArray.length())) {
                        break;
                    }
                    int i13 = onAppOpenAttribution + 31;
                    onConversionDataFail = i13 % 128;
                    int i14 = i13 % 2;
                    arrayList.add(Long.valueOf(jSONArray.getLong(i12)));
                    i12++;
                }
            } catch (JSONException e10) {
                AFLogger.afErrorLogForExcManagerOnly("error at timeStampArr", e10);
            }
        }
        Collections.sort(arrayList);
        Iterator<String> keys2 = jSONObject.keys();
        int i15 = onConversionDataFail + 73;
        onAppOpenAttribution = i15 % 128;
        int i16 = i15 % 2;
        loop2:
        while (true) {
            str = null;
            while (keys2.hasNext()) {
                int i17 = onConversionDataFail + 41;
                onAppOpenAttribution = i17 % 128;
                int i18 = i17 % 2;
                if (str != null) {
                    break loop2;
                }
                String next = keys2.next();
                try {
                    JSONArray jSONArray2 = new JSONArray((String) jSONObject.get(next));
                    int i19 = 0;
                    while (i19 < jSONArray2.length()) {
                        if (!(jSONArray2.getLong(i19) == ((Long) arrayList.get(0)).longValue() || jSONArray2.getLong(i19) == ((Long) arrayList.get(1)).longValue())) {
                            if (jSONArray2.getLong(i19) != ((Long) arrayList.get(arrayList.size() - 1)).longValue()) {
                                i19++;
                                str = next;
                            }
                        }
                    }
                    continue;
                } catch (JSONException e11) {
                    AFLogger.afErrorLogForExcManagerOnly("error at manageExtraReferrers", e11);
                }
            }
            break loop2;
        }
        if (str != null) {
            jSONObject.remove(str);
        }
    }

    private void values(Context context) {
        this.init = new HashMap();
        final long currentTimeMillis = System.currentTimeMillis();
        AnonymousClass2 r22 = new AFa1sSDK.AFa1zSDK() {
            public final void AFInAppEventType(String str) {
                AFa1bSDK.valueOf(AFa1bSDK.this).put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, str);
            }

            public final void values(String str, String str2, String str3) {
                if (str != null) {
                    AFLogger.afInfoLog("Facebook Deferred AppLink data received: ".concat(str));
                    AFa1bSDK.valueOf(AFa1bSDK.this).put("link", str);
                    if (str2 != null) {
                        AFa1bSDK.valueOf(AFa1bSDK.this).put("target_url", str2);
                    }
                    if (str3 != null) {
                        HashMap hashMap = new HashMap();
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put("promo_code", str3);
                        hashMap.put("deeplink_context", hashMap2);
                        AFa1bSDK.valueOf(AFa1bSDK.this).put("extras", hashMap);
                    }
                } else {
                    AFa1bSDK.valueOf(AFa1bSDK.this).put("link", "");
                }
                AFa1bSDK.valueOf(AFa1bSDK.this).put("ttr", String.valueOf(System.currentTimeMillis() - currentTimeMillis));
            }
        };
        try {
            Class.forName("com.facebook.FacebookSdk").getMethod("sdkInitialize", new Class[]{Context.class}).invoke((Object) null, new Object[]{context});
            Class<?> cls = Class.forName("com.facebook.applinks.AppLinkData");
            Class<?> cls2 = Class.forName("com.facebook.applinks.AppLinkData$CompletionHandler");
            Method method = cls.getMethod("fetchDeferredAppLinkData", new Class[]{Context.class, String.class, cls2});
            Object newProxyInstance = Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new InvocationHandler(cls, r22) {
                private /* synthetic */ Class AFInAppEventParameterName;
                private /* synthetic */ AFa1zSDK AFInAppEventType;

                {
                    this.AFInAppEventParameterName = r1;
                    this.AFInAppEventType = r2;
                }

                public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                    String str;
                    String str2;
                    String str3;
                    Bundle bundle;
                    if (method.getName().equals("onDeferredAppLinkDataFetched")) {
                        Object obj2 = objArr[0];
                        if (obj2 != null) {
                            Bundle cast = Bundle.class.cast(this.AFInAppEventParameterName.getMethod("getArgumentBundle", new Class[0]).invoke(this.AFInAppEventParameterName.cast(obj2), new Object[0]));
                            if (cast != null) {
                                str = cast.getString("com.facebook.platform.APPLINK_NATIVE_URL");
                                str3 = cast.getString("target_url");
                                Bundle bundle2 = cast.getBundle("extras");
                                if (bundle2 == null || (bundle = bundle2.getBundle("deeplink_context")) == null) {
                                    str2 = null;
                                } else {
                                    str2 = bundle.getString("promo_code");
                                }
                            } else {
                                str2 = null;
                                str = null;
                                str3 = null;
                            }
                            AFa1zSDK aFa1zSDK = this.AFInAppEventType;
                            if (aFa1zSDK != null) {
                                aFa1zSDK.values(str, str3, str2);
                            }
                        } else {
                            AFa1zSDK aFa1zSDK2 = this.AFInAppEventType;
                            if (aFa1zSDK2 != null) {
                                aFa1zSDK2.values((String) null, (String) null, (String) null);
                            }
                        }
                        return null;
                    }
                    AFa1zSDK aFa1zSDK3 = this.AFInAppEventType;
                    if (aFa1zSDK3 != null) {
                        aFa1zSDK3.AFInAppEventType("onDeferredAppLinkDataFetched invocation failed");
                    }
                    return null;
                }
            });
            String string = context.getString(context.getResources().getIdentifier("facebook_app_id", "string", context.getPackageName()));
            if ((TextUtils.isEmpty(string) ? 1 : ';') != ';') {
                int i10 = onAppOpenAttribution + 103;
                onConversionDataFail = i10 % 128;
                if ((i10 % 2 != 0 ? '*' : '-') != '*') {
                    r22.AFInAppEventType("Facebook app id not defined in resources");
                } else {
                    r22.AFInAppEventType("Facebook app id not defined in resources");
                    throw null;
                }
            } else {
                method.invoke((Object) null, new Object[]{context, string, newProxyInstance});
                int i11 = onAppOpenAttribution + 53;
                onConversionDataFail = i11 % 128;
                int i12 = i11 % 2;
            }
        } catch (NoSuchMethodException e10) {
            AFLogger.afErrorLogForExcManagerOnly("FB method missing error", e10);
            r22.AFInAppEventType(e10.toString());
        } catch (InvocationTargetException e11) {
            AFLogger.afErrorLogForExcManagerOnly("FB invocation error", e11);
            r22.AFInAppEventType(e11.toString());
        } catch (ClassNotFoundException e12) {
            AFLogger.afErrorLogForExcManagerOnly("FB class missing error", e12);
            r22.AFInAppEventType(e12.toString());
        } catch (IllegalAccessException e13) {
            AFLogger.afErrorLogForExcManagerOnly("FB illegal access", e13);
            r22.AFInAppEventType(e13.toString());
        }
    }

    public final void setUserEmails(AppsFlyerProperties.EmailsCryptType emailsCryptType, String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length + 1);
        arrayList.add(emailsCryptType.toString());
        arrayList.addAll(Arrays.asList(strArr));
        valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("setUserEmails", (String[]) arrayList.toArray(new String[(strArr.length + 1)]));
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.EMAIL_CRYPT_TYPE, emailsCryptType.getValue());
        HashMap hashMap = new HashMap();
        String str = null;
        ArrayList arrayList2 = new ArrayList();
        int length = strArr.length;
        int i10 = 0;
        while (true) {
            if ((i10 < length ? 'A' : 1) != 'A') {
                hashMap.put(str, arrayList2);
                AppsFlyerProperties.getInstance().setUserEmails(new JSONObject(hashMap).toString());
                return;
            }
            int i11 = onConversionDataFail + 121;
            onAppOpenAttribution = i11 % 128;
            int i12 = i11 % 2;
            String str2 = strArr[i10];
            if (AnonymousClass1.AFInAppEventType[emailsCryptType.ordinal()] != 2) {
                arrayList2.add(AFc1rSDK.values(str2));
                str = "sha256_el_arr";
            } else {
                arrayList2.add(str2);
                str = "plain_el_arr";
            }
            i10++;
            int i13 = onAppOpenAttribution + 99;
            onConversionDataFail = i13 % 128;
            int i14 = i13 % 2;
        }
    }

    public final AFb1fSDK AFKeystoreWrapper(Context context) {
        int i10 = onConversionDataFail + 113;
        onAppOpenAttribution = i10 % 128;
        if (!(i10 % 2 == 0)) {
            AFInAppEventType(context);
            AFb1fSDK AFKeystoreWrapper2 = valueOf().AFKeystoreWrapper();
            int i11 = onAppOpenAttribution + 41;
            onConversionDataFail = i11 % 128;
            int i12 = i11 % 2;
            return AFKeystoreWrapper2;
        }
        AFInAppEventType(context);
        valueOf().AFKeystoreWrapper();
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0034, code lost:
        if (r1 != 8) goto L_0x0036;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0039, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0020, code lost:
        if ((r3 instanceof android.app.Activity) != false) goto L_0x0036;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void AFInAppEventParameterName(android.content.Context r3, java.util.Map<java.lang.String, java.lang.Object> r4, com.appsflyer.internal.AFa1tSDK r5) {
        /*
            r2 = this;
            int r0 = onAppOpenAttribution
            int r0 = r0 + 117
            int r1 = r0 % 128
            onConversionDataFail = r1
            int r0 = r0 % 2
            r1 = 18
            if (r0 == 0) goto L_0x0010
            r0 = 7
            goto L_0x0012
        L_0x0010:
            r0 = 18
        L_0x0012:
            if (r0 == r1) goto L_0x0025
            r2.AFInAppEventType((android.content.Context) r3)
            r5.valueOf(r4)
            boolean r4 = r3 instanceof android.app.Activity
            r0 = 90
            int r0 = r0 / 0
            if (r4 == 0) goto L_0x0039
            goto L_0x0036
        L_0x0023:
            r3 = move-exception
            throw r3
        L_0x0025:
            r2.AFInAppEventType((android.content.Context) r3)
            r5.valueOf(r4)
            boolean r4 = r3 instanceof android.app.Activity
            r0 = 8
            if (r4 == 0) goto L_0x0032
            goto L_0x0034
        L_0x0032:
            r1 = 8
        L_0x0034:
            if (r1 == r0) goto L_0x0039
        L_0x0036:
            android.app.Activity r3 = (android.app.Activity) r3
            goto L_0x003a
        L_0x0039:
            r3 = 0
        L_0x003a:
            r2.AFInAppEventType((com.appsflyer.internal.AFa1tSDK) r5, (android.app.Activity) r3)
            int r3 = onAppOpenAttribution
            int r3 = r3 + 91
            int r4 = r3 % 128
            onConversionDataFail = r4
            int r3 = r3 % 2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1bSDK.AFInAppEventParameterName(android.content.Context, java.util.Map, com.appsflyer.internal.AFa1tSDK):void");
    }

    private boolean AFLogger() {
        int i10 = onConversionDataFail;
        int i11 = i10 + 37;
        onAppOpenAttribution = i11 % 128;
        if (i11 % 2 != 0) {
            Map<String, Object> map = this.init;
            if (map != null) {
                int i12 = i10 + 9;
                onAppOpenAttribution = i12 % 128;
                int i13 = i12 % 2;
                if (!map.isEmpty()) {
                    int i14 = onAppOpenAttribution + 35;
                    onConversionDataFail = i14 % 128;
                    int i15 = i14 % 2;
                    return true;
                }
            }
            return false;
        }
        throw null;
    }

    private int AFKeystoreWrapper(AFb1fSDK aFb1fSDK, boolean z10) {
        int i10 = onConversionDataFail + 15;
        onAppOpenAttribution = i10 % 128;
        if ((i10 % 2 == 0 ? '<' : 15) == 15) {
            return AFInAppEventType(aFb1fSDK, "appsFlyerInAppEventCount", z10);
        }
        AFInAppEventType(aFb1fSDK, "appsFlyerInAppEventCount", z10);
        throw null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String afDebugLog(Context context) {
        int i10 = onAppOpenAttribution + 59;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        String attributionId = getAttributionId(context);
        int i12 = onAppOpenAttribution + 105;
        onConversionDataFail = i12 % 128;
        if (i12 % 2 == 0) {
            return attributionId;
        }
        throw null;
    }

    @VisibleForTesting
    private void AFInAppEventParameterName(Context context, String str, Map<String, Object> map, String str2, String str3) {
        AFa1tSDK aFa1tSDK;
        if ((str != null ? '3' : 'G') != 'G') {
            int i10 = onConversionDataFail + 11;
            onAppOpenAttribution = i10 % 128;
            if ((i10 % 2 == 0 ? (char) 23 : 17) != 17) {
                str.trim().isEmpty();
                throw null;
            } else if (!str.trim().isEmpty()) {
                aFa1tSDK = new AFe1cSDK();
                AFInAppEventType(context);
                aFa1tSDK.afErrorLog = str;
                aFa1tSDK.AFInAppEventType = map;
                aFa1tSDK.afRDLog = str2;
                aFa1tSDK.AFInAppEventParameterName = str3;
                AFInAppEventParameterName(aFa1tSDK);
            }
        }
        aFa1tSDK = new AFe1dSDK();
        int i11 = onConversionDataFail + 13;
        onAppOpenAttribution = i11 % 128;
        int i12 = i11 % 2;
        AFInAppEventType(context);
        aFa1tSDK.afErrorLog = str;
        aFa1tSDK.AFInAppEventType = map;
        aFa1tSDK.afRDLog = str2;
        aFa1tSDK.AFInAppEventParameterName = str3;
        AFInAppEventParameterName(aFa1tSDK);
    }

    public final void valueOf(Context context, String str) {
        JSONArray jSONArray;
        JSONObject jSONObject;
        JSONArray jSONArray2;
        int i10 = onConversionDataFail + 65;
        onAppOpenAttribution = i10 % 128;
        if (i10 % 2 != 0) {
            AFLogger.afDebugLog("received a new (extra) referrer: ".concat(String.valueOf(str)));
            try {
                long currentTimeMillis = System.currentTimeMillis();
                String AFKeystoreWrapper2 = AFKeystoreWrapper(context).AFKeystoreWrapper("extraReferrers", (String) null);
                if (AFKeystoreWrapper2 == null) {
                    jSONObject = new JSONObject();
                    jSONArray = new JSONArray();
                } else {
                    JSONObject jSONObject2 = new JSONObject(AFKeystoreWrapper2);
                    if (jSONObject2.has(str)) {
                        jSONArray2 = new JSONArray((String) jSONObject2.get(str));
                    } else {
                        jSONArray2 = new JSONArray();
                    }
                    JSONObject jSONObject3 = jSONObject2;
                    jSONArray = jSONArray2;
                    jSONObject = jSONObject3;
                }
                if (!(((long) jSONArray.length()) >= 5)) {
                    int i11 = onAppOpenAttribution + 105;
                    onConversionDataFail = i11 % 128;
                    if ((i11 % 2 != 0 ? 'D' : 14) != 14) {
                        jSONArray.put(currentTimeMillis);
                        int i12 = 79 / 0;
                    } else {
                        jSONArray.put(currentTimeMillis);
                    }
                }
                if (((long) jSONObject.length()) >= 4) {
                    int i13 = onAppOpenAttribution + 75;
                    onConversionDataFail = i13 % 128;
                    int i14 = i13 % 2;
                    AFInAppEventType(jSONObject);
                }
                jSONObject.put(str, jSONArray.toString());
                AFKeystoreWrapper(context).values("extraReferrers", jSONObject.toString());
            } catch (JSONException e10) {
                AFLogger.afErrorLogForExcManagerOnly("error at addReferrer", e10);
            }
        } else {
            AFLogger.afDebugLog("received a new (extra) referrer: ".concat(String.valueOf(str)));
            System.currentTimeMillis();
            AFKeystoreWrapper(context).AFKeystoreWrapper("extraReferrers", (String) null);
            try {
                throw null;
            } catch (Throwable th2) {
                StringBuilder sb2 = new StringBuilder("Couldn't save referrer - ");
                sb2.append(str);
                sb2.append(": ");
                AFLogger.afErrorLog(sb2.toString(), th2);
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void AFInAppEventType(AFc1ySDK aFc1ySDK) {
        int i10 = onConversionDataFail + 57;
        onAppOpenAttribution = i10 % 128;
        int i11 = i10 % 2;
        aFc1ySDK.AppsFlyer2dXConversionCallback().values();
        int i12 = onAppOpenAttribution + 45;
        onConversionDataFail = i12 % 128;
        if (!(i12 % 2 == 0)) {
            throw null;
        }
    }

    public static Map<String, Object> AFInAppEventParameterName(Map<String, Object> map) {
        Map<String, Object> map2;
        if (map.containsKey("meta")) {
            int i10 = onAppOpenAttribution + 91;
            onConversionDataFail = i10 % 128;
            int i11 = i10 % 2;
            map2 = (Map) map.get("meta");
        } else {
            HashMap hashMap = new HashMap();
            map.put("meta", hashMap);
            map2 = hashMap;
        }
        int i12 = onAppOpenAttribution + 89;
        onConversionDataFail = i12 % 128;
        int i13 = i12 % 2;
        return map2;
    }

    private static boolean AFInAppEventType(String str) {
        int i10 = onAppOpenAttribution + 97;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        boolean z10 = AppsFlyerProperties.getInstance().getBoolean(str, false);
        int i12 = onConversionDataFail + 15;
        onAppOpenAttribution = i12 % 128;
        if ((i12 % 2 == 0 ? '<' : '>') == '>') {
            return z10;
        }
        int i13 = 42 / 0;
        return z10;
    }

    public static String AFInAppEventType() {
        String str;
        int i10 = onConversionDataFail + 15;
        onAppOpenAttribution = i10 % 128;
        if (!(i10 % 2 == 0)) {
            str = AFKeystoreWrapper(AppsFlyerProperties.APP_USER_ID);
        } else {
            str = AFKeystoreWrapper(AppsFlyerProperties.APP_USER_ID);
            int i11 = 2 / 0;
        }
        int i12 = onAppOpenAttribution + 17;
        onConversionDataFail = i12 % 128;
        int i13 = i12 % 2;
        return str;
    }

    private void AFInAppEventType(Context context, String str, Map<String, Object> map) {
        Activity activity;
        AFe1cSDK aFe1cSDK = new AFe1cSDK();
        aFe1cSDK.afErrorLog = str;
        aFe1cSDK.AFInAppEventType = map;
        if (!(!(context instanceof Activity))) {
            activity = (Activity) context;
            int i10 = onAppOpenAttribution + 123;
            onConversionDataFail = i10 % 128;
            int i11 = i10 % 2;
        } else {
            activity = null;
        }
        AFInAppEventType((AFa1tSDK) aFe1cSDK, activity);
        int i12 = onConversionDataFail + 71;
        onAppOpenAttribution = i12 % 128;
        int i13 = i12 % 2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004b, code lost:
        if ((r0.AFInAppEventType() ? (char) 22 : 3) != 22) goto L_0x0066;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002b, code lost:
        if ((r0.AFInAppEventType() ? '\'' : 21) != '\'') goto L_0x0066;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void values(android.content.Context r4, com.appsflyer.internal.AFe1fSDK r5) {
        /*
            r3 = this;
            int r0 = onConversionDataFail
            int r0 = r0 + 15
            int r1 = r0 % 128
            onAppOpenAttribution = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0030
            r3.AFInAppEventType((android.content.Context) r4)
            com.appsflyer.internal.AFc1ySDK r0 = r3.valueOf()
            com.appsflyer.internal.AFe1hSDK r0 = r0.afErrorLog()
            com.appsflyer.internal.AFe1kSDK r4 = com.appsflyer.internal.AFa1uSDK.AFKeystoreWrapper((android.content.Context) r4)
            boolean r1 = r0.AFInAppEventType()
            r2 = 6
            int r2 = r2 / 0
            r2 = 39
            if (r1 == 0) goto L_0x0029
            r1 = 39
            goto L_0x002b
        L_0x0029:
            r1 = 21
        L_0x002b:
            if (r1 == r2) goto L_0x004e
            goto L_0x0066
        L_0x002e:
            r4 = move-exception
            throw r4
        L_0x0030:
            r3.AFInAppEventType((android.content.Context) r4)
            com.appsflyer.internal.AFc1ySDK r0 = r3.valueOf()
            com.appsflyer.internal.AFe1hSDK r0 = r0.afErrorLog()
            com.appsflyer.internal.AFe1kSDK r4 = com.appsflyer.internal.AFa1uSDK.AFKeystoreWrapper((android.content.Context) r4)
            boolean r1 = r0.AFInAppEventType()
            r2 = 22
            if (r1 == 0) goto L_0x004a
            r1 = 22
            goto L_0x004b
        L_0x004a:
            r1 = 3
        L_0x004b:
            if (r1 == r2) goto L_0x004e
            goto L_0x0066
        L_0x004e:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r0.AFInAppEventParameterName
            java.lang.String r5 = r5.toString()
            java.lang.String r2 = "api_name"
            r1.put(r2, r5)
            r0.values(r4)
            int r4 = onConversionDataFail
            int r4 = r4 + 105
            int r5 = r4 % 128
            onAppOpenAttribution = r5
            int r4 = r4 % 2
        L_0x0066:
            r0.AFKeystoreWrapper()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1bSDK.values(android.content.Context, com.appsflyer.internal.AFe1fSDK):void");
    }

    private int AFInAppEventParameterName(AFb1fSDK aFb1fSDK) {
        int i10 = onAppOpenAttribution + 101;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        int AFInAppEventType2 = AFInAppEventType(aFb1fSDK, "appsFlyerAdRevenueCount", true);
        int i12 = onConversionDataFail + 61;
        onAppOpenAttribution = i12 % 128;
        int i13 = i12 % 2;
        return AFInAppEventType2;
    }

    private static String AFInAppEventParameterName(String str) {
        int i10 = onAppOpenAttribution + 75;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        int indexOf = str.indexOf(63);
        if (indexOf != -1) {
            return str.substring(indexOf);
        }
        int i12 = onConversionDataFail + 1;
        int i13 = i12 % 128;
        onAppOpenAttribution = i13;
        int i14 = i12 % 2;
        int i15 = i13 + 17;
        onConversionDataFail = i15 % 128;
        int i16 = i15 % 2;
        return "";
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final void AFInAppEventType(@NonNull AFa1tSDK aFa1tSDK, @Nullable Activity activity) {
        AFInAppEventParameterName(aFa1tSDK, activity);
        boolean z10 = true;
        if (valueOf().getLevel().values == null) {
            int i10 = onAppOpenAttribution + 71;
            onConversionDataFail = i10 % 128;
            if ((i10 % 2 != 0 ? '\"' : '.') == '.') {
                AFLogger.afWarnLog("[LogEvent/Launch] AppsFlyer's SDK cannot send any event without providing DevKey.");
                AppsFlyerRequestListener appsFlyerRequestListener = aFa1tSDK.AFKeystoreWrapper;
                if (appsFlyerRequestListener != null) {
                    appsFlyerRequestListener.onError(41, "No dev key");
                }
                int i11 = onAppOpenAttribution + 19;
                onConversionDataFail = i11 % 128;
                if ((i11 % 2 != 0 ? '&' : 'W') != 'W') {
                    int i12 = 24 / 0;
                    return;
                }
                return;
            }
            AFLogger.afWarnLog("[LogEvent/Launch] AppsFlyer's SDK cannot send any event without providing DevKey.");
            AppsFlyerRequestListener appsFlyerRequestListener2 = aFa1tSDK.AFKeystoreWrapper;
            throw null;
        }
        String referrer = AppsFlyerProperties.getInstance().getReferrer(valueOf().AFKeystoreWrapper());
        if (referrer == null) {
            referrer = "";
        }
        aFa1tSDK.afRDLog = referrer;
        AFInAppEventParameterName(aFa1tSDK);
        int i13 = onConversionDataFail + 125;
        onAppOpenAttribution = i13 % 128;
        if (i13 % 2 == 0) {
            z10 = false;
        }
        if (!z10) {
            int i14 = 88 / 0;
        }
    }

    public static boolean AFInAppEventParameterName(Context context) {
        int i10 = onAppOpenAttribution + 45;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        try {
            if (!(GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) != 0)) {
                return true;
            }
            int i12 = onAppOpenAttribution + 29;
            onConversionDataFail = i12 % 128;
            int i13 = i12 % 2;
            try {
                context.getPackageManager().getPackageInfo("com.google.android.gms", 0);
                return true;
            } catch (PackageManager.NameNotFoundException e10) {
                AFLogger.afErrorLog("WARNING:  Google Play Services is unavailable. ", e10);
                return false;
            }
        } catch (Throwable th2) {
            AFLogger.afErrorLog("WARNING:  Google play services is unavailable. ", th2);
        }
    }

    private void AFInAppEventParameterName(@NonNull AFa1tSDK aFa1tSDK, @Nullable Activity activity) {
        int i10 = onAppOpenAttribution + 89;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        AFf1rSDK init2 = valueOf().init();
        aFa1tSDK.AFInAppEventParameterName = init2.AFKeystoreWrapper(activity);
        aFa1tSDK.afDebugLog = init2.valueOf(activity);
        int i12 = onAppOpenAttribution + 71;
        onConversionDataFail = i12 % 128;
        int i13 = i12 % 2;
    }

    private void values(AppsFlyerConversionListener appsFlyerConversionListener) {
        int i10 = onConversionDataFail + 41;
        onAppOpenAttribution = i10 % 128;
        if ((i10 % 2 == 0 ? '_' : '2') == '_') {
            throw null;
        } else if (appsFlyerConversionListener != null) {
            this.AFKeystoreWrapper = appsFlyerConversionListener;
            int i11 = onConversionDataFail + 27;
            onAppOpenAttribution = i11 % 128;
            if (!(i11 % 2 != 0)) {
                throw null;
            }
        }
    }

    public static String valueOf(SimpleDateFormat simpleDateFormat, long j10) {
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String format = simpleDateFormat.format(new Date(j10));
        int i10 = onAppOpenAttribution + 15;
        onConversionDataFail = i10 % 128;
        if (!(i10 % 2 != 0)) {
            return format;
        }
        throw null;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final Map<String, Object> values(AFa1tSDK aFa1tSDK) {
        String str;
        Context context = valueOf().afWarnLog().values;
        AFb1fSDK AFKeystoreWrapper2 = AFKeystoreWrapper(context);
        AFe1rSDK AFLogger2 = valueOf().AFLogger();
        boolean AFInAppEventParameterName2 = aFa1tSDK.AFInAppEventParameterName();
        Map<String, Object> map = aFa1tSDK.values;
        AFa1eSDK.AFInAppEventType(context, map);
        Boolean bool = AFa1eSDK.AFInAppEventParameterName;
        boolean z10 = false;
        if (bool != null) {
            int i10 = onConversionDataFail + 59;
            onAppOpenAttribution = i10 % 128;
            int i11 = i10 % 2;
            if (!bool.booleanValue()) {
                AFInAppEventParameterName(map).put("ad_ids_disabled", Boolean.TRUE);
            }
        }
        long time = new Date().getTime();
        Object[] objArr = new Object[1];
        AFInAppEventType((String) null, "", (int[]) null, TextUtils.lastIndexOf("", '0', 0, 0) + 128, objArr);
        map.put(((String) objArr[0]).intern(), Long.toString(time));
        try {
            if (!isStopped()) {
                StringBuilder sb2 = new StringBuilder("******* sendTrackingWithEvent: ");
                if (AFInAppEventParameterName2) {
                    str = "Launch";
                } else {
                    str = aFa1tSDK.afErrorLog;
                }
                sb2.append(str);
                AFLogger.afInfoLog(sb2.toString());
            } else {
                AFLogger.afInfoLog("Reporting has been stopped");
            }
            valueOf().AppsFlyer2dXConversionCallback().AFInAppEventParameterName();
            afErrorLog(context);
            AppsFlyerProperties instance = AppsFlyerProperties.getInstance();
            String str2 = valueOf().getLevel().values;
            if (str2 != null) {
                int i12 = onAppOpenAttribution + 39;
                onConversionDataFail = i12 % 128;
                int i13 = i12 % 2;
                if (str2.length() != 0) {
                    AFLogger2.AFInAppEventParameterName(aFa1tSDK, this.onInstallConversionFailureNative, this.onResponseErrorNative);
                    AFLogger2.AFKeystoreWrapper(map, this.afDebugLog);
                    AFLogger2.AFKeystoreWrapper(map, isPreInstalledApp(context), new c(this, context));
                    if (AFInAppEventParameterName2) {
                        AFLogger2.AFInAppEventParameterName(map, this.AFVersionDeclaration);
                        this.AFVersionDeclaration = null;
                        AFLogger2.AFInAppEventParameterName(aFa1tSDK);
                    }
                    AFLogger2.AFKeystoreWrapper(map);
                    int values2 = values(AFKeystoreWrapper2, AFInAppEventParameterName2);
                    if ((aFa1tSDK.afErrorLog != null ? '*' : 9) == '*') {
                        z10 = true;
                    }
                    int AFKeystoreWrapper3 = AFKeystoreWrapper(AFKeystoreWrapper2, z10);
                    if (AFInAppEventParameterName2 && values2 == 1) {
                        instance.values = true;
                    }
                    AFLogger2.values(map, values2, AFKeystoreWrapper3);
                    AFLogger2.AFInAppEventType(aFa1tSDK, values2, this.afRDLog);
                    return map;
                }
            }
            AFLogger.afInfoLog("AppsFlyer dev key is missing!!! Please use  AppsFlyerLib.getInstance().setAppsFlyerKey(...) to set it. ");
            AFLogger.afInfoLog("AppsFlyer will not track this event.");
            int i14 = onConversionDataFail + 101;
            onAppOpenAttribution = i14 % 128;
            int i15 = i14 % 2;
            return null;
        } catch (Throwable th2) {
            AFLogger.afErrorLog(th2.getLocalizedMessage(), th2, true);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00dc, code lost:
        if (r13 != false) goto L_0x0187;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00e3, code lost:
        if (r13 != false) goto L_0x0187;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00f5, code lost:
        if (r4 == null) goto L_0x00ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00fd, code lost:
        if (r4 == null) goto L_0x00ff;
     */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x01d5  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x023a  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x0256  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x0262  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void valueOf(com.appsflyer.internal.AFa1tSDK r17) {
        /*
            r16 = this;
            r1 = r16
            r0 = r17
            com.appsflyer.internal.AFc1ySDK r2 = r16.valueOf()
            com.appsflyer.internal.AFc1zSDK r2 = r2.afWarnLog()
            android.content.Context r2 = r2.values
            r3 = 0
            r4 = 59
            r5 = 2
            if (r2 != 0) goto L_0x0032
            int r0 = onAppOpenAttribution
            int r0 = r0 + r4
            int r2 = r0 % 128
            onConversionDataFail = r2
            int r0 = r0 % r5
            if (r0 == 0) goto L_0x0021
            r0 = 59
            goto L_0x0023
        L_0x0021:
            r0 = 82
        L_0x0023:
            java.lang.String r2 = "sendWithEvent - got null context. skipping event/launch."
            if (r0 == r4) goto L_0x002b
            com.appsflyer.AFLogger.afDebugLog(r2)
            return
        L_0x002b:
            com.appsflyer.AFLogger.afDebugLog(r2)
            throw r3     // Catch:{ all -> 0x002f }
        L_0x002f:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x0032:
            com.appsflyer.internal.AFb1fSDK r6 = r1.AFKeystoreWrapper((android.content.Context) r2)
            com.appsflyer.AppsFlyerProperties r7 = com.appsflyer.AppsFlyerProperties.getInstance()
            r7.saveProperties(r6)
            com.appsflyer.internal.AFc1ySDK r7 = r16.valueOf()
            com.appsflyer.internal.AFe1pSDK r7 = r7.getLevel()
            boolean r7 = r7.AFKeystoreWrapper()
            if (r7 != 0) goto L_0x0064
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "sendWithEvent from activity: "
            r7.<init>(r8)
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getName()
            r7.append(r2)
            java.lang.String r2 = r7.toString()
            com.appsflyer.AFLogger.afInfoLog(r2)
        L_0x0064:
            boolean r2 = r17.AFInAppEventParameterName()
            java.util.Map r7 = r16.values((com.appsflyer.internal.AFa1tSDK) r17)
            com.appsflyer.attribution.AppsFlyerRequestListener r8 = r0.AFKeystoreWrapper
            java.lang.String r9 = "No dev key"
            r10 = 41
            if (r7 != 0) goto L_0x008a
            r0 = 3
            if (r8 == 0) goto L_0x007a
            r2 = 9
            goto L_0x007b
        L_0x007a:
            r2 = 3
        L_0x007b:
            if (r2 == r0) goto L_0x0080
            r8.onError(r10, r9)
        L_0x0080:
            int r0 = onAppOpenAttribution
            int r0 = r0 + 15
            int r2 = r0 % 128
            onConversionDataFail = r2
            int r0 = r0 % r5
            return
        L_0x008a:
            java.lang.String r11 = "appsflyerKey"
            java.lang.Object r11 = r7.get(r11)
            java.lang.String r11 = (java.lang.String) r11
            if (r11 == 0) goto L_0x026a
            int r11 = r11.length()
            r12 = 88
            if (r11 != 0) goto L_0x009f
            r11 = 88
            goto L_0x00a1
        L_0x009f:
            r11 = 21
        L_0x00a1:
            if (r11 == r12) goto L_0x026a
            boolean r8 = r16.isStopped()
            if (r8 != 0) goto L_0x00ae
            java.lang.String r8 = "AppsFlyerLib.sendWithEvent"
            com.appsflyer.AFLogger.afInfoLog(r8)
        L_0x00ae:
            r8 = 0
            int r6 = r1.values((com.appsflyer.internal.AFb1fSDK) r6, (boolean) r8)
            com.appsflyer.internal.AFg1wSDK r9 = new com.appsflyer.internal.AFg1wSDK
            com.appsflyer.internal.AFc1ySDK r10 = r16.valueOf()
            com.appsflyer.internal.AFb1gSDK r10 = r10.AFInAppEventParameterName()
            r9.<init>(r10)
            boolean r10 = r17.AFInAppEventParameterName()
            boolean r11 = r0 instanceof com.appsflyer.internal.AFe1jSDK
            boolean r12 = r0 instanceof com.appsflyer.internal.AFe1gSDK
            boolean r13 = r0 instanceof com.appsflyer.internal.AFe1eSDK
            boolean r14 = r0 instanceof com.appsflyer.internal.AFe1iSDK
            if (r14 != 0) goto L_0x0187
            int r14 = onAppOpenAttribution
            int r14 = r14 + 73
            int r15 = r14 % 128
            onConversionDataFail = r15
            int r14 = r14 % r5
            if (r14 == 0) goto L_0x00e3
            r14 = 94
            int r14 = r14 / r8
            if (r13 == 0) goto L_0x00e7
            goto L_0x0187
        L_0x00e0:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x00e3:
            if (r13 == 0) goto L_0x00e7
            goto L_0x0187
        L_0x00e7:
            if (r12 == 0) goto L_0x0109
            int r15 = r15 + r4
            int r4 = r15 % 128
            onAppOpenAttribution = r4
            int r15 = r15 % r5
            if (r15 != 0) goto L_0x00fb
            java.lang.String r4 = com.appsflyer.internal.AFg1wSDK.onInstallConversionDataLoadedNative
            r10 = 3
            int r10 = r10 / r8
            if (r4 != 0) goto L_0x0198
            goto L_0x00ff
        L_0x00f8:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x00fb:
            java.lang.String r4 = com.appsflyer.internal.AFg1wSDK.onInstallConversionDataLoadedNative
            if (r4 != 0) goto L_0x0198
        L_0x00ff:
            com.appsflyer.internal.AFg1xSDK r4 = r9.valueOf
            java.lang.String r10 = com.appsflyer.internal.AFg1wSDK.AFKeystoreWrapper
            java.lang.String r4 = r4.AFInAppEventParameterName(r10)
            goto L_0x0198
        L_0x0109:
            if (r11 == 0) goto L_0x012b
            java.lang.String r4 = com.appsflyer.internal.AFg1wSDK.onAppOpenAttributionNative
            r10 = 65
            if (r4 != 0) goto L_0x0114
            r12 = 83
            goto L_0x0116
        L_0x0114:
            r12 = 65
        L_0x0116:
            if (r12 == r10) goto L_0x0120
            com.appsflyer.internal.AFg1xSDK r4 = r9.valueOf
            java.lang.String r10 = com.appsflyer.internal.AFg1wSDK.values
            java.lang.String r4 = r4.AFInAppEventParameterName(r10)
        L_0x0120:
            int r10 = onAppOpenAttribution
            int r10 = r10 + 47
            int r12 = r10 % 128
            onConversionDataFail = r12
            int r10 = r10 % r5
            goto L_0x0198
        L_0x012b:
            if (r10 == 0) goto L_0x012f
            r4 = 1
            goto L_0x0130
        L_0x012f:
            r4 = 0
        L_0x0130:
            if (r4 == 0) goto L_0x017a
            com.appsflyer.internal.AFb1gSDK r4 = r9.AFInAppEventType
            com.appsflyer.internal.AFb1fSDK r4 = r4.valueOf
            java.lang.String r10 = "appsFlyerCount"
            int r4 = r4.values((java.lang.String) r10, (int) r8)
            if (r4 >= r5) goto L_0x0154
            java.lang.String r4 = com.appsflyer.internal.AFg1wSDK.init
            if (r4 != 0) goto L_0x0198
            int r4 = onConversionDataFail
            int r4 = r4 + 29
            int r10 = r4 % 128
            onAppOpenAttribution = r10
            int r4 = r4 % r5
            com.appsflyer.internal.AFg1xSDK r4 = r9.valueOf
            java.lang.String r10 = com.appsflyer.internal.AFg1wSDK.afDebugLog
            java.lang.String r4 = r4.AFInAppEventParameterName(r10)
            goto L_0x0198
        L_0x0154:
            java.lang.String r4 = com.appsflyer.internal.AFg1wSDK.onInstallConversionFailureNative
            if (r4 != 0) goto L_0x0198
            int r4 = onConversionDataFail
            int r4 = r4 + 105
            int r10 = r4 % 128
            onAppOpenAttribution = r10
            int r4 = r4 % r5
            if (r4 != 0) goto L_0x0171
            com.appsflyer.internal.AFg1xSDK r4 = r9.valueOf
            java.lang.String r10 = com.appsflyer.internal.AFg1wSDK.AFLogger
            java.lang.String r4 = r4.AFInAppEventParameterName(r10)
            r10 = 7
            int r10 = r10 / r8
            goto L_0x0198
        L_0x016e:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x0171:
            com.appsflyer.internal.AFg1xSDK r4 = r9.valueOf
            java.lang.String r10 = com.appsflyer.internal.AFg1wSDK.AFLogger
            java.lang.String r4 = r4.AFInAppEventParameterName(r10)
            goto L_0x0198
        L_0x017a:
            java.lang.String r4 = com.appsflyer.internal.AFg1wSDK.onAttributionFailureNative
            if (r4 != 0) goto L_0x0198
            com.appsflyer.internal.AFg1xSDK r4 = r9.valueOf
            java.lang.String r10 = com.appsflyer.internal.AFg1wSDK.afErrorLog
            java.lang.String r4 = r4.AFInAppEventParameterName(r10)
            goto L_0x0198
        L_0x0187:
            java.lang.String r4 = com.appsflyer.internal.AFg1wSDK.AppsFlyer2dXConversionCallback
            if (r4 != 0) goto L_0x018d
            r10 = 1
            goto L_0x018e
        L_0x018d:
            r10 = 0
        L_0x018e:
            if (r10 == 0) goto L_0x0198
            com.appsflyer.internal.AFg1xSDK r4 = r9.valueOf
            java.lang.String r10 = com.appsflyer.internal.AFg1wSDK.AFInAppEventParameterName
            java.lang.String r4 = r4.AFInAppEventParameterName(r10)
        L_0x0198:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r4)
            com.appsflyer.internal.AFb1gSDK r4 = r9.AFInAppEventType
            com.appsflyer.internal.AFc1zSDK r4 = r4.values
            android.content.Context r4 = r4.values
            java.lang.String r4 = r4.getPackageName()
            r10.append(r4)
            java.lang.String r4 = r10.toString()
            java.lang.String r4 = com.appsflyer.internal.AFg1wSDK.AFInAppEventType((java.lang.String) r4, (boolean) r11)
            java.lang.String r4 = r9.AFInAppEventParameterName(r4)
            r1.AFInAppEventType((java.util.Map<java.lang.String, java.lang.Object>) r7)
            com.appsflyer.internal.AFa1eSDK r9 = new com.appsflyer.internal.AFa1eSDK
            com.appsflyer.internal.AFc1ySDK r10 = r16.valueOf()
            com.appsflyer.internal.AFa1tSDK r0 = r0.values((java.lang.String) r4)
            com.appsflyer.internal.AFa1tSDK r0 = r0.valueOf(r7)
            com.appsflyer.internal.AFa1tSDK r0 = r0.values((int) r6)
            java.util.Map<java.lang.String, java.lang.Object> r4 = r1.init
            r9.<init>(r10, r0, r4)
            if (r2 == 0) goto L_0x024c
            com.appsflyer.internal.AFf1jSDK[] r0 = r16.getLevel()
            int r2 = r0.length
            r4 = 0
            r6 = 0
        L_0x01dc:
            if (r4 >= r2) goto L_0x0202
            r7 = r0[r4]
            com.appsflyer.internal.AFf1jSDK$AFa1vSDK r10 = r7.afDebugLog
            com.appsflyer.internal.AFf1jSDK$AFa1vSDK r11 = com.appsflyer.internal.AFf1jSDK.AFa1vSDK.STARTED
            if (r10 != r11) goto L_0x01ff
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r10 = "Failed to get "
            r6.<init>(r10)
            java.lang.String r7 = r7.values
            r6.append(r7)
            java.lang.String r7 = " referrer, wait ..."
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.appsflyer.AFLogger.afDebugLog(r6)
            r6 = 1
        L_0x01ff:
            int r4 = r4 + 1
            goto L_0x01dc
        L_0x0202:
            boolean r0 = r1.onInstallConversionDataLoadedNative
            r2 = 28
            if (r0 == 0) goto L_0x020b
            r0 = 28
            goto L_0x020d
        L_0x020b:
            r0 = 89
        L_0x020d:
            if (r0 == r2) goto L_0x0210
            goto L_0x022b
        L_0x0210:
            int r0 = onAppOpenAttribution
            int r0 = r0 + 79
            int r2 = r0 % 128
            onConversionDataFail = r2
            int r0 = r0 % r5
            if (r0 == 0) goto L_0x021c
            r8 = 1
        L_0x021c:
            if (r8 != 0) goto L_0x0245
            boolean r0 = r16.AFLogger()
            if (r0 != 0) goto L_0x022b
            java.lang.String r0 = "fetching Facebook deferred AppLink data, wait ..."
            com.appsflyer.AFLogger.afDebugLog(r0)
            r8 = 1
            goto L_0x022c
        L_0x022b:
            r8 = r6
        L_0x022c:
            com.appsflyer.internal.AFc1ySDK r0 = r16.valueOf()
            com.appsflyer.internal.AFe1pSDK r0 = r0.getLevel()
            boolean r0 = r0.valueOf()
            if (r0 == 0) goto L_0x024c
            int r0 = onAppOpenAttribution
            int r0 = r0 + 123
            int r2 = r0 % 128
            onConversionDataFail = r2
            int r0 = r0 % r5
            r8 = 1
            goto L_0x024c
        L_0x0245:
            r16.AFLogger()
            throw r3     // Catch:{ all -> 0x0249 }
        L_0x0249:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x024c:
            com.appsflyer.internal.AFc1ySDK r0 = r16.valueOf()
            java.util.concurrent.ScheduledExecutorService r0 = r0.values()
            if (r8 == 0) goto L_0x0262
            int r2 = onConversionDataFail
            int r2 = r2 + 87
            int r3 = r2 % 128
            onAppOpenAttribution = r3
            int r2 = r2 % r5
            r2 = 500(0x1f4, double:2.47E-321)
            goto L_0x0264
        L_0x0262:
            r2 = 0
        L_0x0264:
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS
            values(r0, r9, r2, r4)
            return
        L_0x026a:
            java.lang.String r0 = "Not sending data yet, waiting for dev key"
            com.appsflyer.AFLogger.afDebugLog(r0)
            if (r8 == 0) goto L_0x0274
            r8.onError(r10, r9)
        L_0x0274:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1bSDK.valueOf(com.appsflyer.internal.AFa1tSDK):void");
    }

    private void AFInAppEventParameterName(AFa1tSDK aFa1tSDK) {
        boolean z10;
        if (!(aFa1tSDK.afErrorLog != null)) {
            int i10 = onConversionDataFail + 9;
            onAppOpenAttribution = i10 % 128;
            int i11 = i10 % 2;
            z10 = true;
        } else {
            z10 = false;
        }
        if ((AFKeystoreWrapper() ? 28 : Matrix.MATRIX_TYPE_RANDOM_LT) != 'L') {
            int i12 = onAppOpenAttribution + 15;
            onConversionDataFail = i12 % 128;
            int i13 = i12 % 2;
            AFLogger.afInfoLog("CustomerUserId not set, reporting is disabled", true);
            return;
        }
        if (!(!z10)) {
            if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.LAUNCH_PROTECT_ENABLED, true)) {
                int i14 = onAppOpenAttribution + 33;
                onConversionDataFail = i14 % 128;
                if (i14 % 2 == 0) {
                    if ((afRDLog() ? '?' : '2') != '2') {
                        AppsFlyerRequestListener appsFlyerRequestListener = aFa1tSDK.AFKeystoreWrapper;
                        if (appsFlyerRequestListener != null) {
                            int i15 = onConversionDataFail + 47;
                            onAppOpenAttribution = i15 % 128;
                            appsFlyerRequestListener.onError(i15 % 2 == 0 ? 114 : 10, "Event timeout. Check 'minTimeBetweenSessions' param");
                            return;
                        }
                        return;
                    }
                } else {
                    afRDLog();
                    throw null;
                }
            } else {
                AFLogger.afInfoLog("Allowing multiple launches within a 5 second time window.");
            }
            this.AFLogger = System.currentTimeMillis();
        }
        values(valueOf().values(), new AFa1wSDK(this, aFa1tSDK, (byte) 0), 0, TimeUnit.MILLISECONDS);
    }

    private void AFInAppEventType(Context context, String str) {
        AFa1tSDK values2 = new AFe1eSDK().values(valueOf().AFInAppEventParameterName().valueOf.values("appsFlyerCount", 0));
        values2.afRDLog = str;
        if (str != null) {
            int i10 = onAppOpenAttribution + 27;
            onConversionDataFail = i10 % 128;
            char c10 = i10 % 2 != 0 ? (char) 5 : 8;
            int length = str.length();
            if (c10 != 5) {
                if ((length > 5 ? 7 : '=') != 7) {
                    return;
                }
            } else if (length <= 2) {
                return;
            }
            int i11 = onConversionDataFail + 123;
            onAppOpenAttribution = i11 % 128;
            int i12 = i11 % 2;
            if (valueOf(values2, AFKeystoreWrapper(context))) {
                values(valueOf().values(), new AFa1wSDK(this, values2, (byte) 0), 5, TimeUnit.MILLISECONDS);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0050 A[Catch:{ Exception -> 0x00a3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void AFInAppEventType(java.util.Map<java.lang.String, java.lang.Object> r6) {
        /*
            r5 = this;
            int r0 = onAppOpenAttribution
            int r0 = r0 + 9
            int r1 = r0 % 128
            onConversionDataFail = r1
            int r0 = r0 % 2
            r1 = 56
            if (r0 == 0) goto L_0x0011
            r0 = 56
            goto L_0x0013
        L_0x0011:
            r0 = 37
        L_0x0013:
            java.lang.String r2 = "collectAndroidIdForceByUser"
            r3 = 1
            r4 = 0
            if (r0 == r1) goto L_0x0024
            com.appsflyer.AppsFlyerProperties r0 = com.appsflyer.AppsFlyerProperties.getInstance()
            boolean r0 = r0.getBoolean(r2, r4)
            if (r0 != 0) goto L_0x003d
            goto L_0x002e
        L_0x0024:
            com.appsflyer.AppsFlyerProperties r0 = com.appsflyer.AppsFlyerProperties.getInstance()
            boolean r0 = r0.getBoolean(r2, r3)
            if (r0 != 0) goto L_0x003d
        L_0x002e:
            com.appsflyer.AppsFlyerProperties r0 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r1 = "collectIMEIForceByUser"
            boolean r0 = r0.getBoolean(r1, r4)
            if (r0 == 0) goto L_0x003b
            goto L_0x003d
        L_0x003b:
            r0 = 0
            goto L_0x003e
        L_0x003d:
            r0 = 1
        L_0x003e:
            if (r0 != 0) goto L_0x00a9
            java.lang.String r0 = "advertiserId"
            java.lang.Object r0 = r6.get(r0)
            if (r0 == 0) goto L_0x00a9
            java.lang.String r0 = r5.afRDLog     // Catch:{ Exception -> 0x00a3 }
            boolean r0 = com.appsflyer.internal.AFb1tSDK.AFKeystoreWrapper(r0)     // Catch:{ Exception -> 0x00a3 }
            if (r0 == 0) goto L_0x006d
            java.lang.String r0 = "android_id"
            java.lang.Object r0 = r6.remove(r0)     // Catch:{ Exception -> 0x00a3 }
            if (r0 == 0) goto L_0x005a
            r0 = 0
            goto L_0x005b
        L_0x005a:
            r0 = 1
        L_0x005b:
            if (r0 == 0) goto L_0x005e
            goto L_0x006d
        L_0x005e:
            java.lang.String r0 = "validateGaidAndIMEI :: removing: android_id"
            com.appsflyer.AFLogger.afInfoLog(r0)     // Catch:{ Exception -> 0x00a3 }
            int r0 = onAppOpenAttribution
            int r0 = r0 + 61
            int r1 = r0 % 128
            onConversionDataFail = r1
            int r0 = r0 % 2
        L_0x006d:
            com.appsflyer.internal.AFc1ySDK r0 = r5.valueOf()     // Catch:{ Exception -> 0x00a3 }
            com.appsflyer.internal.AFe1pSDK r0 = r0.getLevel()     // Catch:{ Exception -> 0x00a3 }
            java.lang.String r0 = r0.AFLogger     // Catch:{ Exception -> 0x00a3 }
            boolean r0 = com.appsflyer.internal.AFb1tSDK.AFKeystoreWrapper(r0)     // Catch:{ Exception -> 0x00a3 }
            if (r0 == 0) goto L_0x00a2
            java.lang.String r0 = "imei"
            java.lang.Object r6 = r6.remove(r0)     // Catch:{ Exception -> 0x00a3 }
            if (r6 == 0) goto L_0x00a2
            int r6 = onConversionDataFail
            int r6 = r6 + 41
            int r0 = r6 % 128
            onAppOpenAttribution = r0
            int r6 = r6 % 2
            if (r6 != 0) goto L_0x0092
            goto L_0x0093
        L_0x0092:
            r3 = 0
        L_0x0093:
            java.lang.String r6 = "validateGaidAndIMEI :: removing: imei"
            if (r3 != 0) goto L_0x009b
            com.appsflyer.AFLogger.afInfoLog(r6)     // Catch:{ Exception -> 0x00a3 }
            goto L_0x00a2
        L_0x009b:
            com.appsflyer.AFLogger.afInfoLog(r6)     // Catch:{ Exception -> 0x00a3 }
            r6 = 0
            throw r6     // Catch:{ all -> 0x00a0 }
        L_0x00a0:
            r6 = move-exception
            throw r6
        L_0x00a2:
            return
        L_0x00a3:
            r6 = move-exception
            java.lang.String r0 = "failed to remove IMEI or AndroidID key from params; "
            com.appsflyer.AFLogger.afErrorLog(r0, r6)
        L_0x00a9:
            int r6 = onAppOpenAttribution
            int r6 = r6 + 123
            int r0 = r6 % 128
            onConversionDataFail = r0
            int r6 = r6 % 2
            if (r6 == 0) goto L_0x00bb
            r6 = 43
            int r6 = r6 / r4
            return
        L_0x00b9:
            r6 = move-exception
            throw r6
        L_0x00bb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1bSDK.AFInAppEventType(java.util.Map):void");
    }

    private static String AFInAppEventType(Activity activity) {
        String str = null;
        if (activity != null) {
            int i10 = onConversionDataFail + 37;
            onAppOpenAttribution = i10 % 128;
            if (i10 % 2 != 0) {
                Intent intent = activity.getIntent();
                if (intent != null) {
                    int i11 = onAppOpenAttribution + 1;
                    onConversionDataFail = i11 % 128;
                    if (i11 % 2 == 0) {
                        try {
                            Bundle extras = intent.getExtras();
                            if (!(extras == null || (str = extras.getString("af")) == null)) {
                                int i12 = onConversionDataFail + 99;
                                onAppOpenAttribution = i12 % 128;
                                if ((i12 % 2 == 0 ? '2' : Matrix.MATRIX_TYPE_RANDOM_UT) != '2') {
                                    AFLogger.afInfoLog("Push Notification received af payload = ".concat(str));
                                    extras.remove("af");
                                    activity.setIntent(intent.putExtras(extras));
                                } else {
                                    AFLogger.afInfoLog("Push Notification received af payload = ".concat(str));
                                    extras.remove("af");
                                    activity.setIntent(intent.putExtras(extras));
                                    int i13 = 77 / 0;
                                }
                            }
                        } catch (Throwable th2) {
                            AFLogger.afErrorLog(th2.getMessage(), th2);
                        }
                    } else {
                        intent.getExtras();
                        throw null;
                    }
                }
            } else {
                activity.getIntent();
                throw null;
            }
        }
        int i14 = onConversionDataFail + 5;
        onAppOpenAttribution = i14 % 128;
        int i15 = i14 % 2;
        return str;
    }

    private int values(AFb1fSDK aFb1fSDK) {
        int i10 = onConversionDataFail + 17;
        onAppOpenAttribution = i10 % 128;
        boolean z10 = false;
        int AFInAppEventType2 = (i10 % 2 == 0 ? 18 : 'W') != 'W' ? AFInAppEventType(aFb1fSDK, "appsFlyerAdImpressionCount", false) : AFInAppEventType(aFb1fSDK, "appsFlyerAdImpressionCount", true);
        int i11 = onAppOpenAttribution + 77;
        onConversionDataFail = i11 % 128;
        if (i11 % 2 != 0) {
            z10 = true;
        }
        if (!z10) {
            return AFInAppEventType2;
        }
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0024, code lost:
        if (r2 != true) goto L_0x0026;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0035, code lost:
        if (r9.matches("fb\\d*?://authorize.*") == false) goto L_0x00e6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0037, code lost:
        r0 = onAppOpenAttribution + 27;
        onConversionDataFail = r0 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0043, code lost:
        if ((r0 % 2) != 0) goto L_0x00e0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0049, code lost:
        if (r9.contains("access_token") == false) goto L_0x00e6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x004b, code lost:
        r0 = AFInAppEventParameterName(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0055, code lost:
        if (r0.length() != 0) goto L_0x005a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0057, code lost:
        r2 = 'F';
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x005a, code lost:
        r2 = '\\';
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x005c, code lost:
        if (r2 == '\\') goto L_0x005f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x005e, code lost:
        return r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x005f, code lost:
        r2 = new java.util.ArrayList();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x006a, code lost:
        if (r0.contains("&") == false) goto L_0x007a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x006c, code lost:
        r2 = new java.util.ArrayList(java.util.Arrays.asList(r0.split("&")));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x007a, code lost:
        r2.add(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x007d, code lost:
        r5 = new java.lang.StringBuilder();
        r2 = r2.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x008a, code lost:
        if (r2.hasNext() == false) goto L_0x00d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x008c, code lost:
        r6 = onConversionDataFail + 99;
        onAppOpenAttribution = r6 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0096, code lost:
        if ((r6 % 2) == 0) goto L_0x00cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0098, code lost:
        r6 = (java.lang.String) r2.next();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00a2, code lost:
        if (r6.contains("access_token") == false) goto L_0x00a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00a4, code lost:
        r2.remove();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00ac, code lost:
        if (r5.length() == 0) goto L_0x00bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00ae, code lost:
        r7 = onConversionDataFail + 95;
        onAppOpenAttribution = r7 % 128;
        r7 = r7 % 2;
        r5.append("&");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00c2, code lost:
        if (r6.startsWith("?") != false) goto L_0x00c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00c4, code lost:
        r5.append("?");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00c7, code lost:
        r5.append(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00cb, code lost:
        ((java.lang.String) r2.next()).contains("access_token");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:?, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00df, code lost:
        return r9.replace(r0, r5.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00e0, code lost:
        r9.contains("access_token");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:?, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00e6, code lost:
        return r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001a, code lost:
        if ((r9 == null ? '`' : '?') != '?') goto L_0x0026;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String values(@androidx.annotation.Nullable java.lang.String r9) {
        /*
            int r0 = onAppOpenAttribution
            int r1 = r0 + 97
            int r2 = r1 % 128
            onConversionDataFail = r2
            int r1 = r1 % 2
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L_0x001f
            r1 = 51
            int r1 = r1 / r2
            r1 = 63
            if (r9 != 0) goto L_0x0018
            r2 = 96
            goto L_0x001a
        L_0x0018:
            r2 = 63
        L_0x001a:
            if (r2 == r1) goto L_0x002f
            goto L_0x0026
        L_0x001d:
            r9 = move-exception
            throw r9
        L_0x001f:
            r1 = 1
            if (r9 != 0) goto L_0x0023
            goto L_0x0024
        L_0x0023:
            r2 = 1
        L_0x0024:
            if (r2 == r1) goto L_0x002f
        L_0x0026:
            int r0 = r0 + 15
            int r9 = r0 % 128
            onConversionDataFail = r9
            int r0 = r0 % 2
            return r3
        L_0x002f:
            java.lang.String r0 = "fb\\d*?://authorize.*"
            boolean r0 = r9.matches(r0)
            if (r0 == 0) goto L_0x00e6
            int r0 = onAppOpenAttribution
            int r0 = r0 + 27
            int r1 = r0 % 128
            onConversionDataFail = r1
            int r0 = r0 % 2
            java.lang.String r1 = "access_token"
            if (r0 != 0) goto L_0x00e0
            boolean r0 = r9.contains(r1)
            if (r0 == 0) goto L_0x00e6
            java.lang.String r0 = AFInAppEventParameterName((java.lang.String) r9)
            int r2 = r0.length()
            r4 = 92
            if (r2 != 0) goto L_0x005a
            r2 = 70
            goto L_0x005c
        L_0x005a:
            r2 = 92
        L_0x005c:
            if (r2 == r4) goto L_0x005f
            return r9
        L_0x005f:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.String r4 = "&"
            boolean r5 = r0.contains(r4)
            if (r5 == 0) goto L_0x007a
            java.util.ArrayList r2 = new java.util.ArrayList
            java.lang.String[] r5 = r0.split(r4)
            java.util.List r5 = java.util.Arrays.asList(r5)
            r2.<init>(r5)
            goto L_0x007d
        L_0x007a:
            r2.add(r0)
        L_0x007d:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x0086:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L_0x00d7
            int r6 = onConversionDataFail
            int r6 = r6 + 99
            int r7 = r6 % 128
            onAppOpenAttribution = r7
            int r6 = r6 % 2
            if (r6 == 0) goto L_0x00cb
            java.lang.Object r6 = r2.next()
            java.lang.String r6 = (java.lang.String) r6
            boolean r7 = r6.contains(r1)
            if (r7 == 0) goto L_0x00a8
            r2.remove()
            goto L_0x0086
        L_0x00a8:
            int r7 = r5.length()
            if (r7 == 0) goto L_0x00bc
            int r7 = onConversionDataFail
            int r7 = r7 + 95
            int r8 = r7 % 128
            onAppOpenAttribution = r8
            int r7 = r7 % 2
            r5.append(r4)
            goto L_0x00c7
        L_0x00bc:
            java.lang.String r7 = "?"
            boolean r8 = r6.startsWith(r7)
            if (r8 != 0) goto L_0x00c7
            r5.append(r7)
        L_0x00c7:
            r5.append(r6)
            goto L_0x0086
        L_0x00cb:
            java.lang.Object r9 = r2.next()
            java.lang.String r9 = (java.lang.String) r9
            r9.contains(r1)
            throw r3     // Catch:{ all -> 0x00d5 }
        L_0x00d5:
            r9 = move-exception
            throw r9
        L_0x00d7:
            java.lang.String r1 = r5.toString()
            java.lang.String r9 = r9.replace(r0, r1)
            return r9
        L_0x00e0:
            r9.contains(r1)
            throw r3     // Catch:{ all -> 0x00e4 }
        L_0x00e4:
            r9 = move-exception
            throw r9
        L_0x00e6:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1bSDK.values(java.lang.String):java.lang.String");
    }

    public final void AFInAppEventType(Context context, Map<String, Object> map, Uri uri) {
        AFInAppEventType(context);
        if (!map.containsKey("af_deeplink")) {
            String values2 = values(uri.toString());
            AFb1sSDK onInstallConversionDataLoadedNative2 = valueOf().onInstallConversionDataLoadedNative();
            String str = onInstallConversionDataLoadedNative2.AFInAppEventParameterName;
            if (!(str == null || onInstallConversionDataLoadedNative2.AFInAppEventType == null)) {
                if ((values2.contains(str) ? '@' : '0') != '0') {
                    Uri.Builder buildUpon = Uri.parse(values2).buildUpon();
                    Uri.Builder buildUpon2 = Uri.EMPTY.buildUpon();
                    Iterator<Map.Entry<String, String>> it = onInstallConversionDataLoadedNative2.AFInAppEventType.entrySet().iterator();
                    int i10 = onAppOpenAttribution + 27;
                    onConversionDataFail = i10 % 128;
                    while (true) {
                        int i11 = i10 % 2;
                        if ((it.hasNext() ? (char) 2 : 9) == 9) {
                            break;
                        }
                        Map.Entry next = it.next();
                        buildUpon.appendQueryParameter((String) next.getKey(), (String) next.getValue());
                        buildUpon2.appendQueryParameter((String) next.getKey(), (String) next.getValue());
                        i10 = onConversionDataFail + 75;
                        onAppOpenAttribution = i10 % 128;
                    }
                    values2 = buildUpon.build().toString();
                    map.put("appended_query_params", buildUpon2.build().getEncodedQuery());
                }
            }
            map.put("af_deeplink", values2);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("link", uri.toString());
        AFd1gSDK aFd1gSDK = new AFd1gSDK(valueOf(), UUID.randomUUID(), uri);
        if (aFd1gSDK.AFVersionDeclaration()) {
            map.put("isBrandedDomain", Boolean.TRUE);
        }
        AFa1fSDK.AFInAppEventParameterName(context, hashMap, uri);
        if (aFd1gSDK.AFLogger$LogLevel()) {
            aFd1gSDK.AFLogger = valueOf((Map<String, String>) hashMap);
            AFd1xSDK AFLogger$LogLevel2 = valueOf().AFLogger$LogLevel();
            AFLogger$LogLevel2.valueOf.execute(new Runnable(aFd1gSDK) {
                private /* synthetic */ AFd1uSDK AFInAppEventType;

                {
                    this.AFInAppEventType = r2;
                }

                /* Code decompiled incorrectly, please refer to instructions dump. */
                public final void run() {
                    /*
                        r6 = this;
                        com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r0 = r0.afRDLog
                        monitor-enter(r0)
                        com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        java.util.Set<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.afErrorLog     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        boolean r1 = r1.contains(r2)     // Catch:{ all -> 0x018f }
                        if (r1 == 0) goto L_0x0026
                        java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                        java.lang.String r2 = "QUEUE: tried to add already running task: "
                        r1.<init>(r2)     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        r1.append(r2)     // Catch:{ all -> 0x018f }
                        java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x018f }
                        com.appsflyer.AFLogger.afDebugLog(r1)     // Catch:{ all -> 0x018f }
                        monitor-exit(r0)     // Catch:{ all -> 0x018f }
                        return
                    L_0x0026:
                        com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.afRDLog     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        boolean r1 = r1.contains(r2)     // Catch:{ all -> 0x018f }
                        if (r1 != 0) goto L_0x017a
                        com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.AFLogger     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        boolean r1 = r1.contains(r2)     // Catch:{ all -> 0x018f }
                        if (r1 == 0) goto L_0x0040
                        goto L_0x017a
                    L_0x0040:
                        com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        java.util.Set<com.appsflyer.internal.AFd1tSDK> r3 = r2.values     // Catch:{ all -> 0x018f }
                        java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x018f }
                    L_0x004a:
                        boolean r4 = r3.hasNext()     // Catch:{ all -> 0x018f }
                        if (r4 == 0) goto L_0x0064
                        java.lang.Object r4 = r3.next()     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1tSDK r4 = (com.appsflyer.internal.AFd1tSDK) r4     // Catch:{ all -> 0x018f }
                        java.util.Set<com.appsflyer.internal.AFd1tSDK> r5 = r1.AFInAppEventParameterName     // Catch:{ all -> 0x018f }
                        boolean r5 = r5.contains(r4)     // Catch:{ all -> 0x018f }
                        if (r5 == 0) goto L_0x004a
                        java.util.Set<com.appsflyer.internal.AFd1tSDK> r5 = r2.valueOf     // Catch:{ all -> 0x018f }
                        r5.add(r4)     // Catch:{ all -> 0x018f }
                        goto L_0x004a
                    L_0x0064:
                        com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        boolean r1 = r1.AFInAppEventType(r2)     // Catch:{ all -> 0x018f }
                        if (r1 == 0) goto L_0x0079
                        com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.afRDLog     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        boolean r1 = r1.add(r2)     // Catch:{ all -> 0x018f }
                        goto L_0x009d
                    L_0x0079:
                        com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.AFLogger     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        boolean r1 = r1.add(r2)     // Catch:{ all -> 0x018f }
                        if (r1 == 0) goto L_0x009d
                        java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                        java.lang.String r3 = "QUEUE: new task was blocked: "
                        r2.<init>(r3)     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r3 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        r2.append(r3)     // Catch:{ all -> 0x018f }
                        java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x018f }
                        com.appsflyer.AFLogger.afDebugLog(r2)     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        r2.AFInAppEventParameterName()     // Catch:{ all -> 0x018f }
                    L_0x009d:
                        if (r1 == 0) goto L_0x00b0
                        com.appsflyer.internal.AFd1xSDK r2 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r2.afRDLog     // Catch:{ all -> 0x018f }
                        java.util.List<com.appsflyer.internal.AFd1uSDK<?>> r2 = r2.afDebugLog     // Catch:{ all -> 0x018f }
                        r3.addAll(r2)     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1xSDK r2 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                        java.util.List<com.appsflyer.internal.AFd1uSDK<?>> r2 = r2.afDebugLog     // Catch:{ all -> 0x018f }
                        r2.clear()     // Catch:{ all -> 0x018f }
                        goto L_0x00c3
                    L_0x00b0:
                        java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                        java.lang.String r3 = "QUEUE: task not added, it's already in the queue: "
                        r2.<init>(r3)     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r3 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        r2.append(r3)     // Catch:{ all -> 0x018f }
                        java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x018f }
                        com.appsflyer.AFLogger.afDebugLog(r2)     // Catch:{ all -> 0x018f }
                    L_0x00c3:
                        monitor-exit(r0)     // Catch:{ all -> 0x018f }
                        if (r1 == 0) goto L_0x0166
                        com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                        java.util.Set<com.appsflyer.internal.AFd1tSDK> r0 = r0.AFInAppEventParameterName
                        com.appsflyer.internal.AFd1uSDK r1 = r6.AFInAppEventType
                        com.appsflyer.internal.AFd1tSDK r1 = r1.AFInAppEventParameterName
                        r0.add(r1)
                        java.lang.StringBuilder r0 = new java.lang.StringBuilder
                        java.lang.String r1 = "QUEUE: new task added: "
                        r0.<init>(r1)
                        com.appsflyer.internal.AFd1uSDK r1 = r6.AFInAppEventType
                        r0.append(r1)
                        java.lang.String r0 = r0.toString()
                        com.appsflyer.AFLogger.afDebugLog(r0)
                        com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                        java.util.List<com.appsflyer.internal.AFd1vSDK> r0 = r0.AFKeystoreWrapper
                        java.util.Iterator r0 = r0.iterator()
                    L_0x00ec:
                        boolean r1 = r0.hasNext()
                        if (r1 == 0) goto L_0x00f9
                        java.lang.Object r1 = r0.next()
                        com.appsflyer.internal.AFd1vSDK r1 = (com.appsflyer.internal.AFd1vSDK) r1
                        goto L_0x00ec
                    L_0x00f9:
                        com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                        java.util.concurrent.ExecutorService r1 = r0.AFInAppEventType
                        r1.submit(r0)
                        com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r0.afRDLog
                        monitor-enter(r1)
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r2 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                        int r2 = r2.size()     // Catch:{ all -> 0x0163 }
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                        int r3 = r3.size()     // Catch:{ all -> 0x0163 }
                        int r2 = r2 + r3
                        int r2 = r2 + -40
                    L_0x0114:
                        if (r2 <= 0) goto L_0x0161
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                        boolean r3 = r3.isEmpty()     // Catch:{ all -> 0x0163 }
                        r4 = 1
                        if (r3 != 0) goto L_0x0121
                        r3 = 1
                        goto L_0x0122
                    L_0x0121:
                        r3 = 0
                    L_0x0122:
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r5 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                        boolean r5 = r5.isEmpty()     // Catch:{ all -> 0x0163 }
                        r4 = r4 ^ r5
                        if (r4 == 0) goto L_0x014f
                        if (r3 == 0) goto L_0x014f
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                        java.lang.Object r3 = r3.first()     // Catch:{ all -> 0x0163 }
                        com.appsflyer.internal.AFd1uSDK r3 = (com.appsflyer.internal.AFd1uSDK) r3     // Catch:{ all -> 0x0163 }
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r4 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                        java.lang.Object r4 = r4.first()     // Catch:{ all -> 0x0163 }
                        com.appsflyer.internal.AFd1uSDK r4 = (com.appsflyer.internal.AFd1uSDK) r4     // Catch:{ all -> 0x0163 }
                        int r3 = r3.compareTo((com.appsflyer.internal.AFd1uSDK<?>) r4)     // Catch:{ all -> 0x0163 }
                        if (r3 <= 0) goto L_0x0149
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                        r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                        goto L_0x015e
                    L_0x0149:
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                        r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                        goto L_0x015e
                    L_0x014f:
                        if (r4 == 0) goto L_0x0157
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                        r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                        goto L_0x015e
                    L_0x0157:
                        if (r3 == 0) goto L_0x015e
                        java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                        r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                    L_0x015e:
                        int r2 = r2 + -1
                        goto L_0x0114
                    L_0x0161:
                        monitor-exit(r1)     // Catch:{ all -> 0x0163 }
                        return
                    L_0x0163:
                        r0 = move-exception
                        monitor-exit(r1)
                        throw r0
                    L_0x0166:
                        java.lang.StringBuilder r0 = new java.lang.StringBuilder
                        java.lang.String r1 = "QUEUE: tried to add already pending task: "
                        r0.<init>(r1)
                        com.appsflyer.internal.AFd1uSDK r1 = r6.AFInAppEventType
                        r0.append(r1)
                        java.lang.String r0 = r0.toString()
                        com.appsflyer.AFLogger.afWarnLog(r0)
                        return
                    L_0x017a:
                        java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                        java.lang.String r2 = "QUEUE: tried to add already scheduled task: "
                        r1.<init>(r2)     // Catch:{ all -> 0x018f }
                        com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                        r1.append(r2)     // Catch:{ all -> 0x018f }
                        java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x018f }
                        com.appsflyer.AFLogger.afDebugLog(r1)     // Catch:{ all -> 0x018f }
                        monitor-exit(r0)     // Catch:{ all -> 0x018f }
                        return
                    L_0x018f:
                        r1 = move-exception
                        monitor-exit(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1xSDK.AnonymousClass4.run():void");
                }
            });
            return;
        }
        valueOf().onInstallConversionDataLoadedNative().valueOf(hashMap);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0030  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x004d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean valueOf(com.appsflyer.internal.AFa1tSDK r6, com.appsflyer.internal.AFb1fSDK r7) {
        /*
            r5 = this;
            r0 = 0
            int r1 = r5.values((com.appsflyer.internal.AFb1fSDK) r7, (boolean) r0)
            r2 = 1
            if (r1 != r2) goto L_0x000a
            r3 = 0
            goto L_0x000b
        L_0x000a:
            r3 = 1
        L_0x000b:
            if (r3 == r2) goto L_0x0025
            int r3 = onConversionDataFail
            int r3 = r3 + 107
            int r4 = r3 % 128
            onAppOpenAttribution = r4
            int r3 = r3 % 2
            if (r3 == 0) goto L_0x001f
            boolean r6 = r6 instanceof com.appsflyer.internal.AFe1iSDK
            if (r6 != 0) goto L_0x0025
            r6 = 1
            goto L_0x0026
        L_0x001f:
            boolean r6 = r6 instanceof com.appsflyer.internal.AFe1iSDK
            r6 = 0
            throw r6     // Catch:{ all -> 0x0023 }
        L_0x0023:
            r6 = move-exception
            throw r6
        L_0x0025:
            r6 = 0
        L_0x0026:
            java.lang.String r3 = "newGPReferrerSent"
            boolean r7 = r7.AFInAppEventType(r3)
            if (r7 != 0) goto L_0x0030
            r7 = 1
            goto L_0x0031
        L_0x0030:
            r7 = 0
        L_0x0031:
            if (r7 == r2) goto L_0x0034
            goto L_0x004a
        L_0x0034:
            int r7 = onAppOpenAttribution
            int r3 = r7 + 97
            int r4 = r3 % 128
            onConversionDataFail = r4
            int r3 = r3 % 2
            if (r1 != r2) goto L_0x004a
            int r7 = r7 + 27
            int r1 = r7 % 128
            onConversionDataFail = r1
            int r7 = r7 % 2
            r7 = 1
            goto L_0x004b
        L_0x004a:
            r7 = 0
        L_0x004b:
            if (r7 != 0) goto L_0x0064
            int r7 = onAppOpenAttribution
            int r7 = r7 + 31
            int r1 = r7 % 128
            onConversionDataFail = r1
            int r7 = r7 % 2
            r7 = 29
            if (r6 == 0) goto L_0x005e
            r6 = 67
            goto L_0x0060
        L_0x005e:
            r6 = 29
        L_0x0060:
            if (r6 == r7) goto L_0x0063
            goto L_0x0064
        L_0x0063:
            return r0
        L_0x0064:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1bSDK.valueOf(com.appsflyer.internal.AFa1tSDK, com.appsflyer.internal.AFb1fSDK):boolean");
    }

    public static String values(AFb1fSDK aFb1fSDK, String str) {
        int i10 = onConversionDataFail + 9;
        onAppOpenAttribution = i10 % 128;
        boolean z10 = false;
        if (i10 % 2 != 0) {
            String AFKeystoreWrapper2 = aFb1fSDK.AFKeystoreWrapper("CACHED_CHANNEL", (String) null);
            if (AFKeystoreWrapper2 != null) {
                z10 = true;
            }
            if (z10) {
                int i11 = onAppOpenAttribution + 77;
                onConversionDataFail = i11 % 128;
                if (i11 % 2 == 0) {
                    return AFKeystoreWrapper2;
                }
                throw null;
            }
            aFb1fSDK.values("CACHED_CHANNEL", str);
            return str;
        }
        aFb1fSDK.AFKeystoreWrapper("CACHED_CHANNEL", (String) null);
        throw null;
    }

    private AFd1gSDK.AFa1vSDK valueOf(final Map<String, String> map) {
        AnonymousClass4 r02 = new AFd1gSDK.AFa1vSDK() {
            public final void AFInAppEventType(Map<String, String> map) {
                for (String next : map.keySet()) {
                    map.put(next, map.get(next));
                }
                AFa1bSDK.this.valueOf().onInstallConversionDataLoadedNative().valueOf(map);
            }

            public final void valueOf(String str) {
                AFa1bSDK.this.valueOf().onInstallConversionDataLoadedNative().valueOf(str, DeepLinkResult.Error.NETWORK);
            }
        };
        int i10 = onConversionDataFail + 3;
        onAppOpenAttribution = i10 % 128;
        int i11 = i10 % 2;
        return r02;
    }

    private static void valueOf(String str) {
        try {
            if ((new JSONObject(str).has("pid") ? Matrix.MATRIX_TYPE_RANDOM_UT : 7) != 7) {
                int i10 = onAppOpenAttribution + 1;
                onConversionDataFail = i10 % 128;
                if ((i10 % 2 != 0 ? 'Y' : 'K') != 'Y') {
                    values("preInstallName", str);
                    int i11 = onConversionDataFail + 61;
                    onAppOpenAttribution = i11 % 128;
                    int i12 = i11 % 2;
                    return;
                }
                values("preInstallName", str);
                throw null;
            }
            AFLogger.afWarnLog("Cannot set preinstall attribution data without a media source");
        } catch (JSONException e10) {
            AFLogger.afErrorLog("Error parsing JSON for preinstall", e10);
        }
    }

    public final int values(AFb1fSDK aFb1fSDK, boolean z10) {
        int i10 = onAppOpenAttribution + 43;
        onConversionDataFail = i10 % 128;
        char c10 = i10 % 2 != 0 ? '1' : 'O';
        int AFInAppEventType2 = AFInAppEventType(aFb1fSDK, "appsFlyerCount", z10);
        if (c10 == '1') {
            int i11 = 94 / 0;
        }
        return AFInAppEventType2;
    }

    private static void values(@NonNull ScheduledExecutorService scheduledExecutorService, Runnable runnable, long j10, TimeUnit timeUnit) {
        int i10 = onConversionDataFail + 53;
        onAppOpenAttribution = i10 % 128;
        if (!(i10 % 2 == 0)) {
            try {
                scheduledExecutorService.schedule(runnable, j10, timeUnit);
            } catch (RejectedExecutionException e10) {
                AFLogger.afErrorLog("scheduleJob failed with RejectedExecutionException Exception", e10);
            }
        } else {
            scheduledExecutorService.schedule(runnable, j10, timeUnit);
            try {
                throw null;
            } catch (Throwable th2) {
                AFLogger.afErrorLog("scheduleJob failed with Exception", th2);
            }
        }
    }

    private int AFInAppEventType(AFb1fSDK aFb1fSDK, String str, boolean z10) {
        int values2 = aFb1fSDK.values(str, 0);
        if ((z10 ? '=' : 'K') == '=') {
            int i10 = onConversionDataFail + 19;
            onAppOpenAttribution = i10 % 128;
            if ((i10 % 2 == 0 ? (char) 18 : 22) != 22) {
                values2 += 105;
            } else {
                values2++;
            }
            aFb1fSDK.AFInAppEventParameterName(str, values2);
            int i11 = onAppOpenAttribution + 61;
            onConversionDataFail = i11 % 128;
            int i12 = i11 % 2;
        }
        if ((valueOf().afErrorLogForExcManagerOnly().afInfoLog() ? 'X' : 19) != 19) {
            valueOf().afErrorLogForExcManagerOnly().values(String.valueOf(values2));
        }
        int i13 = onConversionDataFail + 83;
        onAppOpenAttribution = i13 % 128;
        int i14 = i13 % 2;
        return values2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002b, code lost:
        if (r2 != '(') goto L_0x0042;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized android.content.SharedPreferences valueOf(android.content.Context r5) {
        /*
            java.lang.Class<com.appsflyer.internal.AFa1bSDK> r0 = com.appsflyer.internal.AFa1bSDK.class
            monitor-enter(r0)
            int r1 = onConversionDataFail     // Catch:{ all -> 0x0070 }
            int r1 = r1 + 13
            int r2 = r1 % 128
            onAppOpenAttribution = r2     // Catch:{ all -> 0x0070 }
            int r1 = r1 % 2
            r2 = 80
            r3 = 84
            if (r1 != 0) goto L_0x0016
            r1 = 80
            goto L_0x0018
        L_0x0016:
            r1 = 84
        L_0x0018:
            r4 = 0
            if (r1 == r3) goto L_0x0030
            com.appsflyer.internal.AFa1bSDK r1 = values()     // Catch:{ all -> 0x0070 }
            android.content.SharedPreferences r1 = r1.AppsFlyer2dXConversionCallback     // Catch:{ all -> 0x0070 }
            r3 = 93
            int r3 = r3 / r4
            r3 = 40
            if (r1 != 0) goto L_0x0029
            goto L_0x002b
        L_0x0029:
            r2 = 40
        L_0x002b:
            if (r2 == r3) goto L_0x0059
            goto L_0x0042
        L_0x002e:
            r5 = move-exception
            throw r5     // Catch:{ all -> 0x0070 }
        L_0x0030:
            com.appsflyer.internal.AFa1bSDK r1 = values()     // Catch:{ all -> 0x0070 }
            android.content.SharedPreferences r1 = r1.AppsFlyer2dXConversionCallback     // Catch:{ all -> 0x0070 }
            r2 = 17
            if (r1 != 0) goto L_0x003d
            r1 = 17
            goto L_0x003f
        L_0x003d:
            r1 = 87
        L_0x003f:
            if (r1 == r2) goto L_0x0042
            goto L_0x0059
        L_0x0042:
            android.os.StrictMode$ThreadPolicy r1 = android.os.StrictMode.allowThreadDiskReads()     // Catch:{ all -> 0x0070 }
            com.appsflyer.internal.AFa1bSDK r2 = values()     // Catch:{ all -> 0x006b }
            android.content.Context r5 = r5.getApplicationContext()     // Catch:{ all -> 0x006b }
            java.lang.String r3 = "appsflyer-data"
            android.content.SharedPreferences r5 = r5.getSharedPreferences(r3, r4)     // Catch:{ all -> 0x006b }
            r2.AppsFlyer2dXConversionCallback = r5     // Catch:{ all -> 0x006b }
            android.os.StrictMode.setThreadPolicy(r1)     // Catch:{ all -> 0x0070 }
        L_0x0059:
            com.appsflyer.internal.AFa1bSDK r5 = values()     // Catch:{ all -> 0x0070 }
            android.content.SharedPreferences r5 = r5.AppsFlyer2dXConversionCallback     // Catch:{ all -> 0x0070 }
            int r1 = onAppOpenAttribution     // Catch:{ all -> 0x0070 }
            int r1 = r1 + 55
            int r2 = r1 % 128
            onConversionDataFail = r2     // Catch:{ all -> 0x0070 }
            int r1 = r1 % 2
            monitor-exit(r0)
            return r5
        L_0x006b:
            r5 = move-exception
            android.os.StrictMode.setThreadPolicy(r1)     // Catch:{ all -> 0x0070 }
            throw r5     // Catch:{ all -> 0x0070 }
        L_0x0070:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1bSDK.valueOf(android.content.Context):android.content.SharedPreferences");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void AFInAppEventType(Context context, Intent intent) {
        int i10 = onAppOpenAttribution + 65;
        onConversionDataFail = i10 % 128;
        int i11 = i10 % 2;
        AFInAppEventType(context);
        AFb1sSDK onInstallConversionDataLoadedNative2 = valueOf().onInstallConversionDataLoadedNative();
        AFb1fSDK AFKeystoreWrapper2 = valueOf().AFKeystoreWrapper();
        boolean z10 = false;
        Uri data = ((intent != null) && "android.intent.action.VIEW".equals(intent.getAction())) ? intent.getData() : null;
        if (data != null) {
            int i12 = onConversionDataFail + 85;
            onAppOpenAttribution = i12 % 128;
            int i13 = i12 % 2;
            if (!data.toString().isEmpty()) {
                z10 = true;
                if (AFKeystoreWrapper2.AFInAppEventType("ddl_sent") || z10) {
                    onInstallConversionDataLoadedNative2.AFKeystoreWrapper(new HashMap(), intent, context);
                } else {
                    onInstallConversionDataLoadedNative2.valueOf("No direct deep link", (DeepLinkResult.Error) null);
                    return;
                }
            }
        }
        int i14 = onAppOpenAttribution + 101;
        onConversionDataFail = i14 % 128;
        int i15 = i14 % 2;
        if (AFKeystoreWrapper2.AFInAppEventType("ddl_sent")) {
        }
        onInstallConversionDataLoadedNative2.AFKeystoreWrapper(new HashMap(), intent, context);
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x007a A[SYNTHETIC, Splitter:B:31:0x007a] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0082  */
    @androidx.annotation.NonNull
    @java.lang.Deprecated
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String valueOf(java.net.HttpURLConnection r11) {
        /*
            java.lang.String r0 = "readServerResponse error"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r2 = 0
            java.io.InputStream r3 = r11.getErrorStream()     // Catch:{ all -> 0x005c }
            if (r3 != 0) goto L_0x0012
            java.io.InputStream r3 = r11.getInputStream()     // Catch:{ all -> 0x005c }
        L_0x0012:
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch:{ all -> 0x005c }
            java.nio.charset.Charset r5 = java.nio.charset.Charset.defaultCharset()     // Catch:{ all -> 0x005c }
            r4.<init>(r3, r5)     // Catch:{ all -> 0x005c }
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch:{ all -> 0x0058 }
            r3.<init>(r4)     // Catch:{ all -> 0x0058 }
            int r5 = onConversionDataFail
            int r5 = r5 + 3
            int r6 = r5 % 128
            onAppOpenAttribution = r6
            int r5 = r5 % 2
            r5 = 1
            r6 = 0
            r7 = 0
        L_0x002d:
            java.lang.String r8 = r3.readLine()     // Catch:{ all -> 0x0052 }
            if (r8 == 0) goto L_0x0035
            r9 = 1
            goto L_0x0036
        L_0x0035:
            r9 = 0
        L_0x0036:
            if (r9 == 0) goto L_0x004b
            if (r7 == 0) goto L_0x0041
            r7 = 10
            java.lang.Character r7 = java.lang.Character.valueOf(r7)     // Catch:{ all -> 0x0052 }
            goto L_0x0043
        L_0x0041:
            java.lang.String r7 = ""
        L_0x0043:
            r1.append(r7)     // Catch:{ all -> 0x0052 }
            r1.append(r8)     // Catch:{ all -> 0x0052 }
            r7 = 1
            goto L_0x002d
        L_0x004b:
            r3.close()     // Catch:{ all -> 0x007e }
            r4.close()     // Catch:{ all -> 0x007e }
            goto L_0x0099
        L_0x0052:
            r5 = move-exception
            r10 = r4
            r4 = r3
            r3 = r5
            r5 = r10
            goto L_0x005f
        L_0x0058:
            r3 = move-exception
            r5 = r4
            r4 = r2
            goto L_0x005f
        L_0x005c:
            r3 = move-exception
            r4 = r2
            r5 = r4
        L_0x005f:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x00c8 }
            java.lang.String r7 = "Could not read connection response from: "
            r6.<init>(r7)     // Catch:{ all -> 0x00c8 }
            java.net.URL r11 = r11.getURL()     // Catch:{ all -> 0x00c8 }
            java.lang.String r11 = r11.toString()     // Catch:{ all -> 0x00c8 }
            r6.append(r11)     // Catch:{ all -> 0x00c8 }
            java.lang.String r11 = r6.toString()     // Catch:{ all -> 0x00c8 }
            com.appsflyer.AFLogger.afErrorLog(r11, r3)     // Catch:{ all -> 0x00c8 }
            if (r4 == 0) goto L_0x0080
            r4.close()     // Catch:{ all -> 0x007e }
            goto L_0x0080
        L_0x007e:
            r11 = move-exception
            goto L_0x0096
        L_0x0080:
            if (r5 == 0) goto L_0x0099
            int r11 = onAppOpenAttribution
            int r11 = r11 + 109
            int r3 = r11 % 128
            onConversionDataFail = r3
            int r11 = r11 % 2
            if (r11 != 0) goto L_0x0092
            r5.close()     // Catch:{ all -> 0x007e }
            goto L_0x0099
        L_0x0092:
            r5.close()     // Catch:{ all -> 0x007e }
            throw r2     // Catch:{ all -> 0x007e }
        L_0x0096:
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r0, r11)
        L_0x0099:
            java.lang.String r11 = r1.toString()
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00a3 }
            r0.<init>(r11)     // Catch:{ JSONException -> 0x00a3 }
            return r11
        L_0x00a3:
            r0 = move-exception
            java.lang.String r1 = "error while parsing readServerResponse"
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r1, r0)
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "string_response"
            r0.put(r1, r11)     // Catch:{ JSONException -> 0x00b8 }
            java.lang.String r11 = r0.toString()     // Catch:{ JSONException -> 0x00b8 }
            return r11
        L_0x00b8:
            r11 = move-exception
            java.lang.String r0 = "RESPONSE_NOT_JSON error"
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r0, r11)
            org.json.JSONObject r11 = new org.json.JSONObject
            r11.<init>()
            java.lang.String r11 = r11.toString()
            return r11
        L_0x00c8:
            r11 = move-exception
            if (r4 == 0) goto L_0x00d1
            r4.close()     // Catch:{ all -> 0x00cf }
            goto L_0x00d1
        L_0x00cf:
            r1 = move-exception
            goto L_0x00e0
        L_0x00d1:
            r1 = 19
            if (r5 == 0) goto L_0x00d8
            r2 = 8
            goto L_0x00da
        L_0x00d8:
            r2 = 19
        L_0x00da:
            if (r2 == r1) goto L_0x00e3
            r5.close()     // Catch:{ all -> 0x00cf }
            goto L_0x00e3
        L_0x00e0:
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r0, r1)
        L_0x00e3:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1bSDK.valueOf(java.net.HttpURLConnection):java.lang.String");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v9, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v10, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v10, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v11, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v11, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void AFInAppEventType(java.lang.String r6, java.lang.String r7, int[] r8, int r9, java.lang.Object[] r10) {
        /*
            if (r7 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r7 = r7.getBytes(r0)
        L_0x0008:
            byte[] r7 = (byte[]) r7
            if (r6 == 0) goto L_0x0010
            char[] r6 = r6.toCharArray()
        L_0x0010:
            char[] r6 = (char[]) r6
            java.lang.Object r0 = com.appsflyer.internal.AFg1hSDK.AFInAppEventType
            monitor-enter(r0)
            char[] r1 = onConversionDataSuccess     // Catch:{ all -> 0x00a9 }
            int r2 = onAttributionFailureNative     // Catch:{ all -> 0x00a9 }
            boolean r3 = onDeepLinking     // Catch:{ all -> 0x00a9 }
            r4 = 0
            if (r3 == 0) goto L_0x004b
            int r6 = r7.length     // Catch:{ all -> 0x00a9 }
            com.appsflyer.internal.AFg1hSDK.valueOf = r6     // Catch:{ all -> 0x00a9 }
            char[] r6 = new char[r6]     // Catch:{ all -> 0x00a9 }
            com.appsflyer.internal.AFg1hSDK.values = r4     // Catch:{ all -> 0x00a9 }
        L_0x0025:
            int r8 = com.appsflyer.internal.AFg1hSDK.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.appsflyer.internal.AFg1hSDK.valueOf     // Catch:{ all -> 0x00a9 }
            if (r8 >= r3) goto L_0x0042
            int r8 = com.appsflyer.internal.AFg1hSDK.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.appsflyer.internal.AFg1hSDK.valueOf     // Catch:{ all -> 0x00a9 }
            int r3 = r3 + -1
            int r5 = com.appsflyer.internal.AFg1hSDK.values     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r5
            byte r3 = r7[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 + r9
            char r3 = r1[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x00a9 }
            r6[r8] = r3     // Catch:{ all -> 0x00a9 }
            int r5 = r5 + 1
            com.appsflyer.internal.AFg1hSDK.values = r5     // Catch:{ all -> 0x00a9 }
            goto L_0x0025
        L_0x0042:
            java.lang.String r7 = new java.lang.String     // Catch:{ all -> 0x00a9 }
            r7.<init>(r6)     // Catch:{ all -> 0x00a9 }
            monitor-exit(r0)     // Catch:{ all -> 0x00a9 }
            r10[r4] = r7
            return
        L_0x004b:
            boolean r7 = onResponseNative     // Catch:{ all -> 0x00a9 }
            if (r7 == 0) goto L_0x007c
            int r7 = r6.length     // Catch:{ all -> 0x00a9 }
            com.appsflyer.internal.AFg1hSDK.valueOf = r7     // Catch:{ all -> 0x00a9 }
            char[] r7 = new char[r7]     // Catch:{ all -> 0x00a9 }
            com.appsflyer.internal.AFg1hSDK.values = r4     // Catch:{ all -> 0x00a9 }
        L_0x0056:
            int r8 = com.appsflyer.internal.AFg1hSDK.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.appsflyer.internal.AFg1hSDK.valueOf     // Catch:{ all -> 0x00a9 }
            if (r8 >= r3) goto L_0x0073
            int r8 = com.appsflyer.internal.AFg1hSDK.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.appsflyer.internal.AFg1hSDK.valueOf     // Catch:{ all -> 0x00a9 }
            int r3 = r3 + -1
            int r5 = com.appsflyer.internal.AFg1hSDK.values     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r5
            char r3 = r6[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r9
            char r3 = r1[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x00a9 }
            r7[r8] = r3     // Catch:{ all -> 0x00a9 }
            int r5 = r5 + 1
            com.appsflyer.internal.AFg1hSDK.values = r5     // Catch:{ all -> 0x00a9 }
            goto L_0x0056
        L_0x0073:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x00a9 }
            r6.<init>(r7)     // Catch:{ all -> 0x00a9 }
            monitor-exit(r0)     // Catch:{ all -> 0x00a9 }
            r10[r4] = r6
            return
        L_0x007c:
            int r6 = r8.length     // Catch:{ all -> 0x00a9 }
            com.appsflyer.internal.AFg1hSDK.valueOf = r6     // Catch:{ all -> 0x00a9 }
            char[] r6 = new char[r6]     // Catch:{ all -> 0x00a9 }
            com.appsflyer.internal.AFg1hSDK.values = r4     // Catch:{ all -> 0x00a9 }
        L_0x0083:
            int r7 = com.appsflyer.internal.AFg1hSDK.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.appsflyer.internal.AFg1hSDK.valueOf     // Catch:{ all -> 0x00a9 }
            if (r7 >= r3) goto L_0x00a0
            int r7 = com.appsflyer.internal.AFg1hSDK.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.appsflyer.internal.AFg1hSDK.valueOf     // Catch:{ all -> 0x00a9 }
            int r3 = r3 + -1
            int r5 = com.appsflyer.internal.AFg1hSDK.values     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r5
            r3 = r8[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r9
            char r3 = r1[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x00a9 }
            r6[r7] = r3     // Catch:{ all -> 0x00a9 }
            int r5 = r5 + 1
            com.appsflyer.internal.AFg1hSDK.values = r5     // Catch:{ all -> 0x00a9 }
            goto L_0x0083
        L_0x00a0:
            java.lang.String r7 = new java.lang.String     // Catch:{ all -> 0x00a9 }
            r7.<init>(r6)     // Catch:{ all -> 0x00a9 }
            monitor-exit(r0)     // Catch:{ all -> 0x00a9 }
            r10[r4] = r7
            return
        L_0x00a9:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1bSDK.AFInAppEventType(java.lang.String, java.lang.String, int[], int, java.lang.Object[]):void");
    }
}
