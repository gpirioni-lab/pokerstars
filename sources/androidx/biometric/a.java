package androidx.biometric;

import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.biometric.BiometricPrompt;
import androidx.core.hardware.fingerprint.a;

class a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private BiometricPrompt.AuthenticationCallback f1565a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private a.c f1566b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    final d f1567c;

    /* renamed from: androidx.biometric.a$a  reason: collision with other inner class name */
    class C0019a extends a.c {
        C0019a() {
        }

        public void a(int i10, CharSequence charSequence) {
            a.this.f1567c.a(i10, charSequence);
        }

        public void b() {
            a.this.f1567c.b();
        }

        public void c(int i10, CharSequence charSequence) {
            a.this.f1567c.c(charSequence);
        }

        public void d(a.d dVar) {
            BiometricPrompt.c cVar;
            if (dVar != null) {
                cVar = m.c(dVar.a());
            } else {
                cVar = null;
            }
            a.this.f1567c.d(new BiometricPrompt.b(cVar, 2));
        }
    }

    @RequiresApi
    private static class b {

        /* renamed from: androidx.biometric.a$b$a  reason: collision with other inner class name */
        class C0020a extends BiometricPrompt.AuthenticationCallback {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ d f1569a;

            C0020a(d dVar) {
                this.f1569a = dVar;
            }

            public void onAuthenticationError(int i10, CharSequence charSequence) {
                this.f1569a.a(i10, charSequence);
            }

            public void onAuthenticationFailed() {
                this.f1569a.b();
            }

            public void onAuthenticationHelp(int i10, CharSequence charSequence) {
            }

            public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
                BiometricPrompt.c cVar;
                if (authenticationResult != null) {
                    cVar = m.b(authenticationResult.getCryptoObject());
                } else {
                    cVar = null;
                }
                int i10 = Build.VERSION.SDK_INT;
                int i11 = -1;
                if (i10 >= 30) {
                    if (authenticationResult != null) {
                        i11 = c.a(authenticationResult);
                    }
                } else if (i10 != 29) {
                    i11 = 2;
                }
                this.f1569a.d(new BiometricPrompt.b(cVar, i11));
            }
        }

        @NonNull
        static BiometricPrompt.AuthenticationCallback a(@NonNull d dVar) {
            return new C0020a(dVar);
        }
    }

    @RequiresApi
    private static class c {
        static int a(@NonNull BiometricPrompt.AuthenticationResult authenticationResult) {
            return authenticationResult.getAuthenticationType();
        }
    }

    static class d {
        d() {
        }

        /* access modifiers changed from: package-private */
        public void a(int i10, @Nullable CharSequence charSequence) {
            throw null;
        }

        /* access modifiers changed from: package-private */
        public void b() {
            throw null;
        }

        /* access modifiers changed from: package-private */
        public void c(@Nullable CharSequence charSequence) {
            throw null;
        }

        /* access modifiers changed from: package-private */
        public void d(@NonNull BiometricPrompt.b bVar) {
            throw null;
        }
    }

    a(@NonNull d dVar) {
        this.f1567c = dVar;
    }

    /* access modifiers changed from: package-private */
    @RequiresApi
    @NonNull
    public BiometricPrompt.AuthenticationCallback a() {
        if (this.f1565a == null) {
            this.f1565a = b.a(this.f1567c);
        }
        return this.f1565a;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public a.c b() {
        if (this.f1566b == null) {
            this.f1566b = new C0019a();
        }
        return this.f1566b;
    }
}
