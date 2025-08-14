package androidx.biometric;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

class t {

    @RequiresApi
    private static class a {
        static boolean a(@NonNull PackageManager packageManager) {
            return packageManager.hasSystemFeature("android.hardware.fingerprint");
        }
    }

    static boolean a(@Nullable Context context) {
        if (Build.VERSION.SDK_INT < 23 || context == null || context.getPackageManager() == null || !a.a(context.getPackageManager())) {
            return false;
        }
        return true;
    }
}
