package ee;

import ae.y0;
import ag.v;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import com.pokerstars.casinog.fragments.q;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.t;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRLoginAction;
import java.lang.ref.WeakReference;
import java.util.List;
import jf.a;
import jf.j;
import jf.l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.f0;
import ld.j1;
import org.jetbrains.annotations.NotNull;
import we.g0;
import we.h;
import we.p1;
import we.q0;
import we.v0;

@RequiresApi
public final class e extends q {
    @NotNull
    public static final a T = new a((DefaultConstructorMarker) null);
    private boolean O = true;
    /* access modifiers changed from: private */
    public boolean P;
    /* access modifiers changed from: private */
    public boolean Q;
    /* access modifiers changed from: private */
    public long R;
    private y0 S;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public static final void c(WeakReference weakReference) {
            e eVar = (e) weakReference.get();
            if (eVar != null) {
                eVar.W0();
            }
        }

        @NotNull
        public final Runnable b(@NotNull e eVar) {
            return new d(new WeakReference(eVar));
        }

        @NotNull
        public final e d(int i10, String str) {
            e eVar = new e();
            Bundle bundle = new Bundle();
            bundle.putInt("ARG_MODE", i10);
            bundle.putString("NEW_PASSWORD", str);
            eVar.setArguments(bundle);
            return eVar;
        }
    }

    public static final class b implements t.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f25231a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ s f25232b;

        public static final class a implements v {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ e f25233a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f25234b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ String f25235c;

            a(e eVar, String str, String str2) {
                this.f25233a = eVar;
                this.f25234b = str;
                this.f25235c = str2;
            }

            public void a(boolean z10) {
                if (z10) {
                    this.f25233a.R = MfRAMService.R1().T5(this.f25234b, this.f25235c);
                    return;
                }
                String r10 = z2.r("TXTMOB_To_continueX_we_need_to_verify_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                e eVar = this.f25233a;
                h.j(r10, eVar, false, e.T.b(eVar), (List) null, 0, (String) null, 112, (Object) null);
            }
        }

        b(e eVar, s sVar) {
            this.f25231a = eVar;
            this.f25232b = sVar;
        }

        public void a() {
            l.K(l.f38944o.a(), (a.C0674a) null, 1, (Object) null);
        }

        public void b(@NotNull String str) {
            this.f25231a.P = true;
            sd.c.f28159a.C("biometric-login-success");
            this.f25231a.Y0();
            String r10 = f4.f31157e.a().r("mfprefs_starsid");
            if (!q0.d() || !k1.COUNTRY_FILTERING.on()) {
                this.f25231a.R = MfRAMService.R1().T5(r10, str);
            } else {
                ag.q.K(this.f25232b, new a(this.f25231a, r10, str));
            }
        }

        public void c() {
            t.b.a.b(this);
        }

        public void d() {
            if (t.f31659i.j()) {
                this.f25231a.X0();
                this.f25231a.O0();
            }
        }

        public void e() {
            this.f25231a.V0();
        }

        public void f() {
            f0.N1(z2.r("TXTMOB_Too_many_biometric_attemptsX_P_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), 1);
            l.K(l.f38944o.a(), (a.C0674a) null, 1, (Object) null);
        }
    }

    public static final class c implements t.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f25236a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ jf.a f25237b;

        c(e eVar, jf.a aVar) {
            this.f25236a = eVar;
            this.f25237b = aVar;
        }

        public void a() {
            f4.f31157e.a().z("mfprefs_touchid_on", false);
            this.f25236a.Y0();
            this.f25236a.W0();
            if (this.f25237b instanceof j) {
                MfRAMService.R1().h6();
            }
        }

        public void b(@NotNull String str) {
            t.b.a.a(this, str);
        }

        public void c() {
            this.f25236a.P = true;
            this.f25236a.Q = true;
            this.f25236a.Y0();
            f0.N1(z2.r("TXTMOB_Your_biometric_authentication__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), 1);
            this.f25236a.Q0(false);
            if (this.f25237b instanceof j) {
                MfRAMService.R1().i6();
            }
        }

        public void d() {
            if (t.f31659i.j()) {
                this.f25236a.X0();
                this.f25236a.P0();
            }
        }

        public void e() {
            f4.f31157e.a().z("mfprefs_touchid_on", false);
            this.f25236a.V0();
            this.f25236a.W0();
            if (this.f25237b instanceof j) {
                MfRAMService.R1().h6();
            }
        }

        public void f() {
            f4.f31157e.a().z("mfprefs_touchid_on", false);
            f0.N1(z2.r("TXTMOB_Too_many_biometric_attemptsX_P_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), 1);
            this.f25236a.Y0();
            this.f25236a.W0();
            if (this.f25237b instanceof j) {
                MfRAMService.R1().h6();
            }
        }
    }

    public static final class d implements t.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f25238a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ jf.a f25239b;

        d(e eVar, jf.a aVar) {
            this.f25238a = eVar;
            this.f25239b = aVar;
        }

        public void a() {
            f4.f31157e.a().z("mfprefs_touchid_on", false);
            this.f25238a.Y0();
            this.f25238a.W0();
            if (this.f25239b instanceof j) {
                MfRAMService.R1().h6();
            }
        }

        public void b(@NotNull String str) {
            t.b.a.a(this, str);
        }

        public void c() {
            this.f25238a.P = true;
            this.f25238a.Q = true;
            this.f25238a.Y0();
            f0.N1(z2.r("TXTMOB_Your_biometric_authentication__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), 1);
            this.f25238a.Q0(false);
            if (this.f25239b instanceof j) {
                MfRAMService.R1().i6();
            }
        }

        public void d() {
            if (t.f31659i.j()) {
                this.f25238a.X0();
                this.f25238a.P0();
            }
        }

        public void e() {
            f4.f31157e.a().z("mfprefs_touchid_on", false);
            this.f25238a.V0();
            this.f25238a.W0();
            if (this.f25239b instanceof j) {
                MfRAMService.R1().h6();
            }
        }

        public void f() {
            f4.f31157e.a().z("mfprefs_touchid_on", false);
            f0.N1(z2.r("TXTMOB_Too_many_biometric_attemptsX_P_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), 1);
            this.f25238a.Y0();
            this.f25238a.W0();
            if (this.f25239b instanceof j) {
                MfRAMService.R1().h6();
            }
        }
    }

    /* renamed from: ee.e$e  reason: collision with other inner class name */
    public static final class C0361e extends k {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e f25240b;

        C0361e(e eVar) {
            this.f25240b = eVar;
        }

        public void b0(@NotNull Error error, @NotNull PYRLoginAction pYRLoginAction, @NotNull String str) {
            super.b0(error, pYRLoginAction, str);
            if (error.getRequestId() == this.f25240b.R) {
                f0.A0().K0(error, pYRLoginAction, str);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void O0() {
        this.P = false;
        s activity = getActivity();
        if (activity != null) {
            t.c cVar = t.f31659i;
            if (cVar.f().A(activity)) {
                cVar.f().K(activity, new b(this, activity));
                return;
            }
        }
        R0();
    }

    /* access modifiers changed from: private */
    public final void P0() {
        this.P = false;
        jf.a i02 = l.f38944o.a().i0();
        s activity = getActivity();
        if (activity != null) {
            f4.f31157e.a().z("mfprefs_touchid_on", true);
            String U0 = U0();
            if (U0 == null) {
                U0 = Configuration.getPassword();
            }
            if (p1.u(U0)) {
                t.c cVar = t.f31659i;
                if (cVar.f().k()) {
                    cVar.f().G(new c(this, i02));
                } else {
                    cVar.f().L(activity, new d(this, i02), U0);
                }
            } else {
                Y0();
            }
        }
    }

    /* access modifiers changed from: private */
    public final void Q0(boolean z10) {
        Fragment parentFragment = getParentFragment();
        b bVar = parentFragment instanceof b ? (b) parentFragment : null;
        if (bVar != null) {
            bVar.N0(z10);
        }
    }

    private final void R0() {
        f0.M.postDelayed(new c(this), 100);
    }

    /* access modifiers changed from: private */
    public static final void S0(e eVar) {
        eVar.Y0();
    }

    private final Integer T0() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return Integer.valueOf(arguments.getInt("ARG_MODE"));
        }
        return null;
    }

    private final String U0() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("NEW_PASSWORD");
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final void V0() {
        s activity = getActivity();
        if (activity != null) {
            Intent createConfirmDeviceCredentialIntent = ((KeyguardManager) activity.getSystemService("keyguard")).createConfirmDeviceCredentialIntent("Authentication", "");
            if (createConfirmDeviceCredentialIntent != null) {
                startActivityForResult(createConfirmDeviceCredentialIntent, 3);
            } else {
                f0.N1(z2.r("TXTMOB_Device_authentication_has_not__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), 1);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void W0() {
        Q0(true);
    }

    private final void Z0() {
        a1(ld.k1.ic_fingerprint_login, z2.r("TXTMOB_Login_using_biometrics", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), g0.d() ? j1.starsWhite : j1.starsDark);
    }

    private final void a1(int i10, String str, int i11) {
        y0 y0Var;
        if (isAdded() && (y0Var = this.S) != null) {
            y0Var.f20341e.setImageResource(i10);
            y0Var.f20344h.setText(str);
            y0Var.f20344h.setTextColor(getResources().getColor(i11, (Resources.Theme) null));
        }
    }

    public final void X0() {
        t.f31659i.f().l();
    }

    public final void Y0() {
        X0();
        this.O = false;
    }

    @NotNull
    public String i0() {
        return "sn.gai.dontsend";
    }

    public void onActivityResult(int i10, int i11, Intent intent) {
        if (i10 == 3 && i11 != -1) {
            f0.N1(z2.r("TXTMOB_Authentication_has_been_cancel_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), 1);
            Fragment parentFragment = getParentFragment();
            if (parentFragment != null && (parentFragment instanceof b) && ((b) parentFragment).shouldClose()) {
                W0();
            }
            Y0();
        }
    }

    public void onCreate(Bundle bundle) {
        Integer T0;
        super.onCreate(bundle);
        Integer T02 = T0();
        boolean z10 = true;
        if (T02 == null || T02.intValue() != 1) {
            z10 = false;
        }
        t.f31659i.f().H(z10);
        if (tf.q.f39874p0.c().r0() && (T0 = T0()) != null && T0.intValue() == 2) {
            MfRAMService.R1().N2();
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        y0 c10 = y0.c(layoutInflater, viewGroup, false);
        this.S = c10;
        return c10.b();
    }

    public void onDestroy() {
        X0();
        super.onDestroy();
    }

    public void onDestroyView() {
        this.S = null;
        super.onDestroyView();
    }

    public void onPause() {
        t.c cVar = t.f31659i;
        cVar.f().M();
        cVar.f().G((t.b) null);
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        t.c cVar = t.f31659i;
        t f10 = cVar.f();
        Bundle arguments = getArguments();
        boolean z10 = false;
        if (arguments != null && 1 == arguments.getInt("ARG_MODE")) {
            z10 = true;
        }
        f10.H(z10);
        Context context = getContext();
        if (context == null) {
            return;
        }
        if (!cVar.i(context) || !this.O) {
            R0();
            return;
        }
        Integer T0 = T0();
        if (T0 != null && T0.intValue() == 1) {
            P0();
        } else if (T0 != null && T0.intValue() == 2) {
            O0();
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        int i10;
        super.onViewCreated(view, bundle);
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h("fullscreen-auth-fingerprint-style")));
        Z0();
        y0 y0Var = this.S;
        if (y0Var != null) {
            v0.f28793a.b(y0Var.f20339c, y0Var.f20338b, y0Var.f20343g);
            y0Var.f20344h.setText(z2.r("TXTMOB_Login_using_biometrics", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            ImageView imageView = y0Var.f20342f;
            if (k1.TRUST_ICON.on()) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            imageView.setVisibility(i10);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new C0361e(this);
    }
}
