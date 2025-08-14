package cf;

import android.text.Editable;
import android.view.View;
import androidx.fragment.app.Fragment;
import be.g;
import be.i;
import be.r;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfErrorView;
import com.pokerstars.casinog.views.MfSelectionView;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.PYRUserDataUpdateType;
import com.pokerstars.mpsrv.UserInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import ld.m1;
import le.l0;
import org.jetbrains.annotations.NotNull;
import tf.m;
import tf.p;
import tf.q;
import we.f0;
import we.h;
import we.i2;
import we.p1;
import we.v1;
import we.z;
import wf.d1;
import wf.m0;
import wf.p0;
import wf.s0;
import wf.w;
import wf.x0;

public final class b7 extends i0 {

    /* renamed from: l  reason: collision with root package name */
    private final MfSelectionView f29454l;

    /* renamed from: m  reason: collision with root package name */
    private final MfSelectionView f29455m;

    /* renamed from: n  reason: collision with root package name */
    private final MfSelectionView f29456n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p0 f29457o = new p0();
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public final TextInputLayout f29458p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public final TextInputEditText f29459q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final String f29460r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final m0 f29461s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final d1 f29462t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public final MfErrorView f29463u;

    static final class a extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ MfSelectionView f29464l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ b7 f29465m;

        /* renamed from: cf.b7$a$a  reason: collision with other inner class name */
        static final class C0465a extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ MfSelectionView f29466l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ b7 f29467m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0465a(MfSelectionView mfSelectionView, b7 b7Var) {
                super(0);
                this.f29466l = mfSelectionView;
                this.f29467m = b7Var;
            }

            public final void invoke() {
                this.f29466l.setEnabled(true);
                MfErrorView U = this.f29467m.f29463u;
                if (U != null) {
                    U.a();
                }
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(MfSelectionView mfSelectionView, b7 b7Var) {
            super(0);
            this.f29464l = mfSelectionView;
            this.f29465m = b7Var;
        }

        public final void invoke() {
            this.f29464l.setEnabled(false);
            g.f20632h0.a(new C0465a(this.f29464l, this.f29465m));
        }
    }

    static final class b extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ MfSelectionView f29468l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ b7 f29469m;

        static final class a extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ MfSelectionView f29470l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ b7 f29471m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(MfSelectionView mfSelectionView, b7 b7Var) {
                super(0);
                this.f29470l = mfSelectionView;
                this.f29471m = b7Var;
            }

            public final void invoke() {
                this.f29470l.setEnabled(true);
                MfErrorView U = this.f29471m.f29463u;
                if (U != null) {
                    U.a();
                }
                TextInputEditText V = this.f29471m.f29459q;
                if (V != null) {
                    V.setText((CharSequence) null);
                }
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(MfSelectionView mfSelectionView, b7 b7Var) {
            super(0);
            this.f29468l = mfSelectionView;
            this.f29469m = b7Var;
        }

        public final void invoke() {
            this.f29468l.setEnabled(false);
            i.f20638h0.a(new a(this.f29468l, this.f29469m));
        }
    }

    static final class c extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ MfSelectionView f29472l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ b7 f29473m;

        static final class a extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ MfSelectionView f29474l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ b7 f29475m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(MfSelectionView mfSelectionView, b7 b7Var) {
                super(0);
                this.f29474l = mfSelectionView;
                this.f29475m = b7Var;
            }

            public final void invoke() {
                this.f29474l.setEnabled(true);
                MfErrorView U = this.f29475m.f29463u;
                if (U != null) {
                    U.a();
                }
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(MfSelectionView mfSelectionView, b7 b7Var) {
            super(0);
            this.f29472l = mfSelectionView;
            this.f29473m = b7Var;
        }

        public final void invoke() {
            this.f29472l.setEnabled(false);
            r.f20672h0.a(new a(this.f29472l, this.f29473m));
        }
    }

    static final class d extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ b7 f29476l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(b7 b7Var) {
            super(0);
            this.f29476l = b7Var;
        }

