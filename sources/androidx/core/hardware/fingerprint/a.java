package androidx.core.hardware.fingerprint;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

@Deprecated
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final Context f4530a;

    /* renamed from: androidx.core.hardware.fingerprint.a$a  reason: collision with other inner class name */
    class C0044a extends FingerprintManager.AuthenticationCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f4531a;

        C0044a(c cVar) {
            this.f4531a = cVar;
        }

        public void onAuthenticationError(int i10, CharSequence charSequence) {
            this.f4531a.a(i10, charSequence);
        }

        public void onAuthenticationFailed() {
            this.f4531a.b();
        }

        public void onAuthenticationHelp(int i10, CharSequence charSequence) {
            this.f4531a.c(i10, charSequence);
        }

        public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
            this.f4531a.d(new d(a.f(b.b(authenticationResult))));
        }
    }

    @RequiresApi
    static class b {
        static void a(Object obj, Object obj2, CancellationSignal cancellationSignal, int i10, Object obj3, Handler handler) {
            ((FingerprintManager) obj).authenticate((FingerprintManager.CryptoObject) obj2, cancellationSignal, i10, (FingerprintManager.AuthenticationCallback) obj3, handler);
        }

        static FingerprintManager.CryptoObject b(Object obj) {
            return ((FingerprintManager.AuthenticationResult) obj).getCryptoObject();
        }

        public static FingerprintManager c(Context context) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 == 23) {
                return (FingerprintManager) context.getSystemService(FingerprintManager.class);
            }
            if (i10 <= 23 || !context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
                return null;
            }
            return (FingerprintManager) context.getSystemService(FingerprintManager.class);
        }

        static boolean d(Object obj) {
            return ((FingerprintManager) obj).hasEnrolledFingerprints();
        }

        static boolean e(Object obj) {
            return ((FingerprintManager) obj).isHardwareDetected();
        }

        public static e f(Object obj) {
            FingerprintManager.CryptoObject cryptoObject = (FingerprintManager.CryptoObject) obj;
            if (cryptoObject == null) {
                return null;
            }
            if (cryptoObject.getCipher() != null) {
                return new e(cryptoObject.getCipher());
            }
            if (cryptoObject.getSignature() != null) {
                return new e(cryptoObject.getSignature());
            }
            if (cryptoObject.getMac() != null) {
                return new e(cryptoObject.getMac());
            }
            return null;
        }

        public static FingerprintManager.CryptoObject g(e eVar) {
            if (eVar == null) {
                return null;
            }
            if (eVar.a() != null) {
                return new FingerprintManager.CryptoObject(eVar.a());
            }
            if (eVar.c() != null) {
                return new FingerprintManager.CryptoObject(eVar.c());
            }
            if (eVar.b() != null) {
                return new FingerprintManager.CryptoObject(eVar.b());
            }
            return null;
        }
    }

    public static abstract class c {
        public abstract void a(int i10, CharSequence charSequence);

        public abstract void b();

        public abstract void c(int i10, CharSequence charSequence);

        public abstract void d(d dVar);
    }

    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private final e f4532a;

        public d(e eVar) {
            this.f4532a = eVar;
        }

        public e a() {
            return this.f4532a;
        }
    }

    private a(Context context) {
        this.f4530a = context;
    }

    @NonNull
    public static a b(@NonNull Context context) {
        return new a(context);
    }

    @RequiresApi
    @Nullable
    private static FingerprintManager c(@NonNull Context context) {
        return b.c(context);
    }

    @RequiresApi
    static e f(FingerprintManager.CryptoObject cryptoObject) {
        return b.f(cryptoObject);
    }

    @RequiresApi
    private static FingerprintManager.AuthenticationCallback g(c cVar) {
        return new C0044a(cVar);
    }

    @RequiresApi
    private static FingerprintManager.CryptoObject h(e eVar) {
        return b.g(eVar);
    }

    public void a(@Nullable e eVar, int i10, @Nullable androidx.core.os.e eVar2, @NonNull c cVar, @Nullable Handler handler) {
        FingerprintManager c10;
        CancellationSignal cancellationSignal;
        if (Build.VERSION.SDK_INT >= 23 && (c10 = c(this.f4530a)) != null) {
            if (eVar2 != null) {
                cancellationSignal = (CancellationSignal) eVar2.b();
            } else {
                cancellationSignal = null;
            }
            b.a(c10, h(eVar), cancellationSignal, i10, g(cVar), handler);
        }
    }

    public boolean d() {
        FingerprintManager c10;
        if (Build.VERSION.SDK_INT < 23 || (c10 = c(this.f4530a)) == null || !b.d(c10)) {
            return false;
        }
        return true;
    }

    public boolean e() {
        FingerprintManager c10;
        if (Build.VERSION.SDK_INT < 23 || (c10 = c(this.f4530a)) == null || !b.e(c10)) {
            return false;
        }
        return true;
    }

    public static class e {

        /* renamed from: a  reason: collision with root package name */
        private final Signature f4533a;

        /* renamed from: b  reason: collision with root package name */
        private final Cipher f4534b;

        /* renamed from: c  reason: collision with root package name */
        private final Mac f4535c;

        public e(@NonNull Signature signature) {
            this.f4533a = signature;
            this.f4534b = null;
            this.f4535c = null;
        }

        @Nullable
        public Cipher a() {
            return this.f4534b;
        }

        @Nullable
        public Mac b() {
            return this.f4535c;
        }

        @Nullable
        public Signature c() {
            return this.f4533a;
        }

        public e(@NonNull Cipher cipher) {
            this.f4534b = cipher;
            this.f4533a = null;
            this.f4535c = null;
        }

        public e(@NonNull Mac mac) {
            this.f4535c = mac;
            this.f4534b = null;
            this.f4533a = null;
        }
    }
}
