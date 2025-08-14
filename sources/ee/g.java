package ee;

import ae.w0;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.pokerstars.casinog.fragments.q;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRLoginAction;
import java.lang.ref.WeakReference;
import java.util.List;
import jf.l;
import jf.m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import we.h;
import we.p1;

public final class g extends q {
    @NotNull
    public static final a T = new a((DefaultConstructorMarker) null);
    private w0 O;
    private String P;
    private String Q;
    private String R;
    /* access modifiers changed from: private */
    public long S;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final g a(@NotNull String str, @NotNull String str2, String str3) {
            g gVar = new g();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_LOGIN", str);
            bundle.putString("ARG_PASSWORD", str2);
            bundle.putString("ARG_PIN_CODE", str3);
            gVar.setArguments(bundle);
            return gVar;
        }
    }

    public static final class b extends k {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ g f25252b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ WeakReference<g> f25253c;

        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f25254a;

            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            static {
                /*
                    com.pokerstars.mpsrv.PYRLoginAction[] r0 = com.pokerstars.mpsrv.PYRLoginAction.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.pokerstars.mpsrv.PYRLoginAction r1 = com.pokerstars.mpsrv.PYRLoginAction.PYRLA_None     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.pokerstars.mpsrv.PYRLoginAction r1 = com.pokerstars.mpsrv.PYRLoginAction.PYRLA_InvalidDateOfBirth     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    f25254a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: ee.g.b.a.<clinit>():void");
            }
        }

        /* renamed from: ee.g$b$b  reason: collision with other inner class name */
        static final class C0362b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Error f25255l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0362b(Error error) {
                super(0);
                this.f25255l = error;
            }

            @NotNull
            public final String invoke() {
                Error error = this.f25255l;
                return "Mf - onLoginError: " + error;
            }
        }

        b(g gVar, WeakReference<g> weakReference) {
            this.f25252b = gVar;
            this.f25253c = weakReference;
        }

        public void b0(@NotNull Error error, @NotNull PYRLoginAction pYRLoginAction, @NotNull String str) {
            super.b0(error, pYRLoginAction, str);
            a3.v(a3.f30956a, this, (f) null, (e) null, (f[]) null, new C0362b(error), 7, (Object) null);
            if (error.getRequestId() == this.f25252b.S) {
                g gVar = this.f25253c.get();
                int i10 = a.f25254a[pYRLoginAction.ordinal()];
                if (i10 != 1 && i10 != 2) {
                    f0.A0().K0(error, pYRLoginAction, str);
                } else if (gVar != null) {
                    String errStr = error.getErrStr();
                    if (p1.u(errStr)) {
                        h.j(errStr, this.f25252b, true, (Runnable) null, (List) null, 0, (String) null, 120, (Object) null);
                    }
                }
            }
        }
    }

    private final void G0() {
        boolean z10;
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("ARG_LOGIN");
            String string2 = arguments.getString("ARG_PASSWORD");
            String string3 = arguments.getString("ARG_PIN_CODE");
            w0 w0Var = this.O;
            if (w0Var != null) {
                boolean z11 = false;
                if (string == null || string.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    if (string2 == null || string2.length() == 0) {
                        z11 = true;
                    }
                    if (!z11) {
                        this.S = MfRAMService.R1().V5(string, string2, string3, w0Var.f20279b.getYear(), w0Var.f20279b.getMonth() + 1, w0Var.f20279b.getDayOfMonth());
                        return;
                    }
                }
                this.S = MfRAMService.R1().Y5(w0Var.f20279b.getYear(), w0Var.f20279b.getMonth() + 1, w0Var.f20279b.getDayOfMonth());
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void H0(g gVar, View view) {
        gVar.G0();
    }

    @NotNull
    public String i0() {
        return "sn.dob-prompt";
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        w0 c10 = w0.c(layoutInflater, viewGroup, false);
        this.O = c10;
        return c10.b();
    }

    public void onDestroy() {
        super.onDestroy();
        if (!MfRAMService.R1().B3()) {
            l.f38944o.a().g0(m.class);
        }
    }

    public void onDestroyView() {
        this.O = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        int i10;
        super.onViewCreated(view, bundle);
        w0 w0Var = this.O;
        if (w0Var != null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.P = arguments.getString("ARG_LOGIN", "");
                this.Q = arguments.getString("ARG_PASSWORD", "");
                this.R = arguments.getString("ARG_PIN_CODE", "");
            }
            w0Var.f20280c.setText(z2.r("TXTCLI_Please_provide_date_of_birth", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            w0Var.f20282e.setText(z2.f31909a.f());
            w0Var.f20282e.setOnClickListener(new f(this));
            ImageView imageView = w0Var.f20281d;
            if (k1.TRUST_ICON.on()) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            imageView.setVisibility(i10);
            d.K(w0Var.b(), y7.f("date-of-birth-style"));
        }
    }

    public boolean shouldClose() {
        l.a aVar = l.f38944o;
        l a10 = aVar.a();
        jf.a i02 = aVar.a().i0();
        a10.Q(true, i02 != null ? i02.l() : null);
        return true;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new b(this, new WeakReference(this));
    }
}
