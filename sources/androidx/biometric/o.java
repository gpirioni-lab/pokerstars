package androidx.biometric;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;

class o {
    static boolean a(@NonNull Context context, String str) {
        if (Build.VERSION.SDK_INT >= 30) {
            return false;
        }
        return b(context, str, u.assume_strong_biometrics_models);
    }

    private static boolean b(@NonNull Context context, String str, int i10) {
        if (str == null) {
            return false;
        }
        for (String equals : context.getResources().getStringArray(i10)) {
            if (str.equals(equals)) {
                return true;
            }
        }
        return false;
    }

    private static boolean c(@NonNull Context context, String str, int i10) {
        if (str == null) {
            return false;
        }
        for (String startsWith : context.getResources().getStringArray(i10)) {
            if (str.startsWith(startsWith)) {
                return true;
            }
        }
        return false;
    }

    private static boolean d(@NonNull Context context, String str, int i10) {
        if (str == null) {
            return false;
        }
        for (String equalsIgnoreCase : context.getResources().getStringArray(i10)) {
            if (str.equalsIgnoreCase(equalsIgnoreCase)) {
                return true;
            }
        }
        return false;
    }

    static boolean e(@NonNull Context context, String str) {
        if (Build.VERSION.SDK_INT != 29) {
            return false;
        }
        return b(context, str, u.delay_showing_prompt_models);
    }

    static boolean f(@NonNull Context context, String str) {
        if (Build.VERSION.SDK_INT != 28) {
            return false;
        }
        return c(context, str, u.hide_fingerprint_instantly_prefixes);
    }

    static boolean g(@NonNull Context context, String str, String str2) {
        if (Build.VERSION.SDK_INT != 28) {
            return false;
        }
        if (d(context, str, u.crypto_fingerprint_fallback_vendors) || c(context, str2, u.crypto_fingerprint_fallback_prefixes)) {
            return true;
        }
        return false;
    }
}
