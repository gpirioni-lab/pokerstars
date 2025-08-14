package cf;

import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfStarsWebCashierView;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.impl.views.BaseWebViewHolderView;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.PYRUserFlags;
import com.pokerstars.mpsrv.UserInfo;
import com.pokerstars.mpsrv.mpsrvConstants;
import ge.m;
import hf.i;
import hf.u0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import ld.m1;
import le.l0;
import org.jetbrains.annotations.NotNull;
import we.f0;
import we.i1;
import wf.e0;

public final class b6 extends i0 {

    /* renamed from: l  reason: collision with root package name */
    private final LinearLayoutCompat f29443l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public MfStarsWebCashierView f29444m;

    /* renamed from: n  reason: collision with root package name */
    private t6 f29445n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public boolean f29446o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public boolean f29447p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final a f29448q = new a(this);

    public static final class a implements BaseWebViewHolderView.Delegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b6 f29449a;

        a(b6 b6Var) {
            this.f29449a = b6Var;
        }

        public void onCloseRequested() {
            m z10 = this.f29449a.z();
            if (z10 != null) {
                m.a.a(z10, (Navigator.OnCompletedListener) null, 1, (Object) null);
            }
        }

        public void onWebViewTitleUpdated() {
            boolean z10;
            String str;
            m z11 = this.f29449a.z();
            if (z11 != null) {
                MfStarsWebCashierView V = this.f29449a.f29444m;
                if (V != null) {
                    str = V.getWebTitle();
                } else {
                    str = null;
                }
                z11.a(str);
            }
            m z12 = this.f29449a.z();
            if (z12 != null) {
                MfStarsWebCashierView V2 = this.f29449a.f29444m;
                if (V2 != null) {
                    z10 = V2.showLeftBackButton();
                } else {
                    z10 = false;
                }
                z12.e(z10);
            }
        }

        public void showLoadingViewVisible(boolean z10) {
            m z11 = this.f29449a.z();
            if (z11 != null) {
                z11.i(z10);
            }
        }

