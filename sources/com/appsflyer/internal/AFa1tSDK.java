package com.appsflyer.internal;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import java.util.HashMap;
import java.util.Map;

public abstract class AFa1tSDK {
    @Nullable
    public String AFInAppEventParameterName;
    @Nullable
    public Map<String, Object> AFInAppEventType;
    @Nullable
    public AppsFlyerRequestListener AFKeystoreWrapper;
    public String AFLogger;
    private final boolean AFVersionDeclaration;
    @Nullable
    public String afDebugLog;
    public String afErrorLog;
    private byte[] afErrorLogForExcManagerOnly;
    public int afInfoLog;
    public String afRDLog;
    public String valueOf;
    public final Map<String, Object> values;

    public AFa1tSDK() {
        this((String) null, (String) null, (Boolean) null);
    }

    public final boolean AFInAppEventParameterName() {
        return this.afErrorLog == null && this.valueOf == null;
    }

    public final AFa1tSDK AFInAppEventType(String str, Object obj) {
        synchronized (this.values) {
            this.values.put(str, obj);
        }
        return this;
    }

    public final Map<String, Object> AFKeystoreWrapper() {
        return this.values;
    }

    public boolean AFLogger() {
        return true;
    }

    public boolean afErrorLog() {
        return true;
    }

    public boolean afInfoLog() {
        return true;
    }

    public boolean afRDLog() {
        return false;
    }

    public final AFa1tSDK valueOf(Map<String, ?> map) {
        synchronized (map) {
            this.values.putAll(map);
        }
        return this;
    }

    public abstract AFd1tSDK valueOf();

    public AFa1tSDK values(String str) {
        this.AFLogger = str;
        return this;
    }

    public AFa1tSDK(@Nullable String str, @Nullable String str2, @Nullable Boolean bool) {
        this.values = new HashMap();
        this.afErrorLog = str;
        this.AFLogger = str2;
        this.AFVersionDeclaration = bool != null ? bool.booleanValue() : true;
    }

    @NonNull
    protected static String AFKeystoreWrapper(String str) {
        String AFKeystoreWrapper2 = AFa1bSDK.values().valueOf().AFInAppEventParameterName().AFKeystoreWrapper();
        return AFKeystoreWrapper2 != null ? Uri.parse(str).buildUpon().appendQueryParameter(AppsFlyerProperties.CHANNEL, AFKeystoreWrapper2).build().toString() : str;
    }

    public final AFa1tSDK AFInAppEventParameterName(byte[] bArr) {
        this.afErrorLogForExcManagerOnly = bArr;
        return this;
    }

    public final AFa1tSDK values(int i10) {
        this.afInfoLog = i10;
        synchronized (this.values) {
            if (this.values.containsKey("counter")) {
                this.values.put("counter", Integer.toString(i10));
            }
            if (this.values.containsKey("launch_counter")) {
                this.values.put("launch_counter", Integer.toString(i10));
            }
        }
        return this;
    }

    public final boolean AFInAppEventType() {
        return this.AFVersionDeclaration;
    }

    public final byte[] values() {
        return this.afErrorLogForExcManagerOnly;
    }

    public static boolean values(double d10) {
        if (d10 < 0.0d || d10 >= 1.0d) {
            return false;
        }
        if (d10 == 0.0d) {
            return true;
        }
        int i10 = (int) (1.0d / d10);
        int i11 = i10 + 1;
        if (i11 > 0) {
            return ((int) ((Math.random() * ((double) (i11 - 1))) + 1.0d)) != i10;
        }
        throw new IllegalArgumentException("Unsupported max value");
    }
}
