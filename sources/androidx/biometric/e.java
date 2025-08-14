package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.e0;
import androidx.lifecycle.x0;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

public class e extends Fragment {
    @VisibleForTesting
    Handler I = new Handler(Looper.getMainLooper());
    @VisibleForTesting
    k K;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f1572a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CharSequence f1573b;

        a(int i10, CharSequence charSequence) {
            this.f1572a = i10;
            this.f1573b = charSequence;
        }

        public void run() {
            e.this.K.I().a(this.f1572a, this.f1573b);
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            e.this.K.I().b();
        }
    }

    class c implements e0<BiometricPrompt.b> {
        c() {
        }

        /* renamed from: a */
        public void onChanged(BiometricPrompt.b bVar) {
            if (bVar != null) {
                e.this.R0(bVar);
                e.this.K.i0((BiometricPrompt.b) null);
            }
        }
    }

    class d implements e0<d> {
        d() {
        }

        /* renamed from: a */
        public void onChanged(d dVar) {
            if (dVar != null) {
                e.this.O0(dVar.b(), dVar.c());
                e.this.K.f0((d) null);
            }
        }
    }

    /* renamed from: androidx.biometric.e$e  reason: collision with other inner class name */
    class C0021e implements e0<CharSequence> {
        C0021e() {
        }

        /* renamed from: a */
        public void onChanged(CharSequence charSequence) {
            if (charSequence != null) {
                e.this.Q0(charSequence);
                e.this.K.f0((d) null);
            }
        }
    }

    class f implements e0<Boolean> {
        f() {
        }

        /* renamed from: a */
        public void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                e.this.P0();
                e.this.K.g0(false);
            }
        }
    }

    class g implements e0<Boolean> {
        g() {
        }

        /* renamed from: a */
        public void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                if (e.this.K0()) {
                    e.this.T0();
                } else {
                    e.this.S0();
                }
                e.this.K.w0(false);
            }
        }
    }

    class h implements e0<Boolean> {
        h() {
        }

        /* renamed from: a */
        public void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                e.this.B0(1);
                e.this.dismiss();
                e.this.K.q0(false);
            }
        }
    }

    class i implements Runnable {
        i() {
        }

        public void run() {
            e.this.K.r0(false);
        }
    }

    class j implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f1583a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CharSequence f1584b;

        j(int i10, CharSequence charSequence) {
            this.f1583a = i10;
            this.f1584b = charSequence;
        }

        public void run() {
            e.this.U0(this.f1583a, this.f1584b);
        }
    }

    class k implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BiometricPrompt.b f1586a;

        k(BiometricPrompt.b bVar) {
            this.f1586a = bVar;
        }

        public void run() {
            e.this.K.I().c(this.f1586a);
        }
    }

    @RequiresApi
    private static class l {
        @Nullable
        static Intent a(@NonNull KeyguardManager keyguardManager, @Nullable CharSequence charSequence, @Nullable CharSequence charSequence2) {
            return keyguardManager.createConfirmDeviceCredentialIntent(charSequence, charSequence2);
        }
    }

    @RequiresApi
    private static class m {
        static void a(@NonNull android.hardware.biometrics.BiometricPrompt biometricPrompt, @NonNull BiometricPrompt.CryptoObject cryptoObject, @NonNull CancellationSignal cancellationSignal, @NonNull Executor executor, @NonNull BiometricPrompt.AuthenticationCallback authenticationCallback) {
            biometricPrompt.authenticate(cryptoObject, cancellationSignal, executor, authenticationCallback);
        }

        static void b(@NonNull android.hardware.biometrics.BiometricPrompt biometricPrompt, @NonNull CancellationSignal cancellationSignal, @NonNull Executor executor, @NonNull BiometricPrompt.AuthenticationCallback authenticationCallback) {
            biometricPrompt.authenticate(cancellationSignal, executor, authenticationCallback);
        }

        @NonNull
        static android.hardware.biometrics.BiometricPrompt c(@NonNull BiometricPrompt.Builder builder) {
            return builder.build();
        }

        @NonNull
        static BiometricPrompt.Builder d(@NonNull Context context) {
            return new BiometricPrompt.Builder(context);
        }

        static void e(@NonNull BiometricPrompt.Builder builder, @NonNull CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        static void f(@NonNull BiometricPrompt.Builder builder, @NonNull CharSequence charSequence, @NonNull Executor executor, @NonNull DialogInterface.OnClickListener onClickListener) {
            builder.setNegativeButton(charSequence, executor, onClickListener);
        }

        static void g(@NonNull BiometricPrompt.Builder builder, @NonNull CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        static void h(@NonNull BiometricPrompt.Builder builder, @NonNull CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    @RequiresApi
    private static class n {
        static void a(@NonNull BiometricPrompt.Builder builder, boolean z10) {
            BiometricPrompt.Builder unused = builder.setConfirmationRequired(z10);
        }

        static void b(@NonNull BiometricPrompt.Builder builder, boolean z10) {
            BiometricPrompt.Builder unused = builder.setDeviceCredentialAllowed(z10);
        }
    }

    @RequiresApi
    private static class o {
        static void a(@NonNull BiometricPrompt.Builder builder, int i10) {
            BiometricPrompt.Builder unused = builder.setAllowedAuthenticators(i10);
        }
    }

    private static class p implements Executor {

        /* renamed from: a  reason: collision with root package name */
        private final Handler f1588a = new Handler(Looper.getMainLooper());

        p() {
        }

        public void execute(@NonNull Runnable runnable) {
            this.f1588a.post(runnable);
        }
    }

    private static class q implements Runnable {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<e> f1589a;

        q(@Nullable e eVar) {
            this.f1589a = new WeakReference<>(eVar);
        }

        public void run() {
            if (this.f1589a.get() != null) {
                this.f1589a.get().c1();
            }
        }
    }

    private static class r implements Runnable {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<k> f1590a;

        r(@Nullable k kVar) {
            this.f1590a = new WeakReference<>(kVar);
        }

        public void run() {
            if (this.f1590a.get() != null) {
                this.f1590a.get().p0(false);
            }
        }
    }

    private static class s implements Runnable {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<k> f1591a;

        s(@Nullable k kVar) {
            this.f1591a = new WeakReference<>(kVar);
        }

        public void run() {
            if (this.f1591a.get() != null) {
                this.f1591a.get().v0(false);
            }
        }
    }

    private static int C0(androidx.core.hardware.fingerprint.a aVar) {
        if (!aVar.e()) {
            return 12;
        }
        if (!aVar.d()) {
            return 11;
        }
        return 0;
    }

    private void D0() {
        if (getActivity() != null) {
            k kVar = (k) new x0(getActivity()).a(k.class);
            this.K = kVar;
            kVar.F().observe(this, new c());
            this.K.D().observe(this, new d());
            this.K.E().observe(this, new C0021e());
            this.K.U().observe(this, new f());
            this.K.c0().observe(this, new g());
            this.K.Z().observe(this, new h());
        }
    }

    private void E0() {
        this.K.z0(false);
        if (isAdded()) {
            FragmentManager parentFragmentManager = getParentFragmentManager();
            q qVar = (q) parentFragmentManager.n0("androidx.biometric.FingerprintDialogFragment");
            if (qVar == null) {
                return;
            }
            if (qVar.isAdded()) {
                qVar.dismissAllowingStateLoss();
            } else {
                parentFragmentManager.q().p(qVar).j();
            }
        }
    }

    private int F0() {
        Context context = getContext();
        if (context == null || !o.f(context, Build.MODEL)) {
            return 2000;
        }
        return 0;
    }

    private void G0(int i10) {
        if (i10 == -1) {
            X0(new BiometricPrompt.b((BiometricPrompt.c) null, 1));
        } else {
            U0(10, getString(a0.generic_error_user_canceled));
        }
    }

    private boolean H0() {
        androidx.fragment.app.s activity = getActivity();
        if (activity == null || !activity.isChangingConfigurations()) {
            return false;
        }
        return true;
    }

    private boolean I0() {
        androidx.fragment.app.s activity = getActivity();
        if (activity == null || this.K.K() == null || !o.g(activity, Build.MANUFACTURER, Build.MODEL)) {
            return false;
        }
        return true;
    }

    private boolean J0() {
        if (Build.VERSION.SDK_INT != 28 || t.a(getContext())) {
            return false;
        }
        return true;
    }

    private boolean L0() {
        if (Build.VERSION.SDK_INT < 28 || I0() || J0()) {
            return true;
        }
        return false;
    }

    @RequiresApi
    private void M0() {
        androidx.fragment.app.s activity = getActivity();
        if (activity == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a10 = r.a(activity);
        if (a10 == null) {
            U0(12, getString(a0.generic_error_no_keyguard));
            return;
        }
        CharSequence T = this.K.T();
        CharSequence S = this.K.S();
        CharSequence L = this.K.L();
        if (S == null) {
            S = L;
        }
        Intent a11 = l.a(a10, T, S);
        if (a11 == null) {
            U0(14, getString(a0.generic_error_no_device_credential));
            return;
        }
        this.K.n0(true);
        if (L0()) {
            E0();
        }
        a11.setFlags(134742016);
        startActivityForResult(a11, 1);
    }

    static e N0() {
        return new e();
    }

    private void V0(int i10, @NonNull CharSequence charSequence) {
        if (this.K.X()) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
        } else if (!this.K.V()) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
        } else {
            this.K.j0(false);
            this.K.J().execute(new a(i10, charSequence));
        }
    }

    private void W0() {
        if (!this.K.V()) {
            Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
        } else {
            this.K.J().execute(new b());
        }
    }

    private void X0(@NonNull BiometricPrompt.b bVar) {
        Y0(bVar);
        dismiss();
    }

    private void Y0(@NonNull BiometricPrompt.b bVar) {
        if (!this.K.V()) {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
            return;
        }
        this.K.j0(false);
        this.K.J().execute(new k(bVar));
    }

    @RequiresApi
    private void Z0() {
        BiometricPrompt.Builder d10 = m.d(requireContext().getApplicationContext());
        CharSequence T = this.K.T();
        CharSequence S = this.K.S();
        CharSequence L = this.K.L();
        if (T != null) {
            m.h(d10, T);
        }
        if (S != null) {
            m.g(d10, S);
        }
        if (L != null) {
            m.e(d10, L);
        }
        CharSequence R = this.K.R();
        if (!TextUtils.isEmpty(R)) {
            m.f(d10, R, this.K.J(), this.K.Q());
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            n.a(d10, this.K.W());
        }
        int B = this.K.B();
        if (i10 >= 30) {
            o.a(d10, B);
        } else if (i10 >= 29) {
            n.b(d10, c.c(B));
        }
        z0(m.c(d10), getContext());
    }

    private void a1() {
        Context applicationContext = requireContext().getApplicationContext();
        androidx.core.hardware.fingerprint.a b10 = androidx.core.hardware.fingerprint.a.b(applicationContext);
        int C0 = C0(b10);
        if (C0 != 0) {
            U0(C0, p.a(applicationContext, C0));
        } else if (isAdded()) {
            this.K.r0(true);
            if (!o.f(applicationContext, Build.MODEL)) {
                this.I.postDelayed(new i(), 500);
                q.B0().show(getParentFragmentManager(), "androidx.biometric.FingerprintDialogFragment");
            }
            this.K.k0(0);
            A0(b10, applicationContext);
        }
    }

    private void b1(@Nullable CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getString(a0.default_error_msg);
        }
        this.K.u0(2);
        this.K.s0(charSequence);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void A0(@NonNull androidx.core.hardware.fingerprint.a aVar, @NonNull Context context) {
        try {
            aVar.a(m.e(this.K.K()), 0, this.K.H().c(), this.K.C().b(), (Handler) null);
        } catch (NullPointerException e10) {
            Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e10);
            U0(1, p.a(context, 1));
        }
    }

    /* access modifiers changed from: package-private */
    public void B0(int i10) {
        if (i10 == 3 || !this.K.b0()) {
            if (L0()) {
                this.K.k0(i10);
                if (i10 == 1) {
                    V0(10, p.a(getContext(), 10));
                }
            }
            this.K.H().a();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean K0() {
        if (Build.VERSION.SDK_INT > 28 || !c.c(this.K.B())) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void O0(int i10, @Nullable CharSequence charSequence) {
        if (!p.b(i10)) {
            i10 = 8;
        }
        Context context = getContext();
        if (Build.VERSION.SDK_INT < 29 && p.c(i10) && context != null && r.b(context) && c.c(this.K.B())) {
            M0();
        } else if (L0()) {
            if (charSequence == null) {
                charSequence = p.a(getContext(), i10);
            }
            if (i10 == 5) {
                int G = this.K.G();
                if (G == 0 || G == 3) {
                    V0(i10, charSequence);
                }
                dismiss();
                return;
            }
            if (this.K.a0()) {
                U0(i10, charSequence);
            } else {
                b1(charSequence);
                this.I.postDelayed(new j(i10, charSequence), (long) F0());
            }
            this.K.r0(true);
        } else {
            if (charSequence == null) {
                charSequence = getString(a0.default_error_msg) + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + i10;
            }
            U0(i10, charSequence);
        }
    }

    /* access modifiers changed from: package-private */
    public void P0() {
        if (L0()) {
            b1(getString(a0.fingerprint_not_recognized));
        }
        W0();
    }

    /* access modifiers changed from: package-private */
    public void Q0(@NonNull CharSequence charSequence) {
        if (L0()) {
            b1(charSequence);
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void R0(@NonNull BiometricPrompt.b bVar) {
        X0(bVar);
    }

    /* access modifiers changed from: package-private */
    public void S0() {
        CharSequence R = this.K.R();
        if (R == null) {
            R = getString(a0.default_error_msg);
        }
        U0(13, R);
        B0(2);
    }

    /* access modifiers changed from: package-private */
    public void T0() {
        M0();
    }

    /* access modifiers changed from: package-private */
    public void U0(int i10, @NonNull CharSequence charSequence) {
        V0(i10, charSequence);
        dismiss();
    }

    /* access modifiers changed from: package-private */
    public void c1() {
        if (this.K.d0()) {
            return;
        }
        if (getContext() == null) {
            Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
            return;
        }
        this.K.z0(true);
        this.K.j0(true);
        if (L0()) {
            a1();
        } else {
            Z0();
        }
    }

    /* access modifiers changed from: package-private */
    public void dismiss() {
        this.K.z0(false);
        E0();
        if (!this.K.X() && isAdded()) {
            getParentFragmentManager().q().p(this).j();
        }
        Context context = getContext();
        if (context != null && o.e(context, Build.MODEL)) {
            this.K.p0(true);
            this.I.postDelayed(new r(this.K), 600);
        }
    }

    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 1) {
            this.K.n0(false);
            G0(i11);
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        D0();
    }

    public void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT == 29 && c.c(this.K.B())) {
            this.K.v0(true);
            this.I.postDelayed(new s(this.K), 250);
        }
    }

    public void onStop() {
        super.onStop();
        if (Build.VERSION.SDK_INT < 29 && !this.K.X() && !H0()) {
            B0(0);
        }
    }

    /* access modifiers changed from: package-private */
    public void y0(@NonNull BiometricPrompt.d dVar, @Nullable BiometricPrompt.c cVar) {
        androidx.fragment.app.s activity = getActivity();
        if (activity == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        this.K.y0(dVar);
        int b10 = c.b(dVar, cVar);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 23 || i10 >= 30 || b10 != 15 || cVar != null) {
            this.K.o0(cVar);
        } else {
            this.K.o0(m.a());
        }
        if (K0()) {
            this.K.x0(getString(a0.confirm_device_credential_password));
        } else {
            this.K.x0((CharSequence) null);
        }
        if (K0() && i.g(activity).a(255) != 0) {
            this.K.j0(true);
            M0();
        } else if (this.K.Y()) {
            this.I.postDelayed(new q(this), 600);
        } else {
            c1();
        }
    }

    /* access modifiers changed from: package-private */
    @RequiresApi
    @VisibleForTesting
    public void z0(@NonNull android.hardware.biometrics.BiometricPrompt biometricPrompt, @Nullable Context context) {
        String str;
        BiometricPrompt.CryptoObject d10 = m.d(this.K.K());
        CancellationSignal b10 = this.K.H().b();
        p pVar = new p();
        BiometricPrompt.AuthenticationCallback a10 = this.K.C().a();
        if (d10 == null) {
            try {
                m.b(biometricPrompt, b10, pVar, a10);
            } catch (NullPointerException e10) {
                Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e10);
                if (context != null) {
                    str = context.getString(a0.default_error_msg);
                } else {
                    str = "";
                }
                U0(1, str);
            }
        } else {
            m.a(biometricPrompt, d10, b10, pVar, a10);
        }
    }
}
