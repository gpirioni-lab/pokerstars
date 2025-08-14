package com.urbanairship.util;

import android.content.Context;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.urbanairship.UALog;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import yi.i;

public abstract class UAStringUtil {
    @Nullable
    public static byte[] base64Decode(@Nullable String str) {
        if (isEmpty(str)) {
            return null;
        }
        try {
            return Base64.decode(str, 0);
        } catch (IllegalArgumentException unused) {
            UALog.v("Failed to decode string: %s", str);
            return null;
        }
    }

    @Nullable
    public static String base64DecodedString(@Nullable String str) {
        byte[] base64Decode = base64Decode(str);
        if (base64Decode == null) {
            return null;
        }
        try {
            return new String(base64Decode, WebComponentsConstants.UTF_8);
        } catch (UnsupportedEncodingException e10) {
            UALog.e(e10, "Failed to create string", new Object[0]);
            return null;
        }
    }

    @NonNull
    public static String byteToHex(@NonNull byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb2.append(String.format("%02x", new Object[]{Byte.valueOf(bArr[i10])}));
        }
        return sb2.toString();
    }

    public static boolean equals(@Nullable String str, @Nullable String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }

    @NonNull
    public static String generateSignedToken(@NonNull String str, @NonNull List<String> list) throws NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException {
        Mac instance = Mac.getInstance("HmacSHA256");
        instance.init(new SecretKeySpec(str.getBytes(WebComponentsConstants.UTF_8), "HmacSHA256"));
        return Base64.encodeToString(instance.doFinal(i.a(":", list).getBytes(WebComponentsConstants.UTF_8)), 0);
    }

    public static boolean isEmpty(@Nullable String str) {
        return str == null || str.length() == 0;
    }

    @NonNull
    public static String join(@NonNull Collection<String> collection, @NonNull String str) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(str);
            }
        }
        return sb2.toString();
    }

    @NonNull
    public static String namedStringResource(@NonNull Context context, @NonNull String str, @NonNull String str2) {
        int identifier = context.getResources().getIdentifier(str, "string", context.getApplicationInfo().packageName);
        if (identifier == 0) {
            return str2;
        }
        return context.getString(identifier);
    }

    @Nullable
    public static String nullIfEmpty(@Nullable String str) {
        if (isEmpty(str)) {
            return null;
        }
        return str;
    }

    @NonNull
    public static String repeat(@NonNull String str, int i10, @NonNull String str2) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (i11 < i10) {
            sb2.append(str);
            i11++;
            if (i11 != i10) {
                sb2.append(str2);
            }
        }
        return sb2.toString();
    }

    @Nullable
    public static String sha256(@Nullable String str) {
        if (str == null) {
            return null;
        }
        try {
            return byteToHex(MessageDigest.getInstance("SHA-256").digest(str.getBytes(WebComponentsConstants.UTF_8)));
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException e10) {
            UALog.e(e10, "Failed to encode string: %s", str);
            return null;
        }
    }

    @Nullable
    public static byte[] sha256Digest(@Nullable String str) {
        if (str == null) {
            return null;
        }
        try {
            return MessageDigest.getInstance("SHA-256").digest(str.getBytes(WebComponentsConstants.UTF_8));
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException e10) {
            UALog.e(e10, "Failed to encode string: %s", str);
            return null;
        }
    }
}
