package com.appsflyer.internal;

import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.google.common.primitives.UnsignedBytes;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class AFc1rSDK implements AFc1tSDK {
    @NotNull
    private final AFc1uSDK AFInAppEventParameterName;

    public AFc1rSDK() {
    }

    public AFc1rSDK(AFc1uSDK aFc1uSDK) {
        this.AFInAppEventParameterName = aFc1uSDK;
    }

    public static String AFInAppEventParameterName(String str, String str2) {
        try {
            Mac instance = Mac.getInstance("HmacSHA256");
            instance.init(new SecretKeySpec(str2.getBytes(Charset.defaultCharset()), "HmacSHA256"));
            return AFInAppEventType(instance.doFinal(str.getBytes(Charset.defaultCharset()))).toLowerCase(Locale.getDefault());
        } catch (InvalidKeyException | NoSuchAlgorithmException e10) {
            AFLogger.afErrorLog(e10.getMessage(), e10, true);
            return e10.getMessage();
        }
    }

    private static String AFInAppEventType(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            sb2.append(Integer.toString((b10 & UnsignedBytes.MAX_VALUE) + 256, 16).substring(1));
        }
        return sb2.toString();
    }

    @Nullable
    public static byte[] AFKeystoreWrapper(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance("SHA-256");
            instance.update(str.getBytes(Charset.defaultCharset()));
            return instance.digest();
        } catch (Exception e10) {
            AFLogger.afErrorLog("Error turning string to SHA-256 byte array", e10);
            return null;
        }
    }

    @NotNull
    public static final List<StackTraceElement> values(@NotNull Throwable th2) {
        StackTraceElement[] stackTrace = th2.getStackTrace();
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTrace) {
            if (!r.R(stackTraceElement.getClassName(), "com.appsflyer", false, 2, (Object) null)) {
                stackTraceElement = null;
            }
            if (stackTraceElement != null) {
                arrayList.add(stackTraceElement);
            }
        }
        return arrayList;
    }

    public final void valueOf(byte[] bArr, Map<String, String> map, int i10) {
        if (new AFc1pSDK(bArr, map, 2000).valueOf()) {
            this.AFInAppEventParameterName.AFInAppEventType();
        }
    }

    public static boolean AFInAppEventType(Map<String, Object> map, String[] strArr, AFb1gSDK aFb1gSDK) throws IllegalStateException {
        if (map == null || map.isEmpty()) {
            return false;
        }
        for (String containsKey : strArr) {
            if (!map.containsKey(containsKey)) {
                return false;
            }
        }
        String str = (String) map.remove("sig");
        if (str == null) {
            return false;
        }
        String valueOf = AFb1gSDK.valueOf();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(new JSONObject(map));
        sb2.append(valueOf);
        return AFInAppEventParameterName(sb2.toString(), AFa1aSDK.valueOf(aFb1gSDK.values, aFb1gSDK.valueOf)).equals(str);
    }

    public static String values(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance("SHA-256");
            instance.update(str.getBytes(Charset.defaultCharset()));
            return AFInAppEventType(instance.digest());
        } catch (Exception e10) {
            AFLogger.afErrorLog("Error turning data to SHA-256 string", e10);
            return null;
        }
    }
}
