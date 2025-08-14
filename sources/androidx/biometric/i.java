package androidx.biometric;

import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class i {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final d f1592a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final BiometricManager f1593b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final androidx.core.hardware.fingerprint.a f1594c;

    @RequiresApi
    private static class a {
        static int a(@NonNull BiometricManager biometricManager) {
            return biometricManager.canAuthenticate();
        }

        @Nullable
        static BiometricManager b(@NonNull Context context) {
            return (BiometricManager) context.getSystemService(BiometricManager.class);
        }

        @Nullable
        static Method c() {
            try {
                return BiometricManager.class.getMethod("canAuthenticate", new Class[]{BiometricPrompt.CryptoObject.class});
            } catch (NoSuchMethodException unused) {
                return null;
            }
        }
    }

    @RequiresApi
    private static class b {
        static int a(@NonNull BiometricManager biometricManager, int i10) {
            return biometricManager.canAuthenticate(i10);
        }
    }

    private static class c implements d {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final Context f1595a;

        c(@NonNull Context context) {
            this.f1595a = context.getApplicationContext();
        }

        public boolean a() {
            return r.a(this.f1595a) != null;
        }

        public boolean b() {
            return r.b(this.f1595a);
        }

        public boolean c() {
            return o.a(this.f1595a, Build.MODEL);
        }

        @Nullable
        public androidx.core.hardware.fingerprint.a d() {
            return androidx.core.hardware.fingerprint.a.b(this.f1595a);
        }

        @RequiresApi
        @Nullable
        public BiometricManager e() {
            return a.b(this.f1595a);
        }

        public boolean f() {
            return t.a(this.f1595a);
        }
    }

    @VisibleForTesting
    interface d {
        boolean a();

        boolean b();

        boolean c();

        @Nullable
        androidx.core.hardware.fingerprint.a d();

        @RequiresApi
        @Nullable
        BiometricManager e();

        boolean f();
    }

    @VisibleForTesting
    i(@NonNull d dVar) {
        BiometricManager biometricManager;
        this.f1592a = dVar;
        int i10 = Build.VERSION.SDK_INT;
        androidx.core.hardware.fingerprint.a aVar = null;
        if (i10 >= 29) {
            biometricManager = dVar.e();
        } else {
            biometricManager = null;
        }
        this.f1593b = biometricManager;
        this.f1594c = i10 <= 29 ? dVar.d() : aVar;
    }

    private int b(int i10) {
        if (!c.e(i10)) {
            return -2;
        }
        if (i10 == 0 || !this.f1592a.a()) {
            return 12;
        }
        if (!c.c(i10)) {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 == 29) {
                if (c.f(i10)) {
                    return f();
                }
                return e();
            } else if (i11 != 28) {
                return c();
            } else {
                if (this.f1592a.f()) {
                    return d();
                }
                return 12;
            }
        } else if (this.f1592a.b()) {
            return 0;
        } else {
            return 11;
        }
    }

    private int c() {
        androidx.core.hardware.fingerprint.a aVar = this.f1594c;
        if (aVar == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        } else if (!aVar.e()) {
            return 12;
        } else {
            if (!this.f1594c.d()) {
                return 11;
            }
            return 0;
        }
    }

    private int d() {
        if (!this.f1592a.b()) {
            return c();
        }
        if (c() == 0) {
            return 0;
        }
        return -1;
    }

    @RequiresApi
    private int e() {
        BiometricPrompt.CryptoObject d10;
        Method c10 = a.c();
        if (!(c10 == null || (d10 = m.d(m.a())) == null)) {
            try {
                Object invoke = c10.invoke(this.f1593b, new Object[]{d10});
                if (invoke instanceof Integer) {
                    return ((Integer) invoke).intValue();
                }
                Log.w("BiometricManager", "Invalid return type for canAuthenticate(CryptoObject).");
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e10) {
                Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e10);
            }
        }
        int f10 = f();
        if (this.f1592a.c() || f10 != 0) {
            return f10;
        }
        return d();
    }

    @RequiresApi
    private int f() {
        BiometricManager biometricManager = this.f1593b;
        if (biometricManager != null) {
            return a.a(biometricManager);
        }
        Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
        return 1;
    }

    @NonNull
    public static i g(@NonNull Context context) {
        return new i(new c(context));
    }

    public int a(int i10) {
        if (Build.VERSION.SDK_INT < 30) {
            return b(i10);
        }
        BiometricManager biometricManager = this.f1593b;
        if (biometricManager != null) {
            return b.a(biometricManager, i10);
        }
        Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
        return 1;
    }
}
