package com.pokerstars.mf;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyGenParameterSpec$Builder;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.biometric.BiometricPrompt;
import androidx.biometric.i;
import androidx.fragment.app.s;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.KeyStore;
import java.security.UnrecoverableKeyException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import tf.q;

public final class t extends i3<MfBiometricServiceDelegate> {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final c f31659i = new c((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final t f31660j = new t();
    @RequiresApi
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private static final String f31661k = "AES";
    @RequiresApi
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private static final String f31662l = "CBC";
    @RequiresApi
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private static final String f31663m = "PKCS7Padding";

    /* renamed from: c  reason: collision with root package name */
    private KeyStore f31664c;

    /* renamed from: d  reason: collision with root package name */
    private KeyGenerator f31665d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f31666e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public BiometricPrompt f31667f;

    /* renamed from: g  reason: collision with root package name */
    private androidx.core.os.e f31668g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public b f31669h;

    private static class a extends BiometricPrompt.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final b f31670a;

        public a(@NotNull b bVar) {
            this.f31670a = bVar;
        }

        public void a(int i10, @NotNull CharSequence charSequence) {
            super.a(i10, charSequence);
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 8:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                    this.f31670a.a();
                    return;
                case 7:
                    this.f31670a.f();
                    return;
                case 9:
                    this.f31670a.e();
                    return;
                default:
                    return;
            }
        }

        public void b() {
            super.b();
            this.f31670a.d();
        }
    }

    public interface b {

        public static final class a {
            public static void a(@NotNull b bVar, @NotNull String str) {
            }

            public static void b(@NotNull b bVar) {
            }
        }

        void a();

        void b(@NotNull String str);

        void c();

        void d();

        void e();

        void f();
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final String d(byte[] bArr) {
            return Base64.encodeToString(bArr, 0);
        }

        /* access modifiers changed from: private */
        public final Cipher e(BiometricPrompt.b bVar) {
            BiometricPrompt.c b10 = bVar.b();
            if (b10 != null) {
                return b10.a();
            }
            return null;
        }

        private final i g(Context context) {
            return i.g(context);
        }

        /* access modifiers changed from: private */
        public final SharedPreferences h() {
            return f0.y0().getSharedPreferences("MfFingerprintService", 0);
        }

        @NotNull
        public final t f() {
            return t.f31660j;
        }

        public final boolean i(@NotNull Context context) {
            if (Build.VERSION.SDK_INT < 23 || g(context).a(15) == 11) {
                return false;
            }
            return true;
        }

        public final boolean j() {
            return r.B(Build.MANUFACTURER, "OnePlus", true);
        }

        public final boolean k(@NotNull Context context) {
            if (!f0.A0().T0() || Build.VERSION.SDK_INT < 23 || !q.f39874p0.c().o0()) {
                return false;
            }
            i g10 = g(context);
            if ((g10.a(15) != 0 || !k1.BIOMETRIC_LOGIN.on()) && (g10.a(15) != 11 || !k1.BIOMETRIC_LOGIN.on())) {
                return false;
            }
            return true;
        }

        public final void l(@NotNull Context context) {
            Intent intent = new Intent("android.settings.SECURITY_SETTINGS");
            intent.setFlags(268468224);
            try {
                context.startActivity(intent);
            } catch (ActivityNotFoundException unused) {
            }
        }
    }

    public static final class d extends i3<MfBiometricServiceDelegate>.a {
        d(t tVar) {
            super();
        }

        /* renamed from: b */
        public void a(@NotNull MfBiometricServiceDelegate mfBiometricServiceDelegate) {
            mfBiometricServiceDelegate.b();
        }
    }

    static final class e extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ GeneralSecurityException f31671l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(GeneralSecurityException generalSecurityException) {
            super(0);
            this.f31671l = generalSecurityException;
        }

