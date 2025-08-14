package ee;

import ae.y1;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.google.android.material.textfield.TextInputEditText;
import com.pokerstars.casinog.fragments.q;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRLoginAction;
import java.lang.ref.WeakReference;
import java.util.List;
import jf.a;
import jf.l;
import jf.q0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import we.h;
import we.i2;
import we.p1;

public final class i0 extends q {
    @NotNull
    public static final a T = new a((DefaultConstructorMarker) null);
    private String O;
    private String P;
    /* access modifiers changed from: private */
    public long Q;
    private y1 R;
    /* access modifiers changed from: private */
    @NotNull
    public String S = "";

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final i0 a(@NotNull String str, @NotNull String str2) {
            i0 i0Var = new i0();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_LOGIN", str);
            bundle.putString("ARG_PASSWORD", str2);
            i0Var.setArguments(bundle);
            return i0Var;
        }
    }

    public static final class b extends k {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ i0 f25260b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ WeakReference<i0> f25261c;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Error f25262l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(Error error) {
                super(0);
                this.f25262l = error;
            }

            @NotNull
            public final String invoke() {
                Error error = this.f25262l;
                return "Mf - onLoginError: " + error;
            }
        }

        /* renamed from: ee.i0$b$b  reason: collision with other inner class name */
        public static final class C0363b implements Navigator.OnCompletedListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Error f25263a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ PYRLoginAction f25264b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ String f25265c;

            C0363b(Error error, PYRLoginAction pYRLoginAction, String str) {
                this.f25263a = error;
                this.f25264b = pYRLoginAction;
                this.f25265c = str;
            }

            public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
                f0.A0().K0(this.f25263a, this.f25264b, this.f25265c);
            }
        }

        b(i0 i0Var, WeakReference<i0> weakReference) {
            this.f25260b = i0Var;
            this.f25261c = weakReference;
        }

        public void H(@NotNull String str) {
            f0.y0().getSharedPreferences("MfRSAPreference", 0).edit().putString("rsaPin", this.f25260b.S).apply();
        }

        public void b0(@NotNull Error error, @NotNull PYRLoginAction pYRLoginAction, @NotNull String str) {
            super.b0(error, pYRLoginAction, str);
            a3.v(a3.f30956a, this, (f) null, (e) null, (f[]) null, new a(error), 7, (Object) null);
            if (error.getRequestId() == this.f25260b.Q) {
                i0 i0Var = this.f25261c.get();
                if (pYRLoginAction == PYRLoginAction.PYRLA_None) {
                    if (i0Var != null) {
                        String errStr = error.getErrStr();
                        if (p1.u(errStr)) {
                            h.j(errStr, this.f25260b, true, (Runnable) null, (List) null, 0, (String) null, 120, (Object) null);
                        }
                    }
                } else if (i0Var != null) {
                    g3.f(i0Var, Navigator.AnimationType.SYMMETRIC, new C0363b(error, pYRLoginAction, str));
                } else {
                    f0.A0().K0(error, pYRLoginAction, str);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void H0(i0 i0Var, View view) {
        i0Var.S = i0Var.I0();
        String J0 = i0Var.J0();
        MfRAMService R1 = MfRAMService.R1();
        String str = i0Var.O;
        String str2 = null;
        if (str == null) {
            str = null;
        }
        String str3 = i0Var.P;
        if (str3 != null) {
            str2 = str3;
        }
        i0Var.Q = R1.W5(str, str2, i0Var.S, J0);
    }

    private final String I0() {
        String K0 = K0();
        return s.W0(K0, m.r(0, m.g(4, K0.length())));
    }

    private final String J0() {
        String K0 = K0();
        return s.W0(K0, m.r(m.g(4, K0.length()), m.g(10, K0.length())));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.f20350f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String K0() {
        /*
            r1 = this;
            ae.y1 r0 = r1.R
            if (r0 == 0) goto L_0x000d
            com.google.android.material.textfield.TextInputEditText r0 = r0.f20350f
            if (r0 == 0) goto L_0x000d
            android.text.Editable r0 = r0.getText()
            goto L_0x000e
        L_0x000d:
            r0 = 0
        L_0x000e:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ee.i0.K0():java.lang.String");
    }

    @NotNull
    public String i0() {
        return "sn.rsatoken-prompt";
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        y1 c10 = y1.c(layoutInflater, viewGroup, false);
        this.R = c10;
        return c10.b();
    }

    public void onDestroy() {
        super.onDestroy();
        if (!MfRAMService.R1().B3()) {
            l.f38944o.a().g0(q0.class);
        }
    }

    public void onDestroyView() {
        this.R = null;
        super.onDestroyView();
    }

    public void onResume() {
        TextInputEditText textInputEditText;
        super.onResume();
        i2 i2Var = i2.f28687a;
        y1 y1Var = this.R;
        if (y1Var != null) {
            textInputEditText = y1Var.f20350f;
        } else {
            textInputEditText = null;
        }
        i2Var.t(textInputEditText);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        int i10;
        super.onViewCreated(view, bundle);
        y1 y1Var = this.R;
        if (y1Var != null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.O = arguments.getString("ARG_LOGIN", "");
                this.P = arguments.getString("ARG_PASSWORD", "");
            }
            d.K(view, y7.f("rsa-style"));
            y1Var.f20346b.setText(z2.r("TXTMOB_Please_enter_your_RSA_Passcode_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            y1Var.f20348d.setText(z2.f31909a.f());
            y1Var.f20348d.setOnClickListener(new h0(this));
            ImageView imageView = y1Var.f20347c;
            if (k1.TRUST_ICON.on()) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            imageView.setVisibility(i10);
            y1Var.f20351g.requestFocus();
        }
    }

    public boolean shouldClose() {
        l.K(l.f38944o.a(), (a.C0674a) null, 1, (Object) null);
        return super.shouldClose();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new b(this, new WeakReference(this));
    }
}