        public void updateNavigationElements() {
            m z10 = this.f29449a.z();
            if (z10 != null) {
                z10.updateNavigationElements();
            }
        }
    }

    public static final class b extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b6 f29450a;

        b(b6 b6Var) {
            this.f29450a = b6Var;
        }

        public void H(@NotNull String str) {
            super.H(str);
            if (this.f29450a.f29446o) {
                this.f29450a.f29446o = false;
                this.f29450a.g0();
            }
        }

        public void Z() {
            boolean z10;
            super.Z();
            UserInfo F2 = MfRAMService.R1().F2();
            if (F2 != null) {
                z10 = F2.hasUserFlag(PYRUserFlags.PYRFLG_AccountClosed);
            } else {
                z10 = false;
            }
            if (z10 && !this.f29450a.f29447p) {
                this.f29450a.f29447p = true;
                this.f29450a.e0();
            }
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ b6 f29451l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(b6 b6Var) {
            super(0);
            this.f29451l = b6Var;
        }

        @NotNull
        public final String invoke() {
            l0 w10 = this.f29451l.w();
            String g10 = w10 != null ? w10.g() : null;
            return "openDeposit - with bonus code: " + g10;
        }
    }

    static final class d extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f29452l = new d();

        d() {
            super(0);
        }

        public final void invoke() {
            Authentication.requestLogout(true);
        }
    }

    public static final class e implements i1.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b6 f29453a;

        e(b6 b6Var) {
            this.f29453a = b6Var;
        }

        public void a() {
        }

        public void b() {
            m z10 = this.f29453a.z();
            if (z10 != null) {
                m.a.a(z10, (Navigator.OnCompletedListener) null, 1, (Object) null);
            }
        }

        public void c() {
            sd.a.h("sn.r2d.verify-account-id-scan");
            i.j().g(this.f29453a.u(), u0.I("sn.verify-account-idscan"));
        }
    }

    public b6(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f29443l = (LinearLayoutCompat) view.findViewById(m1.mainLayout);
    }

    private final void c0() {
        this.f29445n = new b(this);
    }

    private final void d0() {
        t6 t6Var = this.f29445n;
        if (t6Var != null) {
            t6Var.b();
        }
        this.f29445n = null;
    }

    /* access modifiers changed from: private */
    public final void e0() {
        List e10 = q.e(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_OK", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), mpsrvConstants.PYRBEButtonNameOk, new a6()));
        f0.o(f0.f28664a, (String) null, z2.r("TXTWCL_Your_XXAccountBrandXX_Account__ELL_4", "{{#resolve}}sw-help{{/resolve}}", (String) null, (String) null, (String) null, (String) null, 60, (Object) null), e10, d.f29452l, false, A(), 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void f0() {
        Authentication.requestLogout(true);
    }

    /* access modifiers changed from: private */
    public final void g0() {
        boolean z10 = true;
        if (!MfRAMService.R1().B3()) {
            this.f29446o = true;
            return;
        }
        if (!(x() == e0.RMF || x() == e0.RMFSignUp)) {
            z10 = false;
        }
        if (j4.f31247a.e0() && z10) {
            f0.f28664a.s(new e(this), A());
        }
    }

    public boolean B() {
        m z10;
        MfStarsWebCashierView mfStarsWebCashierView = this.f29444m;
        boolean z11 = false;
        if (mfStarsWebCashierView != null && !mfStarsWebCashierView.handleBackPressed()) {
            z11 = true;
        }
        if (z11 && (z10 = z()) != null) {
            m.a.a(z10, (Navigator.OnCompletedListener) null, 1, (Object) null);
        }
        return true;
    }

    public boolean T() {
        return true;
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        c0();
    }

    @NotNull
    public String q() {
        return "sn.r2d.deposit";
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: com.pokerstars.casinog.views.MfStarsWebCashierView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r5v1 */
    /* JADX WARNING: type inference failed for: r5v4 */
    /* JADX WARNING: type inference failed for: r5v7 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void s(boolean r15) {
        /*
            r14 = this;
            super.s(r15)
            ge.m r0 = r14.z()
            r1 = 0
            if (r0 == 0) goto L_0x000d
            r0.i(r1)
        L_0x000d:
            if (r15 == 0) goto L_0x0024
            java.lang.String r0 = r14.q()
            sd.a.h(r0)
            sd.c r0 = sd.c.f28159a
            java.lang.String r2 = r14.q()
            r0.C(r2)
            androidx.appcompat.widget.LinearLayoutCompat r0 = r14.f29443l
            we.i2.l(r0)
        L_0x0024:
            if (r15 == 0) goto L_0x00ba
            com.pokerstars.casinog.views.MfStarsWebCashierView r0 = r14.f29444m
            if (r0 != 0) goto L_0x00ba
            android.view.View r0 = r14.itemView
            android.content.Context r0 = r0.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            int r2 = ld.o1.item_r2d_deposit_cashier
            androidx.appcompat.widget.LinearLayoutCompat r3 = r14.f29443l
            android.view.View r0 = r0.inflate(r2, r3, r1)
            wf.e0 r2 = r14.x()
            wf.e0 r3 = wf.e0.RMF
            r4 = 1
            if (r2 == r3) goto L_0x0050
            wf.e0 r2 = r14.x()
            wf.e0 r3 = wf.e0.RMFSignUp
            if (r2 != r3) goto L_0x004e
            goto L_0x0050
        L_0x004e:
            r2 = 0
            goto L_0x0051
        L_0x0050:
            r2 = 1
        L_0x0051:
            wf.e0 r3 = r14.x()
            wf.e0 r5 = wf.e0.SignUp
            if (r3 == r5) goto L_0x0064
            wf.e0 r3 = r14.x()
            wf.e0 r5 = wf.e0.RMFSignUp
            if (r3 != r5) goto L_0x0062
            goto L_0x0064
        L_0x0062:
            r3 = 0
            goto L_0x0065
        L_0x0064:
            r3 = 1
        L_0x0065:
            r5 = 0
            if (r0 == 0) goto L_0x00ac
            int r6 = ld.m1.cashierView
            android.view.View r0 = r0.findViewById(r6)
            com.pokerstars.casinog.views.MfStarsWebCashierView r0 = (com.pokerstars.casinog.views.MfStarsWebCashierView) r0
            if (r0 == 0) goto L_0x00ac
            androidx.fragment.app.Fragment r6 = r14.u()
            r0.setFragment(r6)
            cf.b6$a r6 = r14.f29448q
            r0.setDelegate(r6)
            com.pokerstars.mf.a3 r6 = com.pokerstars.mf.a3.f30956a
            r8 = 0
            r9 = 0
            r10 = 0
            cf.b6$c r11 = new cf.b6$c
            r11.<init>(r14)
            r12 = 7
            r13 = 0
            r7 = r0
            com.pokerstars.mf.a3.f(r6, r7, r8, r9, r10, r11, r12, r13)
            com.pokerstars.mpbba.api.components.WebComponentsEnums$WebCashierMode r6 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebCashierMode.R2D_DEPOSIT
            le.l0 r7 = r14.w()
            if (r7 == 0) goto L_0x009a
            java.lang.String r5 = r7.g()
        L_0x009a:
            r0.initView(r6, r2, r3, r5)
            androidx.appcompat.widget.LinearLayoutCompat r2 = r14.f29443l
            if (r2 == 0) goto L_0x00a4
            r2.removeAllViews()
        L_0x00a4:
            androidx.appcompat.widget.LinearLayoutCompat r2 = r14.f29443l
            if (r2 == 0) goto L_0x00ab
            r2.addView(r0)
        L_0x00ab:
            r5 = r0
        L_0x00ac:
            r14.f29444m = r5
            ge.m r0 = r14.z()
            if (r0 == 0) goto L_0x00b7
            r0.i(r4)
        L_0x00b7:
            r14.g0()
        L_0x00ba:
            ge.m r0 = r14.z()
            if (r0 == 0) goto L_0x00c5
            com.pokerstars.casinog.views.MfStarsWebCashierView r2 = r14.f29444m
            r0.c(r2, r15)
        L_0x00c5:
            if (r15 == 0) goto L_0x00d8
            ge.m r15 = r14.z()
            if (r15 == 0) goto L_0x00d8
            com.pokerstars.casinog.views.MfStarsWebCashierView r0 = r14.f29444m
            if (r0 == 0) goto L_0x00d5
            boolean r1 = r0.showLeftBackButton()
        L_0x00d5:
            r15.e(r1)
        L_0x00d8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.b6.s(boolean):void");
    }

    public void t() {
        this.f29444m = null;
        d0();
    }
}
