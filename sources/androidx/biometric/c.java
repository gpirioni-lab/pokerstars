package androidx.biometric;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.biometric.BiometricPrompt;

class c {
    static String a(int i10) {
        return i10 != 15 ? i10 != 255 ? i10 != 32768 ? i10 != 32783 ? i10 != 33023 ? String.valueOf(i10) : "BIOMETRIC_WEAK | DEVICE_CREDENTIAL" : "BIOMETRIC_STRONG | DEVICE_CREDENTIAL" : "DEVICE_CREDENTIAL" : "BIOMETRIC_WEAK" : "BIOMETRIC_STRONG";
    }

    static int b(@NonNull BiometricPrompt.d dVar, @Nullable BiometricPrompt.c cVar) {
        int i10;
        if (dVar.a() != 0) {
            return dVar.a();
        }
        if (cVar != null) {
            i10 = 15;
        } else {
            i10 = 255;
        }
        if (dVar.g()) {
            return 32768 | i10;
        }
        return i10;
    }

    static boolean c(int i10) {
        return (i10 & 32768) != 0;
    }

    static boolean d(int i10) {
        return (i10 & 32767) != 0;
    }

    static boolean e(int i10) {
        if (i10 == 15 || i10 == 255) {
            return true;
        }
        if (i10 != 32768) {
            if (i10 == 32783) {
                int i11 = Build.VERSION.SDK_INT;
                if (i11 < 28 || i11 > 29) {
                    return true;
                }
                return false;
            } else if (i10 == 33023 || i10 == 0) {
                return true;
            } else {
                return false;
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            return true;
        } else {
            return false;
        }
    }

    static boolean f(int i10) {
        return (i10 & 255) == 255;
    }
}
