package androidx.biometric;

import android.annotation.SuppressLint;
import android.os.Build;
import android.security.identity.IdentityCredential;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.s;
import androidx.lifecycle.f0;
import androidx.lifecycle.m;
import androidx.lifecycle.u;
import androidx.lifecycle.x0;
import java.lang.ref.WeakReference;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;

public class BiometricPrompt {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private FragmentManager f1543a;

    private static class ResetCallbackObserver implements u {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<k> f1544a;

        @f0(m.a.ON_DESTROY)
        public void resetCallback() {
            if (this.f1544a.get() != null) {
                this.f1544a.get().e0();
            }
        }
    }

    public static abstract class a {
        public void a(int i10, @NonNull CharSequence charSequence) {
        }

        public void b() {
        }

        public void c(@NonNull b bVar) {
        }
    }

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final c f1545a;

        /* renamed from: b  reason: collision with root package name */
        private final int f1546b;

        b(c cVar, int i10) {
            this.f1545a = cVar;
            this.f1546b = i10;
        }

        public int a() {
            return this.f1546b;
        }

        @Nullable
        public c b() {
            return this.f1545a;
        }
    }

    public static class d {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f1551a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final CharSequence f1552b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final CharSequence f1553c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private final CharSequence f1554d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean f1555e;

        /* renamed from: f  reason: collision with root package name */
        private final boolean f1556f;

        /* renamed from: g  reason: collision with root package name */
        private final int f1557g;

        public static class a {
            @Nullable

            /* renamed from: a  reason: collision with root package name */
            private CharSequence f1558a = null;
            @Nullable

            /* renamed from: b  reason: collision with root package name */
            private CharSequence f1559b = null;
            @Nullable

            /* renamed from: c  reason: collision with root package name */
            private CharSequence f1560c = null;
            @Nullable

            /* renamed from: d  reason: collision with root package name */
            private CharSequence f1561d = null;

            /* renamed from: e  reason: collision with root package name */
            private boolean f1562e = true;

            /* renamed from: f  reason: collision with root package name */
            private boolean f1563f = false;

            /* renamed from: g  reason: collision with root package name */
            private int f1564g = 0;

            @NonNull
            public d a() {
                boolean z10;
                if (TextUtils.isEmpty(this.f1558a)) {
                    throw new IllegalArgumentException("Title must be set and non-empty.");
                } else if (c.e(this.f1564g)) {
                    int i10 = this.f1564g;
                    if (i10 != 0) {
                        z10 = c.c(i10);
                    } else {
                        z10 = this.f1563f;
                    }
                    if (TextUtils.isEmpty(this.f1561d) && !z10) {
                        throw new IllegalArgumentException("Negative text must be set and non-empty.");
                    } else if (TextUtils.isEmpty(this.f1561d) || !z10) {
                        return new d(this.f1558a, this.f1559b, this.f1560c, this.f1561d, this.f1562e, this.f1563f, this.f1564g);
                    } else {
                        throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
                    }
                } else {
                    throw new IllegalArgumentException("Authenticator combination is unsupported on API " + Build.VERSION.SDK_INT + ": " + c.a(this.f1564g));
                }
            }

            @NonNull
            public a b(boolean z10) {
                this.f1562e = z10;
                return this;
            }

            @NonNull
            public a c(@Nullable CharSequence charSequence) {
                this.f1560c = charSequence;
                return this;
            }

            @NonNull
            public a d(@NonNull CharSequence charSequence) {
                this.f1561d = charSequence;
                return this;
            }

            @NonNull
            public a e(@Nullable CharSequence charSequence) {
                this.f1559b = charSequence;
                return this;
            }

            @NonNull
            public a f(@NonNull CharSequence charSequence) {
                this.f1558a = charSequence;
                return this;
            }
        }

        d(@NonNull CharSequence charSequence, @Nullable CharSequence charSequence2, @Nullable CharSequence charSequence3, @Nullable CharSequence charSequence4, boolean z10, boolean z11, int i10) {
            this.f1551a = charSequence;
            this.f1552b = charSequence2;
            this.f1553c = charSequence3;
            this.f1554d = charSequence4;
            this.f1555e = z10;
            this.f1556f = z11;
            this.f1557g = i10;
        }

        public int a() {
            return this.f1557g;
        }

        @Nullable
        public CharSequence b() {
            return this.f1553c;
        }

        @NonNull
        public CharSequence c() {
            CharSequence charSequence = this.f1554d;
            return charSequence != null ? charSequence : "";
        }

        @Nullable
        public CharSequence d() {
            return this.f1552b;
        }

        @NonNull
        public CharSequence e() {
            return this.f1551a;
        }

        public boolean f() {
            return this.f1555e;
        }

        @Deprecated
        public boolean g() {
            return this.f1556f;
        }
    }

    @SuppressLint({"LambdaLast"})
    public BiometricPrompt(@NonNull s sVar, @NonNull Executor executor, @NonNull a aVar) {
        if (sVar == null) {
            throw new IllegalArgumentException("FragmentActivity must not be null.");
        } else if (executor == null) {
            throw new IllegalArgumentException("Executor must not be null.");
        } else if (aVar != null) {
            g(sVar.getSupportFragmentManager(), f(sVar), executor, aVar);
        } else {
            throw new IllegalArgumentException("AuthenticationCallback must not be null.");
        }
    }

    private void b(@NonNull d dVar, @Nullable c cVar) {
        FragmentManager fragmentManager = this.f1543a;
        if (fragmentManager == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (fragmentManager.V0()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            e(this.f1543a).y0(dVar, cVar);
        }
    }

    @Nullable
    private static e d(@NonNull FragmentManager fragmentManager) {
        return (e) fragmentManager.n0("androidx.biometric.BiometricFragment");
    }

    @NonNull
    private static e e(@NonNull FragmentManager fragmentManager) {
        e d10 = d(fragmentManager);
        if (d10 != null) {
            return d10;
        }
        e N0 = e.N0();
        fragmentManager.q().e(N0, "androidx.biometric.BiometricFragment").j();
        fragmentManager.i0();
        return N0;
    }

    @Nullable
    private static k f(@Nullable s sVar) {
        if (sVar != null) {
            return (k) new x0(sVar).a(k.class);
        }
        return null;
    }

    private void g(@Nullable FragmentManager fragmentManager, @Nullable k kVar, @Nullable Executor executor, @NonNull a aVar) {
        this.f1543a = fragmentManager;
        if (kVar != null) {
            if (executor != null) {
                kVar.m0(executor);
            }
            kVar.l0(aVar);
        }
    }

    public void a(@NonNull d dVar, @NonNull c cVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("PromptInfo cannot be null.");
        } else if (cVar != null) {
            int b10 = c.b(dVar, cVar);
            if (c.f(b10)) {
                throw new IllegalArgumentException("Crypto-based authentication is not supported for Class 2 (Weak) biometrics.");
            } else if (Build.VERSION.SDK_INT >= 30 || !c.c(b10)) {
                b(dVar, cVar);
            } else {
                throw new IllegalArgumentException("Crypto-based authentication is not supported for device credential prior to API 30.");
            }
        } else {
            throw new IllegalArgumentException("CryptoObject cannot be null.");
        }
    }

    public void c() {
        FragmentManager fragmentManager = this.f1543a;
        if (fragmentManager == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        e d10 = d(fragmentManager);
        if (d10 == null) {
            Log.e("BiometricPromptCompat", "Unable to cancel authentication. BiometricFragment not found.");
        } else {
            d10.B0(3);
        }
    }

    public static class c {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final Signature f1547a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final Cipher f1548b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final Mac f1549c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private final IdentityCredential f1550d;

        public c(@NonNull Signature signature) {
            this.f1547a = signature;
            this.f1548b = null;
            this.f1549c = null;
            this.f1550d = null;
        }

        @Nullable
        public Cipher a() {
            return this.f1548b;
        }

        @RequiresApi
        @Nullable
        public IdentityCredential b() {
            return this.f1550d;
        }

        @Nullable
        public Mac c() {
            return this.f1549c;
        }

        @Nullable
        public Signature d() {
            return this.f1547a;
        }

        public c(@NonNull Cipher cipher) {
            this.f1547a = null;
            this.f1548b = cipher;
            this.f1549c = null;
            this.f1550d = null;
        }

        public c(@NonNull Mac mac) {
            this.f1547a = null;
            this.f1548b = null;
            this.f1549c = mac;
            this.f1550d = null;
        }

        @RequiresApi
        public c(@NonNull IdentityCredential identityCredential) {
            this.f1547a = null;
            this.f1548b = null;
            this.f1549c = null;
            this.f1550d = identityCredential;
        }
    }
}