        @NotNull
        public final String invoke() {
            return this.f31671l.toString();
        }
    }

    static final class f extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ IOException f31672l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(IOException iOException) {
            super(0);
            this.f31672l = iOException;
        }

        @NotNull
        public final String invoke() {
            return this.f31672l.toString();
        }
    }

    public static final class g extends a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ t f31673b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(b bVar, t tVar) {
            super(bVar);
            this.f31673b = tVar;
        }

        public void a(int i10, @NotNull CharSequence charSequence) {
            this.f31673b.f31667f = null;
            if (i10 == 13) {
                b g10 = this.f31673b.f31669h;
                if (g10 != null) {
                    g10.a();
                    return;
                }
                return;
            }
            super.a(i10, charSequence);
        }

        public void c(@NotNull BiometricPrompt.b bVar) {
            b g10;
            String str = null;
            this.f31673b.f31667f = null;
            Cipher b10 = t.f31659i.e(bVar);
            if (b10 != null) {
                try {
                    str = this.f31673b.p(b10);
                } catch (GeneralSecurityException unused) {
                    b g11 = this.f31673b.f31669h;
                    if (g11 != null) {
                        g11.a();
                        return;
                    }
                    return;
                } catch (UnsupportedEncodingException unused2) {
                    b g12 = this.f31673b.f31669h;
                    if (g12 != null) {
                        g12.a();
                        return;
                    }
                    return;
                }
            }
            if (TextUtils.isEmpty(str)) {
                b g13 = this.f31673b.f31669h;
                if (g13 != null) {
                    g13.a();
                }
            } else if (str != null && (g10 = this.f31673b.f31669h) != null) {
                g10.b(str);
            }
        }
    }

    public static final class h extends a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ t f31674b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f31675c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ s f31676d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(b bVar, t tVar, String str, s sVar) {
            super(bVar);
            this.f31674b = tVar;
            this.f31675c = str;
            this.f31676d = sVar;
        }

        public void a(int i10, @NotNull CharSequence charSequence) {
            this.f31674b.f31667f = null;
            if (i10 == 13) {
                b g10 = this.f31674b.f31669h;
                if (g10 != null) {
                    g10.a();
                    return;
                }
                return;
            }
            super.a(i10, charSequence);
        }

        public void c(@NotNull BiometricPrompt.b bVar) {
            String str = null;
            this.f31674b.f31667f = null;
            Cipher b10 = t.f31659i.e(bVar);
            if (b10 != null) {
                try {
                    this.f31674b.q(b10, this.f31675c);
                } catch (IllegalBlockSizeException e10) {
                    Throwable cause = e10.getCause();
                    if (cause != null) {
                        str = cause.getClass().getName();
                    }
                    if (Intrinsics.a("android.security.KeyStoreException", str)) {
                        Key unused = this.f31674b.y();
                        b g10 = this.f31674b.f31669h;
                        if (g10 != null) {
                            g10.a();
                        }
                        b g11 = this.f31674b.f31669h;
                        if (g11 != null) {
                            this.f31674b.L(this.f31676d, g11, this.f31675c);
                            return;
                        }
                        return;
                    }
                    b g12 = this.f31674b.f31669h;
                    if (g12 != null) {
                        g12.a();
                        return;
                    }
                    return;
                } catch (GeneralSecurityException unused2) {
                    b g13 = this.f31674b.f31669h;
                    if (g13 != null) {
                        g13.a();
                        return;
                    }
                    return;
                } catch (UnsupportedEncodingException unused3) {
                    b g14 = this.f31674b.f31669h;
                    if (g14 != null) {
                        g14.a();
                        return;
                    }
                    return;
                } catch (IllegalStateException unused4) {
                    b g15 = this.f31674b.f31669h;
                    if (g15 != null) {
                        this.f31674b.L(this.f31676d, g15, this.f31675c);
                        return;
                    }
                    return;
                }
            }
            b g16 = this.f31674b.f31669h;
            if (g16 != null) {
                g16.c();
            }
        }
    }

    public static final boolean B(@NotNull Context context) {
        return f31659i.i(context);
    }

    public static final boolean C() {
        return f31659i.j();
    }

    public static final boolean D(@NotNull Context context) {
        return f31659i.k(context);
    }

    public static final void E(@NotNull Context context) {
        f31659i.l(context);
    }

    @RequiresApi
    private final void I(s sVar, int i10, BiometricPrompt.a aVar) {
        if (x(sVar)) {
            Cipher t10 = t(sVar, i10);
            if (t10 != null) {
                f0.M.post(new s(this, sVar, aVar, new BiometricPrompt.c(t10)));
                return;
            }
            b bVar = this.f31669h;
            if (bVar != null) {
                bVar.a();
                return;
            }
            return;
        }
        b bVar2 = this.f31669h;
        if (bVar2 != null) {
            bVar2.a();
        }
    }

    /* access modifiers changed from: private */
    public static final void J(t tVar, s sVar, BiometricPrompt.a aVar, BiometricPrompt.c cVar) {
        try {
            tVar.r(sVar, aVar).a(tVar.s(), cVar);
        } catch (RuntimeException unused) {
            tVar.f31667f = null;
            b bVar = tVar.f31669h;
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    private final byte[] o(String str) {
        return Base64.decode(str, 0);
    }

    /* access modifiers changed from: private */
    public final String p(Cipher cipher) throws GeneralSecurityException, UnsupportedEncodingException {
        boolean z10;
        String string = f31659i.h().getString("KEY_PASSWORD", (String) null);
        if (string == null || string.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return new String(cipher.doFinal(o(string)), kotlin.text.b.f43366b);
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final void q(Cipher cipher, String str) throws GeneralSecurityException, UnsupportedEncodingException {
        byte[] doFinal = cipher.doFinal(str.getBytes(kotlin.text.b.f43366b));
        byte[] iv = ((IvParameterSpec) cipher.getParameters().getParameterSpec(IvParameterSpec.class)).getIV();
        c cVar = f31659i;
        cVar.h().edit().putString("KEY_PASSWORD", cVar.d(doFinal)).putString("KEY_PASSWORD_IV", cVar.d(iv)).apply();
        b(new d(this));
    }

    private final BiometricPrompt r(s sVar, BiometricPrompt.a aVar) {
        BiometricPrompt biometricPrompt = new BiometricPrompt(sVar, androidx.core.content.a.getMainExecutor(sVar), aVar);
        this.f31667f = biometricPrompt;
        return biometricPrompt;
    }

    private final BiometricPrompt.d s() {
        String r10 = f4.f31157e.a().r("mfprefs_starsid");
        BiometricPrompt.d.a f10 = new BiometricPrompt.d.a().f(z2.r("TXTCLI_Login", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        String r11 = z2.r("TXTMOB_Login_using_biometrics", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        return f10.e(r10 + " - " + r11).c(w()).d(z2.r("TXTCLI_Cancel", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null)).b(false).a();
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:21|22|23|24) */
    /* JADX WARNING: Can't wrap try/catch for region: R(7:(1:12)(1:13)|14|15|16|17|18|34) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0056 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x006d */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:17:0x0056=Splitter:B:17:0x0056, B:23:0x006d=Splitter:B:23:0x006d} */
    @androidx.annotation.RequiresApi
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final javax.crypto.Cipher t(android.content.Context r11, int r12) {
        /*
            r10 = this;
            java.lang.String r0 = "/"
            r1 = 0
            java.lang.String r2 = f31661k     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            java.lang.String r3 = f31662l     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            java.lang.String r4 = f31663m     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            r5.<init>()     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            r5.append(r2)     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            r5.append(r0)     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            r5.append(r3)     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            r5.append(r0)     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            r5.append(r4)     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            java.lang.String r0 = r5.toString()     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            javax.crypto.Cipher r0 = javax.crypto.Cipher.getInstance(r0)     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            r2 = 1
            if (r12 == r2) goto L_0x0063
            r2 = 2
            if (r12 == r2) goto L_0x002d
            goto L_0x0099
        L_0x002d:
            java.security.Key r11 = r10.v(r11)     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            if (r11 == 0) goto L_0x0099
            com.pokerstars.mf.t$c r2 = f31659i     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            android.content.SharedPreferences r2 = r2.h()     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            java.lang.String r3 = "KEY_PASSWORD_IV"
            java.lang.String r2 = r2.getString(r3, r1)     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            if (r3 != 0) goto L_0x0099
            if (r2 == 0) goto L_0x004c
            byte[] r2 = r10.o(r2)     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            goto L_0x004d
        L_0x004c:
            r2 = r1
        L_0x004d:
            javax.crypto.spec.IvParameterSpec r3 = new javax.crypto.spec.IvParameterSpec     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            r3.<init>(r2)     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            r0.init(r12, r11, r3)     // Catch:{ KeyPermanentlyInvalidatedException -> 0x0056 }
            goto L_0x0074
        L_0x0056:
            com.pokerstars.mf.f4$b r11 = com.pokerstars.mf.f4.f31157e     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            com.pokerstars.mf.f4 r11 = r11.a()     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            java.lang.String r12 = "mfprefs_touchid_on"
            r0 = 0
            r11.z(r12, r0)     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            goto L_0x0099
        L_0x0063:
            java.security.Key r11 = r10.z(r11)     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            if (r11 == 0) goto L_0x0099
            r0.init(r12, r11)     // Catch:{ KeyPermanentlyInvalidatedException -> 0x006d }
            goto L_0x0074
        L_0x006d:
            java.security.Key r11 = r10.y()     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
            r0.init(r12, r11)     // Catch:{ GeneralSecurityException -> 0x0088, IOException -> 0x0076 }
        L_0x0074:
            r1 = r0
            goto L_0x0099
        L_0x0076:
            r11 = move-exception
            com.pokerstars.mf.a3 r2 = com.pokerstars.mf.a3.f30956a
            r4 = 0
            r5 = 0
            r6 = 0
            com.pokerstars.mf.t$f r7 = new com.pokerstars.mf.t$f
            r7.<init>(r11)
            r8 = 7
            r9 = 0
            r3 = r10
            com.pokerstars.mf.a3.R(r2, r3, r4, r5, r6, r7, r8, r9)
            goto L_0x0099
        L_0x0088:
            r11 = move-exception
            com.pokerstars.mf.a3 r2 = com.pokerstars.mf.a3.f30956a
            r4 = 0
            r5 = 0
            r6 = 0
            com.pokerstars.mf.t$e r7 = new com.pokerstars.mf.t$e
            r7.<init>(r11)
            r8 = 7
            r9 = 0
            r3 = r10
            com.pokerstars.mf.a3.R(r2, r3, r4, r5, r6, r7, r8, r9)
        L_0x0099:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.t.t(android.content.Context, int):javax.crypto.Cipher");
    }

    @NotNull
    public static final t u() {
        return f31659i.f();
    }

    private final String w() {
        boolean z10;
        q.a aVar = q.f39874p0;
        String V = aVar.c().V();
        String F = aVar.c().F();
        boolean z11 = false;
        if (V == null || V.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return "";
        }
        if (F == null || F.length() == 0) {
            z11 = true;
        }
        if (z11) {
            return z2.r(V, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        }
        return z2.r(V, F, (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
    }

    @RequiresApi
    private final boolean x(Context context) {
        if (f31659i.i(context)) {
            try {
                if (this.f31664c == null) {
                    this.f31664c = KeyStore.getInstance("AndroidKeyStore");
                }
                if (this.f31665d == null) {
                    this.f31665d = KeyGenerator.getInstance(f31661k, "AndroidKeyStore");
                }
                return true;
            } catch (GeneralSecurityException unused) {
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    @RequiresApi
    public final Key y() {
        if (this.f31665d == null) {
            return null;
        }
        try {
            KeyGenParameterSpec build = new KeyGenParameterSpec$Builder("MfFingerprintService", 3).setBlockModes(f31662l).setUserAuthenticationRequired(false).setEncryptionPaddings(f31663m).setRandomizedEncryptionRequired(true).build();
            KeyGenerator keyGenerator = this.f31665d;
            if (keyGenerator == null) {
                return null;
            }
            keyGenerator.init(build);
            return keyGenerator.generateKey();
        } catch (GeneralSecurityException unused) {
            return null;
        } catch (RuntimeException e10) {
            d1.f(e10);
            return null;
        }
    }

    @RequiresApi
    private final Key z(Context context) {
        try {
            Key v10 = v(context);
            if (v10 == null) {
                return y();
            }
            return v10;
        } catch (UnrecoverableKeyException unused) {
            return y();
        } catch (IOException | GeneralSecurityException unused2) {
            return null;
        }
    }

    public final boolean A(@NotNull Context context) {
        if (Build.VERSION.SDK_INT < 23 || !f31659i.i(context) || t(context, 2) == null) {
            return false;
        }
        return true;
    }

    public final void G(b bVar) {
        this.f31669h = bVar;
    }

    public final void H(boolean z10) {
        this.f31666e = z10;
    }

    @RequiresApi
    public final void K(@NotNull s sVar, @NotNull b bVar) {
        this.f31669h = bVar;
        I(sVar, 2, new g(bVar, this));
    }

    @RequiresApi
    public final void L(@NotNull s sVar, @NotNull b bVar, @NotNull String str) {
        this.f31669h = bVar;
        y();
        I(sVar, 1, new h(bVar, this, str, sVar));
    }

    public final void M() {
        androidx.core.os.e eVar = this.f31668g;
        if (eVar != null) {
            try {
                eVar.a();
            } catch (RuntimeException unused) {
            } catch (Throwable th2) {
                this.f31668g = null;
                throw th2;
            }
            this.f31668g = null;
        }
    }

    public final boolean k() {
        return this.f31667f != null;
    }

    public final void l() {
        BiometricPrompt biometricPrompt = this.f31667f;
        if (biometricPrompt != null) {
            biometricPrompt.c();
        }
    }

    public final void m(@NotNull Context context) {
        if (!this.f31666e && !f31660j.A(context)) {
            f4.f31157e.a().z("mfprefs_touchid_on", false);
        }
    }

    public final void n() {
        f31659i.h().edit().remove("KEY_PASSWORD").remove("KEY_PASSWORD_IV").apply();
    }

    @RequiresApi
    @VisibleForTesting
    public final Key v(@NotNull Context context) throws GeneralSecurityException, IOException {
        KeyStore keyStore;
        if (!x(context) || (keyStore = this.f31664c) == null) {
            return null;
        }
        try {
            keyStore.load((KeyStore.LoadStoreParameter) null);
            return keyStore.getKey("MfFingerprintService", (char[]) null);
        } catch (NullPointerException e10) {
            String message = e10.getMessage();
            d1.f(new Throwable("PokerStars Developer Info : NullPointerException from OS Keystore provider has occurred and was handled. \nSkipping biometric login\nException Message:" + message));
            return null;
        }
    }
}
