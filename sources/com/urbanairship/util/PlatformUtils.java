package com.urbanairship.util;

import androidx.annotation.NonNull;
import com.urbanairship.http.RequestException;

public class PlatformUtils {
    public static final String AMAZON = "amazon";
    public static final String ANDROID = "android";
    public static final String UNKNOWN = "unknown";

    @NonNull
    public static String asString(int i10) {
        return i10 != 1 ? i10 != 2 ? UNKNOWN : "android" : "amazon";
    }

    @NonNull
    public static String getDeviceType(int i10) throws RequestException {
        String asString = asString(i10);
        if (!asString.equals(UNKNOWN)) {
            return asString;
        }
        throw new RequestException("Invalid platform");
    }

    public static boolean isPlatformValid(int i10) {
        return i10 == -1 || i10 == 1 || i10 == 2;
    }

    public static int parsePlatform(int i10) {
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                return -1;
            }
        }
        return i11;
    }
}
