package com.appsflyer.internal;

import android.os.Build;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.appsflyer.AFLogger;
import com.appsflyer.deeplink.DeepLink;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.AFc1tSDK;
import com.appsflyer.internal.AFf1jSDK;
import com.sumsub.sentry.q;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

public final class AFb1oSDK extends AFe1bSDK {
    int AFLogger$LogLevel;
    final AFf1iSDK AFVersionDeclaration;
    private final ExecutorService AppsFlyer2dXConversionCallback;
    private final List<AFf1jSDK> afErrorLogForExcManagerOnly = new ArrayList();
    private final AFe1hSDK afWarnLog;
    private final CountDownLatch getLevel = new CountDownLatch(1);
    private final AFb1sSDK init;
    private final AFe1pSDK onAppOpenAttributionNative;
    private int onAttributionFailureNative;
    private boolean onDeepLinkingNative;
    private final AFb1ySDK onInstallConversionDataLoadedNative;
    private final AFb1gSDK onInstallConversionFailureNative;
    private int onResponseErrorNative;

    /* renamed from: com.appsflyer.internal.AFb1oSDK$2  reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] AFInAppEventType;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.appsflyer.internal.AFf1jSDK$AFa1vSDK[] r0 = com.appsflyer.internal.AFf1jSDK.AFa1vSDK.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                AFInAppEventType = r0
                com.appsflyer.internal.AFf1jSDK$AFa1vSDK r1 = com.appsflyer.internal.AFf1jSDK.AFa1vSDK.FINISHED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = AFInAppEventType     // Catch:{ NoSuchFieldError -> 0x001d }
                com.appsflyer.internal.AFf1jSDK$AFa1vSDK r1 = com.appsflyer.internal.AFf1jSDK.AFa1vSDK.STARTED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1oSDK.AnonymousClass2.<clinit>():void");
        }
    }

    public AFb1oSDK(AFc1ySDK aFc1ySDK) {
        super((String) null, AFg1wSDK.getLevel, Boolean.FALSE, Boolean.TRUE, (Boolean) null);
        this.afWarnLog = aFc1ySDK.afErrorLog();
        this.onInstallConversionFailureNative = aFc1ySDK.AFInAppEventParameterName();
        this.onAppOpenAttributionNative = aFc1ySDK.getLevel();
        this.AFVersionDeclaration = aFc1ySDK.AFVersionDeclaration();
        this.AppsFlyer2dXConversionCallback = aFc1ySDK.AFInAppEventType();
        this.onInstallConversionDataLoadedNative = aFc1ySDK.afErrorLogForExcManagerOnly();
        this.init = aFc1ySDK.onInstallConversionDataLoadedNative();
    }

    @Nullable
    private Map<String, Object> AFInAppEventParameterName(final AFc1tSDK.AFa1wSDK aFa1wSDK) {
        Boolean bool;
        boolean z10 = false;
        if (!(aFa1wSDK == null || aFa1wSDK.AFInAppEventParameterName == null || ((bool = aFa1wSDK.AFInAppEventType) != null && bool.booleanValue()))) {
            z10 = true;
        }
        if (z10) {
            return new HashMap<String, Object>() {
                {
                    put(SessionDescription.ATTR_TYPE, "unhashed");
                    put("value", aFa1wSDK.AFInAppEventParameterName);
                }
            };
        }
        return null;
    }

    /* access modifiers changed from: private */
    public void AFLogger$LogLevel() {
        String[] strArr;
        boolean z10 = true;
        this.onResponseErrorNative++;
        StringBuilder sb2 = new StringBuilder("[DDL] Preparing request ");
        sb2.append(this.onResponseErrorNative);
        AFLogger.afDebugLog(sb2.toString());
        if (this.onResponseErrorNative == 1) {
            AFa1bSDK values = AFa1bSDK.values();
            Map<String, Object> map = this.values;
            if (this.onInstallConversionFailureNative.valueOf.values("appsFlyerCount", 0) != 0) {
                z10 = false;
            }
            map.put("is_first", Boolean.valueOf(z10));
            Map<String, Object> map2 = this.values;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Locale.getDefault().getLanguage());
            sb3.append("-");
            sb3.append(Locale.getDefault().getCountry());
            map2.put("lang", sb3.toString());
            this.values.put(q.f32953g, Build.VERSION.RELEASE);
            this.values.put(SessionDescription.ATTR_TYPE, Build.MODEL);
            Map<String, Object> map3 = this.values;
            AFb1gSDK aFb1gSDK = this.onInstallConversionFailureNative;
            map3.put("request_id", AFa1aSDK.valueOf(aFb1gSDK.values, aFb1gSDK.valueOf));
            AFa1fSDK aFa1fSDK = values.afDebugLog;
            if (!(aFa1fSDK == null || (strArr = aFa1fSDK.AFKeystoreWrapper) == null)) {
                this.values.put("sharing_filter", strArr);
            }
            Map<String, Object> AFInAppEventParameterName = AFInAppEventParameterName(AFa1eSDK.AFInAppEventType(this.onInstallConversionFailureNative.values.values, new HashMap()));
            Map<String, Object> AFInAppEventParameterName2 = AFInAppEventParameterName(AFa1eSDK.valueOf(this.onInstallConversionFailureNative.values.values));
            if (AFInAppEventParameterName != null) {
                this.values.put("gaid", AFInAppEventParameterName);
            }
            if (AFInAppEventParameterName2 != null) {
                this.values.put("oaid", AFInAppEventParameterName2);
            }
        }
        Map<String, Object> map4 = this.values;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS", Locale.US);
        long currentTimeMillis = System.currentTimeMillis();
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        map4.put("timestamp", simpleDateFormat.format(new Date(currentTimeMillis)));
        this.values.put("request_count", Integer.valueOf(this.onResponseErrorNative));
        ArrayList arrayList = new ArrayList();
        for (AFf1jSDK values2 : this.afErrorLogForExcManagerOnly) {
            Map<String, String> values3 = values(values2);
            if (values3 != null) {
                arrayList.add(values3);
            }
        }
        if (!arrayList.isEmpty()) {
            this.values.put("referrers", arrayList);
        }
        values(init());
    }

    private boolean afWarnLog() {
        int i10;
        List list = (List) this.values.get("referrers");
        if (list != null) {
            i10 = list.size();
        } else {
            i10 = 0;
        }
        if (i10 >= this.AFLogger$LogLevel || this.values.containsKey("referrers")) {
            return false;
        }
        return true;
    }

    @VisibleForTesting
    private String init() {
        return new AFg1wSDK(this.onInstallConversionFailureNative).AFInAppEventType(this.onAppOpenAttributionNative.values, (String) this.values.get("timestamp"));
    }

    private static boolean valueOf(AFf1jSDK aFf1jSDK) {
        Long l10 = (Long) aFf1jSDK.valueOf.get("click_ts");
        if (l10 != null && System.currentTimeMillis() - TimeUnit.SECONDS.toMillis(l10.longValue()) < TimeUnit.DAYS.toMillis(1)) {
            return true;
        }
        return false;
    }

    private static Map<String, String> values(AFf1jSDK aFf1jSDK) {
        if (aFf1jSDK.afDebugLog != AFf1jSDK.AFa1vSDK.FINISHED) {
            return null;
        }
        HashMap hashMap = new HashMap();
        String str = (String) aFf1jSDK.valueOf.get("referrer");
        if (str == null) {
            return null;
        }
        hashMap.put("source", (String) aFf1jSDK.valueOf.get("source"));
        hashMap.put("value", str);
        return hashMap;
    }

    /* access modifiers changed from: package-private */
    public final void AFInAppEventType(AFf1jSDK aFf1jSDK) {
        if (valueOf(aFf1jSDK)) {
            this.afErrorLogForExcManagerOnly.add(aFf1jSDK);
            this.getLevel.countDown();
            StringBuilder sb2 = new StringBuilder("[DDL] Added non-organic ");
            sb2.append(aFf1jSDK.getClass().getSimpleName());
            AFLogger.afDebugLog(sb2.toString());
            return;
        }
        int i10 = this.onAttributionFailureNative + 1;
        this.onAttributionFailureNative = i10;
        if (i10 == this.AFLogger$LogLevel) {
            this.getLevel.countDown();
        }
    }

    public final DeepLinkResult afDebugLog() {
        DeepLinkResult.Error error;
        AFLogger.afDebugLog("[DDL] start");
        FutureTask futureTask = new FutureTask(new Callable<DeepLinkResult>() {
            public final /* synthetic */ Object call() throws Exception {
                AFb1oSDK aFb1oSDK = AFb1oSDK.this;
                ArrayList<AFf1jSDK> arrayList = new ArrayList<>();
                for (AFf1jSDK aFf1jSDK : aFb1oSDK.AFVersionDeclaration.AFKeystoreWrapper()) {
                    if (!(aFf1jSDK == null || aFf1jSDK.afDebugLog == AFf1jSDK.AFa1vSDK.NOT_STARTED)) {
                        arrayList.add(aFf1jSDK);
                    }
                }
                aFb1oSDK.AFLogger$LogLevel = arrayList.size();
                for (AFf1jSDK aFf1jSDK2 : arrayList) {
                    int i10 = AnonymousClass2.AFInAppEventType[aFf1jSDK2.afDebugLog.ordinal()];
                    if (i10 == 1) {
                        StringBuilder sb2 = new StringBuilder("[DDL] ");
                        sb2.append(aFf1jSDK2.valueOf.get("source"));
                        sb2.append(" referrer collected earlier");
                        AFLogger.afDebugLog(sb2.toString());
                        aFb1oSDK.AFInAppEventType(aFf1jSDK2);
                    } else if (i10 == 2) {
                        aFf1jSDK2.addObserver(new Observer(aFf1jSDK2) {
                            private /* synthetic */ AFf1jSDK AFKeystoreWrapper;

                            {
                                this.AFKeystoreWrapper = r2;
                            }

                            public final void update(Observable observable, Object obj) {
                                StringBuilder sb2 = new StringBuilder("[DDL] ");
                                sb2.append(this.AFKeystoreWrapper.valueOf.get("source"));
                                sb2.append(" referrer collected via observer");
                                AFLogger.afDebugLog(sb2.toString());
                                AFb1oSDK.this.AFInAppEventType((AFf1jSDK) observable);
                            }
                        });
                    }
                }
                AFb1oSDK.this.AFLogger$LogLevel();
                return AFb1oSDK.valueOf(AFb1oSDK.this);
            }
        });
        this.AppsFlyer2dXConversionCallback.execute(futureTask);
        try {
            DeepLinkResult deepLinkResult = (DeepLinkResult) futureTask.get(this.init.afRDLog, TimeUnit.MILLISECONDS);
            this.afWarnLog.AFInAppEventParameterName(deepLinkResult, this.init.afRDLog);
            this.init.AFInAppEventType(deepLinkResult);
            return deepLinkResult;
        } catch (InterruptedException | ExecutionException e10) {
            AFLogger.afErrorLog("[DDL] Error occurred", e10, true);
            if (e10.getCause() instanceof IOException) {
                error = DeepLinkResult.Error.NETWORK;
            } else {
                error = DeepLinkResult.Error.UNEXPECTED;
            }
            DeepLinkResult deepLinkResult2 = new DeepLinkResult((DeepLink) null, error);
            this.afWarnLog.AFInAppEventParameterName(deepLinkResult2, this.init.afRDLog);
            this.init.AFInAppEventType(deepLinkResult2);
            return deepLinkResult2;
        } catch (TimeoutException e11) {
            AFLogger.afErrorLogForExcManagerOnly("[DDL] Timeout", e11);
            StringBuilder sb2 = new StringBuilder("[DDL] Timeout, didn't manage to find deferred deep link after ");
            sb2.append(this.onResponseErrorNative);
            sb2.append(" attempt(s) within ");
            sb2.append(this.init.afRDLog);
            sb2.append(" milliseconds");
            AFLogger.afDebugLog(sb2.toString());
            DeepLinkResult deepLinkResult3 = new DeepLinkResult((DeepLink) null, DeepLinkResult.Error.TIMEOUT);
            this.afWarnLog.AFInAppEventParameterName(deepLinkResult3, this.init.afRDLog);
            this.init.AFInAppEventType(deepLinkResult3);
            return deepLinkResult3;
        }
    }

    public final AFd1tSDK valueOf() {
        return AFd1tSDK.DLSDK;
    }

    static /* synthetic */ DeepLinkResult valueOf(AFb1oSDK aFb1oSDK) throws IOException, JSONException, InterruptedException {
        DeepLink deepLink;
        while (true) {
            AFe1hSDK aFe1hSDK = aFb1oSDK.afWarnLog;
            int i10 = aFb1oSDK.onResponseErrorNative;
            if (i10 <= 0 || i10 > 2) {
                AFLogger.afErrorLogForExcManagerOnly("Unexpected ddl requestCount - start", new IllegalStateException("Metrics: Unexpected ddl requestCount = ".concat(String.valueOf(i10))));
            } else {
                int i11 = i10 - 1;
                aFe1hSDK.afInfoLog[i11] = System.currentTimeMillis();
                if (i11 == 0) {
                    long j10 = aFe1hSDK.afDebugLog;
                    if (j10 != 0) {
                        aFe1hSDK.valueOf.put("from_fg", Long.valueOf(aFe1hSDK.afInfoLog[i11] - j10));
                        aFe1hSDK.AFInAppEventType.values("ddl", new JSONObject(aFe1hSDK.valueOf).toString());
                    } else {
                        AFLogger.afInfoLog("Metrics: fg ts is missing");
                    }
                }
            }
            HttpURLConnection values = new AFa1sSDK(aFb1oSDK, aFb1oSDK.onInstallConversionDataLoadedNative).values(aFb1oSDK.onAppOpenAttributionNative.values);
            AFe1hSDK aFe1hSDK2 = aFb1oSDK.afWarnLog;
            int i12 = aFb1oSDK.onResponseErrorNative;
            if (i12 <= 0 || i12 > 2) {
                AFLogger.afErrorLogForExcManagerOnly("Unexpected ddl requestCount - end", new IllegalStateException("Metrics: Unexpected ddl requestCount = ".concat(String.valueOf(i12))));
            } else {
                int i13 = i12 - 1;
                aFe1hSDK2.afRDLog[i13] = System.currentTimeMillis();
                long j11 = aFe1hSDK2.afInfoLog[i13];
                if (j11 != 0) {
                    long[] jArr = aFe1hSDK2.afErrorLog;
                    jArr[i13] = aFe1hSDK2.afRDLog[i13] - j11;
                    aFe1hSDK2.valueOf.put("net", jArr);
                    aFe1hSDK2.AFInAppEventType.values("ddl", new JSONObject(aFe1hSDK2.valueOf).toString());
                } else {
                    StringBuilder sb2 = new StringBuilder("Metrics: ddlStart[");
                    sb2.append(i13);
                    sb2.append("] ts is missing");
                    AFLogger.afInfoLog(sb2.toString());
                }
            }
            if (values.getResponseCode() == 200) {
                JSONObject jSONObject = new JSONObject(AFa1bSDK.valueOf(values));
                aFb1oSDK.onDeepLinkingNative = jSONObject.optBoolean("is_second_ping", true);
                if (!jSONObject.optBoolean("found")) {
                    deepLink = null;
                } else {
                    deepLink = DeepLink.AFInAppEventType(jSONObject.optJSONObject("click_event"));
                    deepLink.values.put("is_deferred", true);
                }
                if (deepLink != null) {
                    return new DeepLinkResult(deepLink, (DeepLinkResult.Error) null);
                }
                if (aFb1oSDK.onResponseErrorNative <= 1 && aFb1oSDK.afWarnLog() && aFb1oSDK.onDeepLinkingNative) {
                    AFLogger.afDebugLog("[DDL] Waiting for referrers...");
                    aFb1oSDK.getLevel.await();
                    AFe1hSDK aFe1hSDK3 = aFb1oSDK.afWarnLog;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j12 = aFe1hSDK3.afRDLog[0];
                    if (j12 != 0) {
                        aFe1hSDK3.valueOf.put("rfr_wait", Long.valueOf(currentTimeMillis - j12));
                        aFe1hSDK3.AFInAppEventType.values("ddl", new JSONObject(aFe1hSDK3.valueOf).toString());
                    } else {
                        AFLogger.afInfoLog("Metrics: ddlEnd[0] ts is missing");
                    }
                    if (aFb1oSDK.onAttributionFailureNative == aFb1oSDK.AFLogger$LogLevel) {
                        return new DeepLinkResult((DeepLink) null, (DeepLinkResult.Error) null);
                    }
                    aFb1oSDK.AFLogger$LogLevel();
                }
            } else {
                StringBuilder sb3 = new StringBuilder("[DDL] Error occurred. Server response code = ");
                sb3.append(values.getResponseCode());
                AFLogger.afDebugLog(sb3.toString());
                return new DeepLinkResult((DeepLink) null, DeepLinkResult.Error.HTTP_STATUS_CODE);
            }
        }
        return new DeepLinkResult((DeepLink) null, (DeepLinkResult.Error) null);
    }
}
