package com.geocomply.core;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.geocomply.client.getCode;
import com.geocomply.client.getMessage;
import java.util.HashMap;
import java.util.Locale;

public final class values {
    @SuppressLint({"UseSparseArrays"})
    public static final HashMap<Integer, String> BuildConfig;
    @SuppressLint({"UseSparseArrays"})
    public static final HashMap<Integer, String> CancelReason;
    @SuppressLint({"UseSparseArrays"})
    public static final HashMap<Integer, String> ClientDeviceConfigListenerNotFoundException;
    public static Locale getCode = Locale.US;
    @SuppressLint({"UseSparseArrays"})
    public static final HashMap<Integer, String> valueOf;
    public static final HashMap<String, getMessage> values = ((HashMap) ((Class) getCode.CancelReason((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 32, 1921 - TextUtils.indexOf("", '0', 0), (char) (ViewConfiguration.getScrollBarSize() >> 8))).getDeclaredConstructor((Class[]) null).newInstance((Object[]) null));

    static {
        try {
            HashMap<Integer, String> hashMap = new HashMap<>();
            CancelReason = hashMap;
            hashMap.put(0, "UNKNOWN");
            hashMap.put(1, "LEGACY");
            hashMap.put(4, "11N");
            hashMap.put(5, "11AC");
            hashMap.put(6, "11AX");
            hashMap.put(7, "11AD");
            hashMap.put(8, "11BE");
            HashMap<Integer, String> hashMap2 = new HashMap<>();
            BuildConfig = hashMap2;
            hashMap2.put(-1, "UNKNOWN");
            hashMap2.put(0, "OPEN");
            hashMap2.put(1, "WEP");
            hashMap2.put(2, "PSK");
            hashMap2.put(3, "EAP");
            hashMap2.put(4, "SAE");
            hashMap2.put(5, "EAP_WPA3_ENTERPRISE_192_BIT");
            hashMap2.put(6, "OWE");
            hashMap2.put(7, "WAPI_PSK");
            hashMap2.put(8, "WAPI_CERT");
            hashMap2.put(9, "EAP_WPA3_ENTERPRISE");
            hashMap2.put(10, "OSEN");
            hashMap2.put(11, "PASSPOINT_R1_R2");
            hashMap2.put(12, "PASSPOINT_R3");
            hashMap2.put(13, "DPP");
            HashMap<Integer, String> hashMap3 = new HashMap<>();
            valueOf = hashMap3;
            hashMap3.put(0, "NONE");
            hashMap3.put(1, "PRIMARY_SERVING");
            hashMap3.put(2, "SECONDARY_SERVING");
            hashMap3.put(Integer.MAX_VALUE, "UNKNOWN");
            HashMap<Integer, String> hashMap4 = new HashMap<>();
            ClientDeviceConfigListenerNotFoundException = hashMap4;
            hashMap4.put(0, "social_entertainment");
            hashMap4.put(1, "multimedia");
            hashMap4.put(2, "multimedia");
            hashMap4.put(3, "multimedia");
            hashMap4.put(4, "social_entertainment");
            hashMap4.put(5, "social_entertainment");
            hashMap4.put(6, "utilities");
            hashMap4.put(7, "utilities");
            hashMap4.put(8, "utilities");
            hashMap4.put(-1, "others");
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }
}