        public final void invoke() {
            f0.o(f0.f28664a, z2.r("TXTMOB_Birth_place_is_locked", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), (String) null, (List) null, (Function0) null, false, this.f29476l.A(), 30, (Object) null);
        }
    }

    static final class e extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ b7 f29477l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(b7 b7Var) {
            super(0);
            this.f29477l = b7Var;
        }

        public final void invoke() {
            TextInputLayout W = this.f29477l.f29458p;
            if (W != null) {
                W.setEndIconVisible(false);
            }
        }
    }

    public b7(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f29454l = (MfSelectionView) view.findViewById(m1.svCountryOfBirth);
        this.f29455m = (MfSelectionView) view.findViewById(m1.svRegionOfBirth);
        this.f29456n = (MfSelectionView) view.findViewById(m1.svCityOfBirth);
        TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(m1.tilCityOfBirth);
        this.f29458p = textInputLayout;
        TextInputEditText textInputEditText = (TextInputEditText) view.findViewById(m1.etCityOfBirth);
        this.f29459q = textInputEditText;
        String r10 = z2.r("TXTCLI_City_of_Birth", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.f29460r = r10;
        m0 m0Var = new m0(s0.CityOfBirth);
        this.f29461s = m0Var;
        this.f29462t = new d1(textInputEditText, textInputLayout, r10, m0Var, (x0) null, 16, (DefaultConstructorMarker) null);
        this.f29463u = (MfErrorView) view.findViewById(m1.errorView);
    }

    private final void X() {
        d1.j(this.f29462t, d1.b.a.Address, (String) null, (Function1) null, (Function1) null, 14, (Object) null);
        o0();
    }

    private final void Y() {
        MfSelectionView mfSelectionView = this.f29456n;
        if (mfSelectionView != null) {
            mfSelectionView.setHint(z2.r("TXTCLI_City_of_Birth", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            mfSelectionView.setOnClickListener(new a(mfSelectionView, this));
            n0();
        }
    }

    private final void Z() {
        MfSelectionView mfSelectionView = this.f29454l;
        if (mfSelectionView != null) {
            mfSelectionView.setHint(z2.r("TXTCLI_Country_of_Birth", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            mfSelectionView.setOnClickListener(new b(mfSelectionView, this));
            p0();
        }
    }

    private final void a0() {
        String str;
        MfSelectionView mfSelectionView = this.f29455m;
        if (mfSelectionView != null) {
            q c10 = q.f39874p0.c();
            if (c10 instanceof m) {
                str = z2.r("TXTWCL_Department_of_birth", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            } else if (c10 instanceof p) {
                str = z2.r("TXTWCL_Province_of_birth", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            } else {
                h.x("Missing hint message for place of birth region", n0.b(MfSelectionView.class).n(), (String) null, 4, (Object) null);
                str = "";
            }
            mfSelectionView.setHint(str);
            mfSelectionView.setOnClickListener(new c(mfSelectionView, this));
            q0();
        }
    }

    private final le.g b0() {
        return w.f40773a.i();
    }

    private final le.i c0() {
        return w.f40773a.j();
    }

    private final le.n0 d0() {
        return w.f40773a.k();
    }

    private final boolean e0() {
        return w.f40773a.l();
    }

    private final boolean f0() {
        return z.U(w.f40773a.u());
    }

    private final boolean g0(String str) {
        p0 p0Var = this.f29457o;
        if (str == null) {
            str = "";
        }
        return p0Var.b(str).isValid();
    }

    private final void h0() {
        String str;
        String str2;
        String str3;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        if (q.f39874p0.c() instanceof p) {
            UserInfo F2 = MfRAMService.R1().F2();
            if (F2 != null) {
                str = F2.getCountryOfBirth();
            } else {
                str = null;
            }
            boolean u10 = p1.u(str);
            if (F2 != null) {
                str2 = F2.getStateOfBirth();
            } else {
                str2 = null;
            }
            boolean u11 = p1.u(str2);
            if (F2 != null) {
                str3 = F2.getCityOfBirth();
            } else {
                str3 = null;
            }
            boolean u12 = p1.u(str3);
            boolean z14 = true;
            if (!u10 || !u11 || !u12) {
                z10 = false;
            } else {
                z10 = true;
            }
            l0 w10 = w();
            if (w10 != null) {
                z11 = Intrinsics.a(w10.f0(), Boolean.TRUE);
            } else {
                z11 = false;
            }
            l0 w11 = w();
            if (w11 != null) {
                z12 = Intrinsics.a(w11.g0(), Boolean.TRUE);
            } else {
                z12 = false;
            }
            l0 w12 = w();
            if (w12 != null) {
                z13 = Intrinsics.a(w12.e0(), Boolean.TRUE);
            } else {
                z13 = false;
            }
            if (!z11 && !z12 && !z13) {
                z14 = false;
            }
            if (z10 || z14) {
                k0();
                if (u10 || z11) {
                    v1.f28794a.g(this.f29454l);
                } else {
                    v1.f28794a.s(this.f29454l);
                }
                if (u11 || z12) {
                    v1.f28794a.g(this.f29455m);
                } else {
                    v1.f28794a.s(this.f29455m);
                }
                if (u12 || z13) {
                    v1 v1Var = v1.f28794a;
                    v1Var.g(this.f29456n);
                    v1Var.h((String) null, this.f29458p, this.f29459q, new d(this));
                    TextInputLayout textInputLayout = this.f29458p;
                    if (textInputLayout != null) {
                        textInputLayout.setAlpha(0.5f);
                    }
                    z.b(new e(this));
                    return;
                }
                v1 v1Var2 = v1.f28794a;
                v1Var2.s(this.f29456n);
                v1Var2.r(this.f29458p, this.f29459q);
                TextInputLayout textInputLayout2 = this.f29458p;
                if (textInputLayout2 != null) {
                    textInputLayout2.setAlpha(1.0f);
                }
            }
        }
    }

    private final void i0() {
        String str;
        String str2;
        String str3;
        String str4;
        w wVar = w.f40773a;
        le.g i10 = wVar.i();
        String str5 = null;
        if (i10 != null) {
            str = i10.a();
        } else {
            str = null;
        }
        l0 w10 = w();
        if (w10 != null) {
            str2 = w10.m();
        } else {
            str2 = null;
        }
        UserInfo F2 = MfRAMService.R1().F2();
        if (F2 == null || (str3 = F2.getCityOfBirth()) == null) {
            str3 = "";
        }
        boolean z10 = true;
        if (e0()) {
            if (str == null) {
                if (str2 == null) {
                    if (str3.length() <= 0) {
                        z10 = false;
                    }
                    if (z10) {
                        str = str3;
                    } else {
                        str = null;
                    }
                } else {
                    str = str2;
                }
            }
            le.i j10 = wVar.j();
            if (j10 != null) {
                str4 = j10.c();
            } else {
                str4 = null;
            }
            le.n0 k10 = wVar.k();
            if (k10 != null) {
                str5 = k10.a();
            }
            wVar.w(wVar.e(str, str4, str5));
            return;
        }
        TextInputEditText textInputEditText = this.f29459q;
        if (textInputEditText != null) {
            if (str != null) {
                str5 = str;
            } else if (str2 == null) {
                if (str3.length() <= 0) {
                    z10 = false;
                }
                if (z10) {
                    str5 = str3;
                }
            } else {
                str5 = str2;
            }
            textInputEditText.setText(str5);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0050, code lost:
        if (r2 == true) goto L_0x0054;
     */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0045  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void j0() {
        /*
            r6 = this;
            le.l0 r0 = r6.w()
            r1 = 0
            if (r0 == 0) goto L_0x000c
            java.lang.String r0 = r0.n()
            goto L_0x000d
        L_0x000c:
            r0 = r1
        L_0x000d:
            com.pokerstars.mf.MfRAMService r2 = com.pokerstars.mf.MfRAMService.R1()
            com.pokerstars.mpsrv.UserInfo r2 = r2.F2()
            if (r2 == 0) goto L_0x001c
            java.lang.String r2 = r2.getCountryOfBirth()
            goto L_0x001d
        L_0x001c:
            r2 = r1
        L_0x001d:
            com.pokerstars.mf.MfRAMService r3 = com.pokerstars.mf.MfRAMService.R1()
            com.pokerstars.mpsrv.UserInfo r3 = r3.F2()
            if (r3 == 0) goto L_0x002b
            java.lang.String r1 = r3.getCountryCode()
        L_0x002b:
            wf.w r3 = wf.w.f40773a
            if (r0 != 0) goto L_0x0064
            r0 = 1
            r4 = 0
            if (r2 == 0) goto L_0x0040
            int r5 = r2.length()
            if (r5 <= 0) goto L_0x003b
            r5 = 1
            goto L_0x003c
        L_0x003b:
            r5 = 0
        L_0x003c:
            if (r5 != r0) goto L_0x0040
            r5 = 1
            goto L_0x0041
        L_0x0040:
            r5 = 0
        L_0x0041:
            if (r5 == 0) goto L_0x0045
            r0 = r2
            goto L_0x0064
        L_0x0045:
            if (r1 == 0) goto L_0x0053
            int r2 = r1.length()
            if (r2 <= 0) goto L_0x004f
            r2 = 1
            goto L_0x0050
        L_0x004f:
            r2 = 0
        L_0x0050:
            if (r2 != r0) goto L_0x0053
            goto L_0x0054
        L_0x0053:
            r0 = 0
        L_0x0054:
            if (r0 == 0) goto L_0x0058
            r0 = r1
            goto L_0x0064
        L_0x0058:
            com.pokerstars.mf.MfRAMService r0 = com.pokerstars.mf.MfRAMService.R1()
            le.i r0 = r0.q2()
            java.lang.String r0 = r0.c()
        L_0x0064:
            le.i r0 = r3.f(r0)
            r3.x(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.b7.j0():void");
    }

    private final void k0() {
        j0();
        l0();
        i0();
    }

    private final void l0() {
        String str;
        String str2;
        String str3;
        boolean z10;
        w wVar = w.f40773a;
        le.n0 k10 = wVar.k();
        String str4 = null;
        if (k10 != null) {
            str = k10.a();
        } else {
            str = null;
        }
        l0 w10 = w();
        if (w10 != null) {
            str2 = w10.X();
        } else {
            str2 = null;
        }
        UserInfo F2 = MfRAMService.R1().F2();
        if (F2 == null || (str3 = F2.getStateOfBirth()) == null) {
            str3 = "";
        }
        if (str != null) {
            str4 = str;
        } else if (str2 == null) {
            if (str3.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                str4 = str3;
            } else if (wVar.u().size() == 1) {
                str4 = ((le.n0) z.h0(wVar.u())).a();
            }
        } else {
            str4 = str2;
        }
        wVar.y(wVar.h(str4));
    }

    private final void m0() {
        Editable text;
        String str;
        le.n0 d02;
        String str2;
        l0 w10 = w();
        String str3 = null;
        if (w10 != null) {
            le.i c02 = c0();
            if (c02 != null) {
                str2 = c02.c();
            } else {
                str2 = null;
            }
            w10.v0(str2);
        }
        l0 w11 = w();
        if (w11 != null) {
            if (!f0() || (d02 = d0()) == null) {
                str = null;
            } else {
                str = d02.a();
            }
            w11.h1(str);
        }
        l0 w12 = w();
        if (w12 != null) {
            if (e0()) {
                le.g b02 = b0();
                if (b02 != null) {
                    str3 = b02.a();
                }
            } else {
                TextInputEditText textInputEditText = this.f29459q;
                if (!(textInputEditText == null || (text = textInputEditText.getText()) == null)) {
                    str3 = text.toString();
                }
            }
            w12.u0(str3);
        }
    }

    private final void n0() {
        int i10;
        float f10;
        String str;
        boolean z10;
        MfSelectionView mfSelectionView = this.f29456n;
        if (mfSelectionView != null) {
            boolean m10 = w.f40773a.m();
            if (e0()) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            mfSelectionView.setVisibility(i10);
            mfSelectionView.setEnabled(m10);
            if (m10) {
                f10 = 1.0f;
            } else {
                f10 = 0.5f;
            }
            mfSelectionView.setAlpha(f10);
            le.g b02 = b0();
            String str2 = null;
            if (b02 != null) {
                str = b02.a();
            } else {
                str = null;
            }
            MfSelectionView.c(mfSelectionView, str, (String) null, 2, (Object) null);
            if (q.f39874p0.c() instanceof p) {
                UserInfo F2 = MfRAMService.R1().F2();
                if (F2 != null) {
                    str2 = F2.getCityOfBirth();
                }
                boolean u10 = p1.u(str2);
                l0 w10 = w();
                if (w10 != null) {
                    z10 = Intrinsics.a(w10.e0(), Boolean.TRUE);
                } else {
                    z10 = false;
                }
                if (u10 || z10) {
                    mfSelectionView.setEnabled(false);
                    mfSelectionView.setAlpha(0.5f);
                }
            }
        }
    }

    private final void o0() {
        int i10;
        TextInputLayout textInputLayout = this.f29458p;
        if (textInputLayout != null) {
            if (!e0()) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            textInputLayout.setVisibility(i10);
            R(textInputLayout, this.f29460r, true);
        }
    }

    private final void p0() {
        String str;
        le.i c02 = c0();
        String str2 = null;
        if (c02 != null) {
            str = c02.d(this.itemView.getContext());
        } else {
            str = null;
        }
        le.i c03 = c0();
        if (c03 != null) {
            str2 = c03.c();
        }
        String k10 = p1.k(str2);
        MfSelectionView mfSelectionView = this.f29454l;
        if (mfSelectionView != null) {
            mfSelectionView.b(str, k10);
        }
    }

    private final void q0() {
        int i10;
        String str;
        MfSelectionView mfSelectionView = this.f29455m;
        if (mfSelectionView != null) {
            if (f0()) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            mfSelectionView.setVisibility(i10);
            le.n0 d02 = d0();
            if (d02 != null) {
                str = d02.c();
            } else {
                str = null;
            }
            MfSelectionView.c(mfSelectionView, str, (String) null, 2, (Object) null);
        }
    }

    public boolean I() {
        if (e0()) {
            return false;
        }
        return super.I();
    }

    @NotNull
    public List<d1> O() {
        return q.e(this.f29462t);
    }

    @NotNull
    public List<PYRUserDataUpdateType> S() {
        return r.m(PYRUserDataUpdateType.PYRUPD_CountryOfBirth, PYRUserDataUpdateType.PYRUPD_RegionOfBirth, PYRUserDataUpdateType.PYRUPD_CityOfBirth);
    }

    public boolean T() {
        String str;
        String str2;
        String str3;
        String str4;
        le.i c02 = c0();
        if (c02 != null) {
            str = c02.d(this.itemView.getContext());
        } else {
            str = null;
        }
        if (!g0(str)) {
            MfErrorView mfErrorView = this.f29463u;
            if (mfErrorView != null) {
                mfErrorView.b(z2.r("TXTCLI_Please_select_your_Country_of__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
            return false;
        }
        if (f0()) {
            le.n0 d02 = d0();
            if (d02 != null) {
                str3 = d02.c();
            } else {
                str3 = null;
            }
            if (!g0(str3)) {
                MfErrorView mfErrorView2 = this.f29463u;
                if (mfErrorView2 != null) {
                    q c10 = q.f39874p0.c();
                    if (c10 instanceof m) {
                        str4 = z2.r("TXTCLI_Please_select_your_department__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                    } else if (c10 instanceof p) {
                        str4 = z2.r("TXTMOB_Please_select_your_province_of_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                    } else {
                        h.x("Missing error message for place of birth region", n0.b(b7.class).n(), (String) null, 4, (Object) null);
                        str4 = "";
                    }
                    mfErrorView2.b(str4);
                }
                return false;
            }
        }
        if (e0()) {
            le.g b02 = b0();
            if (b02 != null) {
                str2 = b02.a();
            } else {
                str2 = null;
            }
            if (!g0(str2)) {
                MfErrorView mfErrorView3 = this.f29463u;
                if (mfErrorView3 != null) {
                    mfErrorView3.b(z2.r("TXTWCL_Please_select_your_city_of_bir_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                }
                return false;
            }
        }
        if (!e0() && !i0.D(this, false, 1, (Object) null)) {
            return false;
        }
        m0();
        MfErrorView mfErrorView4 = this.f29463u;
        if (mfErrorView4 != null) {
            mfErrorView4.a();
        }
        return true;
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        k0();
        Z();
        a0();
        Y();
        X();
        h0();
    }

    @NotNull
    public String q() {
        return "sn.r2d.birth_place";
    }

    public void s(boolean z10) {
        super.s(z10);
        if (z10) {
            sd.a.h(q());
            sd.c.f28159a.C(q());
            h0();
            p0();
            q0();
            n0();
            o0();
            i2.l(this.f29459q);
        }
    }

    public void t() {
        m0();
        w.f40773a.v();
        super.t();
    }
}
