package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

public class AFb1zSDK {
    @NonNull
    public final Map<String, String> AFInAppEventParameterName;
    @NonNull
    public final String AFInAppEventType;
    @NonNull
    public final String AFKeystoreWrapper;
    @Nullable
    private final byte[] AFLogger;
    private final boolean afDebugLog;
    public int afErrorLog;
    private boolean afInfoLog;
    private final boolean afRDLog;
    public boolean valueOf;
    public boolean values;

    public AFb1zSDK() {
    }

    public AFb1zSDK(String str, byte[] bArr, String str2, Map<String, String> map, boolean z10) {
        this(str, bArr, str2, map, z10, true);
    }

    public static Map<String, String> AFInAppEventType(Map<String, String> map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry next : map.entrySet()) {
            try {
                hashMap.put(URLEncoder.encode((String) next.getKey(), "utf-8"), URLEncoder.encode((String) next.getValue(), "utf-8"));
            } catch (UnsupportedEncodingException e10) {
                AFLogger.afErrorLogForExcManagerOnly("failed to encode map", e10);
            }
        }
        return hashMap;
    }

    public final boolean AFInAppEventParameterName() {
        return this.afDebugLog;
    }

    public final boolean AFKeystoreWrapper() {
        return this.afInfoLog;
    }

    public final boolean AFLogger() {
        return this.values;
    }

    public final AFb1zSDK valueOf(int i10) {
        this.afErrorLog = i10;
        return this;
    }

    public final boolean values() {
        return this.afRDLog;
    }

    public AFb1zSDK(String str, byte[] bArr, String str2, Map<String, String> map, boolean z10, boolean z11) {
        this.afInfoLog = true;
        this.valueOf = false;
        this.values = true;
        this.afErrorLog = -1;
        this.AFKeystoreWrapper = str;
        this.AFLogger = bArr;
        this.AFInAppEventType = str2;
        this.AFInAppEventParameterName = map;
        this.afRDLog = z10;
        this.afDebugLog = z11;
    }

    public final boolean valueOf() {
        return this.valueOf;
    }

    @Nullable
    public final byte[] AFInAppEventType() {
        return this.AFLogger;
    }

    public AFb1zSDK(String str, String str2) {
        this(str, (byte[]) null, str2, new HashMap(), false);
    }
}
