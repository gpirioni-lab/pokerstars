package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

class r {

    @RequiresApi
    private static class a {
        static boolean a(@NonNull KeyguardManager keyguardManager) {
            return keyguardManager.isKeyguardSecure();
        }
    }

    @RequiresApi
    private static class b {
        @Nullable
        static KeyguardManager a(@NonNull Context context) {
            return (KeyguardManager) context.getSystemService(KeyguardManager.class);
        }

        static boolean b(@NonNull KeyguardManager keyguardManager) {
            return keyguardManager.isDeviceSecure();
        }
    }

    @Nullable
    static KeyguardManager a(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return b.a(context);
        }
        Object systemService = context.getSystemService("keyguard");
        if (systemService instanceof KeyguardManager) {
            return (KeyguardManager) systemService;
        }
        return null;
    }

    static boolean b(@NonNull Context context) {
        KeyguardManager a10 = a(context);
        if (a10 == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            return b.b(a10);
        }
        return a.a(a10);
    }
}
