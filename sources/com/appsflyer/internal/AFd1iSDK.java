package com.appsflyer.internal;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.google.firebase.messaging.Constants;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public final class AFd1iSDK extends AFd1uSDK<Map<String, Object>> {
    private static final int AFLogger = ((int) TimeUnit.SECONDS.toMillis(2));
    private final Context afDebugLog;
    private final Map<String, Object> afErrorLog;
    private final Uri afInfoLog;
    private Map<String, Object> afRDLog;
    private final List<String> getLevel;

    public AFd1iSDK(@NonNull Context context, @NonNull Map<String, Object> map, @NonNull Uri uri, @NonNull List<String> list) {
        super(AFd1tSDK.RESOLVE_ESP, new AFd1tSDK[]{AFd1tSDK.RC_CDN}, "ResolveEsp");
        this.afDebugLog = context;
        this.afErrorLog = map;
        this.afInfoLog = uri;
        this.getLevel = list;
    }

    private static Map<String, Object> values(Uri uri) {
        HashMap hashMap = new HashMap();
        try {
            StringBuilder sb2 = new StringBuilder("ESP deeplink resolving is started: ");
            sb2.append(uri.toString());
            AFLogger.afDebugLog(sb2.toString());
            HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(uri.toString()).openConnection()));
            httpURLConnection.setInstanceFollowRedirects(false);
            int i10 = AFLogger;
            httpURLConnection.setReadTimeout(i10);
            httpURLConnection.setConnectTimeout(i10);
            httpURLConnection.setRequestProperty("User-agent", "Dalvik/2.1.0 (Linux; U; Android 6.0.1; Nexus 5 Build/M4B30Z)");
            httpURLConnection.setRequestProperty("af-esp", "6.12.3");
            int responseCode = httpURLConnection.getResponseCode();
            hashMap.put("status", Integer.valueOf(responseCode));
            if (300 <= responseCode && responseCode <= 305) {
                hashMap.put("res", httpURLConnection.getHeaderField("Location"));
            }
            httpURLConnection.disconnect();
            AFLogger.afDebugLog("ESP deeplink resolving is finished");
        } catch (Throwable th2) {
            hashMap.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, th2.getLocalizedMessage());
            AFLogger.afErrorLog(th2.getMessage(), th2);
        }
        return hashMap;
    }

    public final long AFInAppEventType() {
        return 60000;
    }

    @NonNull
    public final AFc1bSDK AFKeystoreWrapper() throws Exception {
        String str;
        int i10;
        Uri uri;
        if (!values(this.afInfoLog.toString())) {
            AFa1bSDK.values().AFInAppEventType(this.afDebugLog, this.afErrorLog, this.afInfoLog);
            return AFc1bSDK.SUCCESS;
        }
        long currentTimeMillis = System.currentTimeMillis();
        String obj = this.afInfoLog.toString();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        Integer num = null;
        String str2 = null;
        while (true) {
            if (i11 >= 5) {
                break;
            }
            Map<String, Object> values = values(Uri.parse(obj));
            String str3 = (String) values.get("res");
            Integer num2 = (Integer) values.get("status");
            String str4 = (String) values.get(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
            if (str3 == null || !values(str3)) {
                Integer num3 = num2;
                str2 = str4;
                obj = str3;
                num = num3;
            } else {
                if (i11 < 4) {
                    arrayList.add(str3);
                }
                i11++;
                Integer num4 = num2;
                str2 = str4;
                obj = str3;
                num = num4;
            }
        }
        HashMap hashMap = new HashMap();
        if (obj != null) {
            str = obj;
        } else {
            str = "";
        }
        hashMap.put("res", str);
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = -1;
        }
        hashMap.put("status", Integer.valueOf(i10));
        if (str2 != null) {
            hashMap.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, str2);
        }
        if (!arrayList.isEmpty()) {
            hashMap.put("redirects", arrayList);
        }
        hashMap.put("latency", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
        synchronized (this.afErrorLog) {
            this.afErrorLog.put("af_deeplink_r", hashMap);
            this.afErrorLog.put("af_deeplink", this.afInfoLog.toString());
        }
        AFa1bSDK values2 = AFa1bSDK.values();
        Context context = this.afDebugLog;
        Map<String, Object> map = this.afErrorLog;
        if (obj != null) {
            uri = Uri.parse(obj);
        } else {
            uri = this.afInfoLog;
        }
        values2.AFInAppEventType(context, map, uri);
        this.afRDLog = hashMap;
        return AFc1bSDK.SUCCESS;
    }

    public final boolean valueOf() {
        return false;
    }

    private boolean values(String str) {
        if (str.contains("af_tranid=")) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder("Validate if link ");
        sb2.append(str);
        sb2.append(" belongs to ESP domains: ");
        sb2.append(this.getLevel);
        AFLogger.afRDLog(sb2.toString());
        try {
            return this.getLevel.contains(new URL(str).getHost());
        } catch (MalformedURLException e10) {
            AFLogger.afErrorLogForExcManagerOnly("MalformedURLException ESP link", e10);
            return false;
        }
    }
}
