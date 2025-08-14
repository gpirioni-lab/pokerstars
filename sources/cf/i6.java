package cf;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.Fragment;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.b8;
import com.pokerstars.casinog.views.MfErrorView;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.l8;
import com.pokerstars.mf.z;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Translation;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.t;
import ld.k1;
import ld.m1;
import le.l0;
import org.jetbrains.annotations.NotNull;
import sd.d;
import sk.r;
import tf.q;
import we.h1;
import we.m0;
import we.v1;
import wf.d1;
import wf.g0;
import wf.x0;

public final class i6 extends i0 {
    @NotNull
    public static final a Z = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull
    public final String A;
    @NotNull
    private final wf.h B;
    /* access modifiers changed from: private */
    @NotNull
    public final d1 C;
    private final EditText D;
    private final LinearLayout E;
    private final TextView F;
    /* access modifiers changed from: private */
    public final SwitchCompat G;
    private final TextView H;
    private final RelativeLayout I;
    private final TextView K;
    private final TextView L;
    private final LinearLayoutCompat O;
    /* access modifiers changed from: private */
    public boolean P;
    private final MfErrorView Q;
    @NotNull
    private final String R;
    /* access modifiers changed from: private */
    @NotNull
    public String S;
    @NotNull
    private String T;
    /* access modifiers changed from: private */
    @NotNull
    public String X;
    /* access modifiers changed from: private */
    @NotNull
    public final o Y;

    /* renamed from: l  reason: collision with root package name */
    private final qe.d f29722l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final e1 f29723m = z.f31853c.q();
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final e1 f29724n;

    /* renamed from: o  reason: collision with root package name */
    private final TextInputLayout f29725o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public final TextInputEditText f29726p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final String f29727q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final wf.h f29728r;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public final d1 f29729s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public final TextInputLayout f29730t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public final TextInputEditText f29731u;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    public final String f29732v;
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final wf.h f29733w;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    public final d1 f29734x;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public final TextInputLayout f29735y;
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public final TextInputEditText f29736z;

    public static final class a {

        /* renamed from: cf.i6$a$a  reason: collision with other inner class name */
        private enum C0470a {
            Daily,
            Weekly,
            Monthly
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final void b(TextInputEditText textInputEditText, boolean z10, String str) {
            textInputEditText.setEnabled(!z10);
            if (z10) {
                str = "";
            }
            textInputEditText.setText(str);
        }
    }

    static final class b extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f29737l = new b();

        b() {
            super(0);
        }

        public final void invoke() {
            new ce.p().D0();
        }
    }

    static final class c extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ i6 f29738l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(i6 i6Var) {
            super(1);
            this.f29738l = i6Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            TextInputEditText a02 = this.f29738l.f29726p;
            if (a02 != null) {
                i6 i6Var = this.f29738l;
                if (!z10) {
                    boolean unused = i6Var.M0();
                }
                v1.f28794a.q(a02);
            }
        }
    }

    public static final class d extends h1 {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ i6 f29739d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(i6 i6Var, TextInputEditText textInputEditText, e eVar) {
            super(textInputEditText, eVar);
            this.f29739d = i6Var;
        }

        public void b(@NotNull String str) {
            this.f29739d.Y.a(a.C0470a.Daily);
        }
    }

    /* synthetic */ class e extends c0 {
        e(Object obj) {
            super(obj, i6.class, "currencyPrefix", "getCurrencyPrefix()Ljava/lang/String;", 0);
        }

        public Object get() {
            return ((i6) this.receiver).y0();
        }
    }

    static final class f extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ i6 f29740l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(i6 i6Var) {
            super(1);
            this.f29740l = i6Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            TextInputEditText b02 = this.f29740l.f29736z;
            if (b02 != null) {
                i6 i6Var = this.f29740l;
                if (!z10) {
                    boolean unused = i6Var.M0();
                }
                v1.f28794a.q(b02);
            }
        }
    }

    public static final class g extends h1 {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ i6 f29741d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(i6 i6Var, TextInputEditText textInputEditText, h hVar) {
            super(textInputEditText, hVar);
            this.f29741d = i6Var;
        }

        public void b(@NotNull String str) {
            TextInputLayout j02 = this.f29741d.f29735y;
            if (j02 != null) {
                i6 i6Var = this.f29741d;
                i6Var.R(j02, i6Var.A, true);
            }
            this.f29741d.Y.a(a.C0470a.Monthly);
        }
    }

    /* synthetic */ class h extends c0 {
        h(Object obj) {
            super(obj, i6.class, "currencyPrefix", "getCurrencyPrefix()Ljava/lang/String;", 0);
        }

        public Object get() {
            return ((i6) this.receiver).y0();
        }
    }

    static final class i extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ i6 f29742l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(i6 i6Var) {
            super(1);
            this.f29742l = i6Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            TextInputEditText c02 = this.f29742l.f29731u;
            if (c02 != null) {
                i6 i6Var = this.f29742l;
                if (!z10) {
                    boolean unused = i6Var.M0();
                }
                v1.f28794a.q(c02);
            }
        }
    }

    public static final class j extends h1 {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ i6 f29743d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(i6 i6Var, TextInputEditText textInputEditText, k kVar) {
            super(textInputEditText, kVar);
            this.f29743d = i6Var;
        }

        public void b(@NotNull String str) {
            TextInputLayout k02 = this.f29743d.f29730t;
            if (k02 != null) {
                i6 i6Var = this.f29743d;
                i6Var.R(k02, i6Var.f29732v, true);
            }
            this.f29743d.Y.a(a.C0470a.Weekly);
        }
    }

    /* synthetic */ class k extends c0 {
        k(Object obj) {
            super(obj, i6.class, "currencyPrefix", "getCurrencyPrefix()Ljava/lang/String;", 0);
        }

        public Object get() {
            return ((i6) this.receiver).y0();
        }
    }

    /* synthetic */ class l extends c0 {
        l(Object obj) {
            super(obj, i6.class, "currencyPrefix", "getCurrencyPrefix()Ljava/lang/String;", 0);
        }

        public Object get() {
            return ((i6) this.receiver).y0();
        }
    }

    /* synthetic */ class m extends c0 {
        m(Object obj) {
            super(obj, i6.class, "currencyPrefix", "getCurrencyPrefix()Ljava/lang/String;", 0);
        }

        public Object get() {
            return ((i6) this.receiver).y0();
        }
    }

    static final class n extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ i6 f29744l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        n(i6 i6Var) {
            super(0);
            this.f29744l = i6Var;
        }

        public final void invoke() {
            sd.c.f28159a.w("INVALID_LIMIT", this.f29744l.S, WebComponentsConstants.DEPOSIT, this.f29744l.X);
        }
    }

    public static final class o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i6 f29745a;

        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f29746a;

            /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            static {
                /*
                    cf.i6$a$a[] r0 = cf.i6.a.C0470a.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    cf.i6$a$a r1 = cf.i6.a.C0470a.Daily     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    cf.i6$a$a r1 = cf.i6.a.C0470a.Weekly     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    cf.i6$a$a r1 = cf.i6.a.C0470a.Monthly     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    f29746a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: cf.i6.o.a.<clinit>():void");
            }
        }

        o(i6 i6Var) {
            this.f29745a = i6Var;
        }

        public final void a(@NotNull a.C0470a aVar) {
            d1 d1Var;
            l0 w10;
            l0 w11;
            l0 w12;
            int[] iArr = a.f29746a;
            int i10 = iArr[aVar.ordinal()];
            if (i10 == 1) {
                d1Var = this.f29745a.f29729s;
            } else if (i10 == 2) {
                d1Var = this.f29745a.f29734x;
            } else if (i10 == 3) {
                d1Var = this.f29745a.C;
            } else {
                throw new r();
            }
            if (d1Var.a() != null) {
                i6 i6Var = this.f29745a;
                String r10 = d1Var.r();
                SwitchCompat f02 = i6Var.G;
                boolean z10 = false;
                if (f02 != null && !f02.isChecked()) {
                    z10 = true;
                }
                if (z10) {
                    if (i6Var.P) {
                        int i11 = iArr[aVar.ordinal()];
                        if (i11 == 1) {
                            l0 w13 = i6Var.w();
                            if (w13 != null) {
                                w13.D0(r10);
                            }
                        } else if (i11 == 2) {
                            l0 w14 = i6Var.w();
                            if (w14 != null) {
                                w14.F0(r10);
                            }
                        } else if (i11 == 3 && (w12 = i6Var.w()) != null) {
                            w12.E0(r10);
                        }
                    } else {
                        int i12 = iArr[aVar.ordinal()];
                        if (i12 == 1) {
                            l0 w15 = i6Var.w();
                            if (w15 != null) {
                                w15.x0(r10);
                            }
                        } else if (i12 == 2) {
                            l0 w16 = i6Var.w();
                            if (w16 != null) {
                                w16.B0(r10);
                            }
                        } else if (i12 == 3 && (w11 = i6Var.w()) != null) {
                            w11.z0(r10);
                        }
                    }
                }
                long o02 = i6Var.D0(r10);
                int i13 = iArr[aVar.ordinal()];
                if (i13 == 1) {
                    l0 w17 = i6Var.w();
                    if (w17 != null) {
                        w17.y0(o02);
                    }
                } else if (i13 == 2) {
                    l0 w18 = i6Var.w();
                    if (w18 != null) {
                        w18.C0(o02);
                    }
                } else if (i13 == 3 && (w10 = i6Var.w()) != null) {
                    w10.A0(o02);
                }
            }
        }
    }

    /* synthetic */ class p extends c0 {
        p(Object obj) {
            super(obj, i6.class, "currencyPrefix", "getCurrencyPrefix()Ljava/lang/String;", 0);
        }

        public Object get() {
            return ((i6) this.receiver).y0();
        }
    }

    public i6(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        qe.c cVar;
        qe.c cVar2;
        wf.z zVar = wf.z.f40782a;
        qe.d f10 = zVar.f();
        this.f29722l = f10;
        this.f29724n = zVar.i();
        TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(m1.tilDaily);
        this.f29725o = textInputLayout;
        TextInputEditText textInputEditText = (TextInputEditText) view.findViewById(m1.etDaily);
        this.f29726p = textInputEditText;
        String r10 = z2.r("TXTCLI_24_hours", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.f29727q = r10;
        qe.c cVar3 = null;
        if (f10 != null) {
            cVar = f10.a();
        } else {
            cVar = null;
        }
        wf.h hVar = new wf.h(cVar, new l(this));
        this.f29728r = hVar;
        this.f29729s = new d1(textInputEditText, textInputLayout, r10, hVar, (x0) null, 16, (DefaultConstructorMarker) null);
        TextInputLayout textInputLayout2 = (TextInputLayout) view.findViewById(m1.tilWeekly);
        this.f29730t = textInputLayout2;
        TextInputEditText textInputEditText2 = (TextInputEditText) view.findViewById(m1.etWeekly);
        this.f29731u = textInputEditText2;
        String r11 = z2.r("TXTCLI_7_days", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.f29732v = r11;
        if (f10 != null) {
            cVar2 = f10.e();
        } else {
            cVar2 = null;
        }
        wf.h hVar2 = new wf.h(cVar2, new p(this));
        this.f29733w = hVar2;
        this.f29734x = new d1(textInputEditText2, textInputLayout2, r11, hVar2, (x0) null, 16, (DefaultConstructorMarker) null);
        TextInputLayout textInputLayout3 = (TextInputLayout) view.findViewById(m1.tilMonthly);
        this.f29735y = textInputLayout3;
        TextInputEditText textInputEditText3 = (TextInputEditText) view.findViewById(m1.etMonthly);
        this.f29736z = textInputEditText3;
        String r12 = z2.r("TXTCLI_30_days", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.A = r12;
        wf.h hVar3 = new wf.h(f10 != null ? f10.b() : cVar3, new m(this));
        this.B = hVar3;
        this.C = new d1(textInputEditText3, textInputLayout3, r12, hVar3, (x0) null, 16, (DefaultConstructorMarker) null);
        this.D = (EditText) view.findViewById(m1.etFocus);
        this.E = (LinearLayout) view.findViewById(m1.llSwitchContainer);
        this.F = (TextView) view.findViewById(m1.tvSwitchLabel);
        this.G = (SwitchCompat) view.findViewById(m1.scNoLimits);
        this.H = (TextView) view.findViewById(m1.tvUserCurrency);
        this.I = (RelativeLayout) view.findViewById(m1.rlDescription);
        this.K = (TextView) view.findViewById(m1.tvDetails);
        this.L = (TextView) view.findViewById(m1.tvDefaultCurrency);
        this.O = (LinearLayoutCompat) view.findViewById(m1.llCurrencyToggleContainer);
        this.Q = (MfErrorView) view.findViewById(m1.errorView);
        this.R = z2.r("TXTMOB_Deposit_limits_can_help_you_ma_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.S = "";
        this.T = "";
        this.X = "";
        this.Y = new o(this);
    }

    private final String A0(String str, long j10) {
        switch (str.hashCode()) {
            case -1978976242:
                if (str.equals("TXTMOB_Your_24_hours_limit_cannot_exc_ELL")) {
                    return "Your 24 hours limit cannot exceed " + (((double) j10) / 100.0d);
                }
                break;
            case -1759700176:
                if (str.equals("TXTMOB_Your_30_days_limit_cannot_exce_ELL")) {
                    return "Your 30 days limit cannot exceed " + (((double) j10) / 100.0d);
                }
                break;
            case -894167942:
                if (str.equals("TXTMOB_Your_24_hours_limit_cannot_be__ELL")) {
                    return "Your 24 hours limit cannot be less than " + (((double) j10) / 100.0d);
                }
                break;
            case -96792058:
                if (str.equals("TXTMOB_Your_7_days_limit_cannot_be_le_ELL")) {
                    return "Your 7 days limit cannot be less than " + (((double) j10) / 100.0d);
                }
                break;
            case -92641748:
                if (str.equals("TXTMOB_Your_7_days_limit_must_be_less_ELL")) {
                    return "Your 7 days limit must be less than or equal to " + (((double) j10) / 100.0d);
                }
                break;
            case 249747193:
                if (str.equals("TXTMOB_Your_24_hours_limit_must_be_le_ELL")) {
                    return "Your 24 hours limit must be less than or equal to " + (((double) j10) / 100.0d);
                }
                break;
            case 879080513:
                if (str.equals("TXTMOB_Your_7_days_limit_cannot_excee_ELL")) {
                    return "Your 7 days limit cannot exceed " + (((double) j10) / 100.0d);
                }
                break;
            case 1811050699:
                if (str.equals("TXTMOB_Your_30_days_limit_cannot_be_l_ELL")) {
                    return "Your 30 days limit cannot be less than " + (((double) j10) / 100.0d);
                }
                break;
        }
        return "";
    }

    private final boolean B0(String str) {
        String str2;
        boolean z10;
        qe.d dVar = this.f29722l;
        if (dVar != null) {
            str2 = dVar.d();
        } else {
            str2 = null;
        }
        if (str2 == null || !s.W(str2, str, false, 2, (Object) null)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10 || Intrinsics.a(str2, "all")) {
            return true;
        }
        return false;
    }

    private final boolean C0() {
        l0 w10 = w();
        if (w10 != null) {
            return w10.N();
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final long D0(String str) {
        Long l10;
        BigDecimal k10 = p.k(str);
        if (k10 != null) {
            l10 = Long.valueOf(g0.f40636a.k(k10));
        } else {
            l10 = null;
        }
        if (this.P && l10 != null) {
            Long e10 = f1.f31151a.e(l10.longValue(), this.f29723m, this.f29724n);
            if (e10 != null) {
                return e10.longValue();
            }
            return -1;
        } else if (l10 != null) {
            return l10.longValue();
        } else {
            return -1;
        }
    }

    private final void E0(qe.c cVar, TextInputLayout textInputLayout, TextInputEditText textInputEditText) {
        long j10;
        if (cVar.e()) {
            SwitchCompat switchCompat = this.G;
            if (switchCompat != null) {
                switchCompat.setEnabled(false);
            }
            e1 a10 = e1.Companion.a(cVar.b());
            if (a10 == z0()) {
                j10 = cVar.a();
            } else {
                Long e10 = f1.f31151a.e(cVar.a(), a10, z0());
                if (e10 != null) {
                    j10 = e10.longValue();
                } else {
                    j10 = -1;
                }
            }
            v1.i(v1.f28794a, f1.l(j10, z0(), 2, 0, (q) null, false, 56, (Object) null), textInputLayout, textInputEditText, (Function0) null, 8, (Object) null);
            return;
        }
    }

    private final void F0() {
        int i10;
        int i11;
        int i12;
        qe.d dVar = this.f29722l;
        if (dVar != null) {
            TextInputLayout textInputLayout = this.f29725o;
            int i13 = 0;
            if (textInputLayout != null) {
                if (dVar.a().f()) {
                    i12 = 0;
                } else {
                    i12 = 8;
                }
                textInputLayout.setVisibility(i12);
            }
            TextInputLayout textInputLayout2 = this.f29730t;
            if (textInputLayout2 != null) {
                if (dVar.e().f()) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                textInputLayout2.setVisibility(i11);
            }
            TextInputLayout textInputLayout3 = this.f29735y;
            if (textInputLayout3 != null) {
                if (dVar.b().f()) {
                    i10 = 0;
                } else {
                    i10 = 8;
                }
                textInputLayout3.setVisibility(i10);
            }
            LinearLayout linearLayout = this.E;
            if (linearLayout != null) {
                if (!dVar.c()) {
                    i13 = 8;
                }
                linearLayout.setVisibility(i13);
            }
            M0();
            if (!(this.f29725o == null || this.f29726p == null)) {
                E0(dVar.a(), this.f29725o, this.f29726p);
            }
            if (!(this.f29730t == null || this.f29731u == null)) {
                E0(dVar.e(), this.f29730t, this.f29731u);
            }
            if (this.f29735y != null && this.f29736z != null) {
                E0(dVar.b(), this.f29735y, this.f29736z);
            }
        }
    }

    private final void G0() {
        String translate = Translation.translate("TXTCLI_Deposit_Limits");
        String r10 = z2.r("TXTMOB_You_havenXt_set_any_deposit_li_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Yes", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), mpsrvConstants.PYRBEButtonNameYes, new h6(this)));
        arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_No", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), mpsrvConstants.PYRBEButtonNameNo, (Runnable) null));
        g3.K(b8.K0(new b8(), translate, r10, true, arrayList, Boolean.FALSE, 0, 32, (Object) null), (Fragment) null, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
    }

    /* access modifiers changed from: private */
    public static final void H0(i6 i6Var) {
        ge.m z10 = i6Var.z();
        if (z10 != null) {
            z10.d();
        }
    }

    private final void I0() {
        String str;
        l0 w10;
        l0 w11;
        String str2;
        l0 w12;
        l0 w13;
        String str3;
        l0 w14;
        l0 w15;
        int i10;
        int i11;
        TextView textView = this.H;
        if (textView != null) {
            Context context = textView.getContext();
            if (this.P) {
                i11 = k1.deposit_active_switch_frame;
            } else {
                i11 = k1.deposit_inactive_switch_frame;
            }
            textView.setBackground(androidx.core.content.a.getDrawable(context, i11));
        }
        TextView textView2 = this.L;
        if (textView2 != null) {
            Context context2 = textView2.getContext();
            if (!this.P) {
                i10 = k1.deposit_active_switch_frame;
            } else {
                i10 = k1.deposit_inactive_switch_frame;
            }
            textView2.setBackground(androidx.core.content.a.getDrawable(context2, i10));
        }
        TextInputEditText textInputEditText = this.f29726p;
        String str4 = "";
        if (textInputEditText != null) {
            if (!this.P ? (w14 = w()) == null || (str3 = w14.q()) == null : (w15 = w()) == null || (str3 = w15.w()) == null) {
                str3 = str4;
            }
            textInputEditText.setText(str3);
        }
        TextInputEditText textInputEditText2 = this.f29731u;
        if (textInputEditText2 != null) {
            if (!this.P ? (w12 = w()) == null || (str2 = w12.u()) == null : (w13 = w()) == null || (str2 = w13.y()) == null) {
                str2 = str4;
            }
            textInputEditText2.setText(str2);
        }
        TextInputEditText textInputEditText3 = this.f29736z;
        if (textInputEditText3 != null) {
            if (!this.P ? !((w10 = w()) == null || (str = w10.s()) == null) : !((w11 = w()) == null || (str = w11.x()) == null)) {
                str4 = str;
            }
            textInputEditText3.setText(str4);
        }
        F0();
        EditText editText = this.D;
        if (editText != null) {
            editText.requestFocus();
        }
    }

    private final void J0() {
        boolean z10;
        String str;
        l0 w10;
        l0 w11;
        String str2;
        l0 w12;
        l0 w13;
        String str3;
        l0 w14;
        l0 w15;
        l0 w16 = w();
        if (w16 != null) {
            z10 = w16.N();
        } else {
            z10 = false;
        }
        TextInputEditText textInputEditText = this.f29726p;
        String str4 = "";
        if (textInputEditText != null) {
            a aVar = Z;
            if (!this.P ? (w14 = w()) == null || (str3 = w14.q()) == null : (w15 = w()) == null || (str3 = w15.w()) == null) {
                str3 = str4;
            }
            aVar.b(textInputEditText, z10, str3);
        }
        TextInputEditText textInputEditText2 = this.f29731u;
        if (textInputEditText2 != null) {
            a aVar2 = Z;
            if (!this.P ? (w12 = w()) == null || (str2 = w12.u()) == null : (w13 = w()) == null || (str2 = w13.y()) == null) {
                str2 = str4;
            }
            aVar2.b(textInputEditText2, z10, str2);
        }
        TextInputEditText textInputEditText3 = this.f29736z;
        if (textInputEditText3 != null) {
            a aVar3 = Z;
            if (!this.P ? !((w10 = w()) == null || (str = w10.s()) == null) : !((w11 = w()) == null || (str = w11.x()) == null)) {
                str4 = str;
            }
            aVar3.b(textInputEditText3, z10, str4);
        }
        if (z10) {
            MfErrorView mfErrorView = this.Q;
            if (mfErrorView != null) {
                mfErrorView.a();
                return;
            }
            return;
        }
        I();
        M0();
    }

    private final void K0() {
        if ((!r.E(this.S)) && (!r.E(this.X)) && !Intrinsics.a(this.T, this.S)) {
            this.T = this.S;
            P(new n(this));
        }
    }

    private final boolean L0(long j10, qe.c cVar) {
        boolean z10;
        Long l10;
        if (cVar == null || !cVar.f()) {
            z10 = false;
        } else {
            z10 = true;
        }
        Long l11 = null;
        if (cVar != null) {
            l10 = Long.valueOf(cVar.d());
        } else {
            l10 = null;
        }
        if (cVar != null) {
            l11 = Long.valueOf(cVar.c());
        }
        if (!z10 || l10 == null || l11 == null || j10 < l10.longValue() || j10 > l11.longValue()) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x0247  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x02e5  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x02ea  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x014f  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0154  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0242  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean M0() {
        /*
            r24 = this;
            r0 = r24
            com.google.android.material.textfield.TextInputLayout r1 = r0.f29725o
            r2 = 1
            if (r1 == 0) goto L_0x000c
            java.lang.String r3 = r0.f29727q
            r0.R(r1, r3, r2)
        L_0x000c:
            com.google.android.material.textfield.TextInputLayout r1 = r0.f29730t
            if (r1 == 0) goto L_0x0015
            java.lang.String r3 = r0.f29732v
            r0.R(r1, r3, r2)
        L_0x0015:
            com.google.android.material.textfield.TextInputLayout r1 = r0.f29735y
            if (r1 == 0) goto L_0x001e
            java.lang.String r3 = r0.A
            r0.R(r1, r3, r2)
        L_0x001e:
            qe.d r1 = r0.f29722l
            r3 = 0
            r4 = -1
            r6 = 0
            if (r1 == 0) goto L_0x0161
            qe.c r1 = r1.a()
            if (r1 == 0) goto L_0x0161
            le.l0 r7 = r24.w()
            if (r7 == 0) goto L_0x0037
            long r7 = r7.v()
            goto L_0x0047
        L_0x0037:
            qe.d r7 = r0.f29722l
            if (r7 == 0) goto L_0x0046
            qe.c r7 = r7.e()
            if (r7 == 0) goto L_0x0046
            long r7 = r7.c()
            goto L_0x0047
        L_0x0046:
            r7 = r4
        L_0x0047:
            le.l0 r9 = r24.w()
            if (r9 == 0) goto L_0x0052
            long r9 = r9.r()
            goto L_0x0053
        L_0x0052:
            r9 = r4
        L_0x0053:
            le.l0 r11 = r24.w()
            if (r11 == 0) goto L_0x005e
            long r11 = r11.t()
            goto L_0x006e
        L_0x005e:
            qe.d r11 = r0.f29722l
            if (r11 == 0) goto L_0x006d
            qe.c r11 = r11.b()
            if (r11 == 0) goto L_0x006d
            long r11 = r11.c()
            goto L_0x006e
        L_0x006d:
            r11 = r4
        L_0x006e:
            long r13 = r1.d()
            java.lang.String r15 = "24Hours"
            int r16 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r16 >= 0) goto L_0x00ae
            int r13 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r13 == 0) goto L_0x00ae
            long r7 = r1.d()
            com.pokerstars.mf.e1 r9 = r24.z0()
            java.lang.String r9 = r9.getCode()
            java.lang.String r17 = r0.x0(r7, r9)
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 60
            r23 = 0
            java.lang.String r16 = "TXTMOB_Your_24_hours_limit_cannot_be__ELL"
            java.lang.String r7 = com.pokerstars.mf.z2.r(r16, r17, r18, r19, r20, r21, r22, r23)
            long r8 = r1.d()
            java.lang.String r1 = "TXTMOB_Your_24_hours_limit_cannot_be__ELL"
            java.lang.String r1 = r0.A0(r1, r8)
            r0.w0(r1, r15)
        L_0x00ab:
            r1 = 0
            goto L_0x0148
        L_0x00ae:
            java.lang.String r13 = "TXTMOB_Your_24_hours_limit_must_be_le_ELL"
            int r14 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r14 <= 0) goto L_0x00df
            int r14 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r14 == 0) goto L_0x00df
            com.pokerstars.mf.e1 r1 = r24.z0()
            java.lang.String r1 = r1.getCode()
            java.lang.String r17 = r0.x0(r7, r1)
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 60
            r23 = 0
            java.lang.String r16 = "TXTMOB_Your_24_hours_limit_must_be_le_ELL"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r16, r17, r18, r19, r20, r21, r22, r23)
            java.lang.String r7 = r0.A0(r13, r7)
            r0.w0(r7, r15)
            r7 = r1
            goto L_0x00ab
        L_0x00df:
            int r7 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r7 <= 0) goto L_0x010d
            int r7 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r7 == 0) goto L_0x010d
            com.pokerstars.mf.e1 r1 = r24.z0()
            java.lang.String r1 = r1.getCode()
            java.lang.String r17 = r0.x0(r11, r1)
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 60
            r23 = 0
            java.lang.String r16 = "TXTMOB_Your_24_hours_limit_must_be_le_ELL"
            java.lang.String r7 = com.pokerstars.mf.z2.r(r16, r17, r18, r19, r20, r21, r22, r23)
            java.lang.String r1 = r0.A0(r13, r11)
            r0.w0(r1, r15)
            goto L_0x00ab
        L_0x010d:
            long r7 = r1.c()
            int r11 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r11 <= 0) goto L_0x0146
            long r7 = r1.c()
            com.pokerstars.mf.e1 r9 = r24.z0()
            java.lang.String r9 = r9.getCode()
            java.lang.String r17 = r0.x0(r7, r9)
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 60
            r23 = 0
            java.lang.String r16 = "TXTMOB_Your_24_hours_limit_cannot_exc_ELL"
            java.lang.String r7 = com.pokerstars.mf.z2.r(r16, r17, r18, r19, r20, r21, r22, r23)
            long r8 = r1.c()
            java.lang.String r1 = "TXTMOB_Your_24_hours_limit_cannot_exc_ELL"
            java.lang.String r1 = r0.A0(r1, r8)
            r0.w0(r1, r15)
            goto L_0x00ab
        L_0x0146:
            r7 = r3
            r1 = 1
        L_0x0148:
            r0.Q(r1)
            com.pokerstars.casinog.views.MfErrorView r8 = r0.Q
            if (r8 == 0) goto L_0x0152
            r8.b(r7)
        L_0x0152:
            if (r1 != 0) goto L_0x0161
            com.google.android.material.textfield.TextInputLayout r1 = r0.f29725o
            if (r1 == 0) goto L_0x015d
            java.lang.String r2 = r0.f29727q
            r0.R(r1, r2, r6)
        L_0x015d:
            r24.K0()
            return r6
        L_0x0161:
            qe.d r1 = r0.f29722l
            if (r1 == 0) goto L_0x0254
            qe.c r1 = r1.e()
            if (r1 == 0) goto L_0x0254
            le.l0 r7 = r24.w()
            if (r7 == 0) goto L_0x0176
            long r7 = r7.v()
            goto L_0x0177
        L_0x0176:
            r7 = r4
        L_0x0177:
            le.l0 r9 = r24.w()
            if (r9 == 0) goto L_0x0182
            long r9 = r9.t()
            goto L_0x0192
        L_0x0182:
            qe.d r9 = r0.f29722l
            if (r9 == 0) goto L_0x0191
            qe.c r9 = r9.b()
            if (r9 == 0) goto L_0x0191
            long r9 = r9.c()
            goto L_0x0192
        L_0x0191:
            r9 = r4
        L_0x0192:
            long r11 = r1.d()
            java.lang.String r13 = "7Day"
            int r14 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r14 >= 0) goto L_0x01d1
            int r11 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r11 == 0) goto L_0x01d1
            long r7 = r1.d()
            com.pokerstars.mf.e1 r9 = r24.z0()
            java.lang.String r9 = r9.getCode()
            java.lang.String r15 = r0.x0(r7, r9)
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 60
            r21 = 0
            java.lang.String r14 = "TXTMOB_Your_7_days_limit_cannot_be_le_ELL"
            java.lang.String r7 = com.pokerstars.mf.z2.r(r14, r15, r16, r17, r18, r19, r20, r21)
            long r8 = r1.d()
            java.lang.String r1 = "TXTMOB_Your_7_days_limit_cannot_be_le_ELL"
            java.lang.String r1 = r0.A0(r1, r8)
            r0.w0(r1, r13)
        L_0x01cf:
            r1 = 0
            goto L_0x023b
        L_0x01d1:
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 <= 0) goto L_0x0201
            int r11 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r11 == 0) goto L_0x0201
            com.pokerstars.mf.e1 r1 = r24.z0()
            java.lang.String r1 = r1.getCode()
            java.lang.String r15 = r0.x0(r9, r1)
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 60
            r21 = 0
            java.lang.String r14 = "TXTMOB_Your_7_days_limit_must_be_less_ELL"
            java.lang.String r7 = com.pokerstars.mf.z2.r(r14, r15, r16, r17, r18, r19, r20, r21)
            java.lang.String r1 = "TXTMOB_Your_7_days_limit_must_be_less_ELL"
            java.lang.String r1 = r0.A0(r1, r9)
            r0.w0(r1, r13)
            goto L_0x01cf
        L_0x0201:
            long r9 = r1.c()
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 <= 0) goto L_0x0239
            long r7 = r1.c()
            com.pokerstars.mf.e1 r9 = r24.z0()
            java.lang.String r9 = r9.getCode()
            java.lang.String r15 = r0.x0(r7, r9)
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 60
            r21 = 0
            java.lang.String r14 = "TXTMOB_Your_7_days_limit_cannot_excee_ELL"
            java.lang.String r7 = com.pokerstars.mf.z2.r(r14, r15, r16, r17, r18, r19, r20, r21)
            long r8 = r1.c()
            java.lang.String r1 = "TXTMOB_Your_7_days_limit_cannot_excee_ELL"
            java.lang.String r1 = r0.A0(r1, r8)
            r0.w0(r1, r13)
            goto L_0x01cf
        L_0x0239:
            r7 = r3
            r1 = 1
        L_0x023b:
            r0.Q(r1)
            com.pokerstars.casinog.views.MfErrorView r8 = r0.Q
            if (r8 == 0) goto L_0x0245
            r8.b(r7)
        L_0x0245:
            if (r1 != 0) goto L_0x0254
            com.google.android.material.textfield.TextInputLayout r1 = r0.f29730t
            if (r1 == 0) goto L_0x0250
            java.lang.String r2 = r0.f29732v
            r0.R(r1, r2, r6)
        L_0x0250:
            r24.K0()
            return r6
        L_0x0254:
            qe.d r1 = r0.f29722l
            if (r1 == 0) goto L_0x02f7
            qe.c r1 = r1.b()
            if (r1 == 0) goto L_0x02f7
            le.l0 r7 = r24.w()
            if (r7 == 0) goto L_0x0269
            long r7 = r7.t()
            goto L_0x026a
        L_0x0269:
            r7 = r4
        L_0x026a:
            long r9 = r1.d()
            java.lang.String r11 = "30Day"
            int r12 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r12 >= 0) goto L_0x02a6
            int r9 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r9 == 0) goto L_0x02a6
            long r3 = r1.d()
            com.pokerstars.mf.e1 r5 = r24.z0()
            java.lang.String r5 = r5.getCode()
            java.lang.String r13 = r0.x0(r3, r5)
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 60
            r19 = 0
            java.lang.String r12 = "TXTMOB_Your_30_days_limit_cannot_be_l_ELL"
            java.lang.String r3 = com.pokerstars.mf.z2.r(r12, r13, r14, r15, r16, r17, r18, r19)
            long r4 = r1.d()
            java.lang.String r1 = "TXTMOB_Your_30_days_limit_cannot_be_l_ELL"
            java.lang.String r1 = r0.A0(r1, r4)
            r0.w0(r1, r11)
            goto L_0x02db
        L_0x02a6:
            long r4 = r1.c()
            int r9 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r9 <= 0) goto L_0x02dd
            long r3 = r1.c()
            com.pokerstars.mf.e1 r5 = r24.z0()
            java.lang.String r5 = r5.getCode()
            java.lang.String r13 = r0.x0(r3, r5)
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 60
            r19 = 0
            java.lang.String r12 = "TXTMOB_Your_30_days_limit_cannot_exce_ELL"
            java.lang.String r3 = com.pokerstars.mf.z2.r(r12, r13, r14, r15, r16, r17, r18, r19)
            long r4 = r1.c()
            java.lang.String r1 = "TXTMOB_Your_30_days_limit_cannot_exce_ELL"
            java.lang.String r1 = r0.A0(r1, r4)
            r0.w0(r1, r11)
        L_0x02db:
            r1 = 0
            goto L_0x02de
        L_0x02dd:
            r1 = 1
        L_0x02de:
            r0.Q(r1)
            com.pokerstars.casinog.views.MfErrorView r4 = r0.Q
            if (r4 == 0) goto L_0x02e8
            r4.b(r3)
        L_0x02e8:
            if (r1 != 0) goto L_0x02f7
            com.google.android.material.textfield.TextInputLayout r1 = r0.f29735y
            if (r1 == 0) goto L_0x02f3
            java.lang.String r2 = r0.A
            r0.R(r1, r2, r6)
        L_0x02f3:
            r24.K0()
            return r6
        L_0x02f7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.i6.M0():boolean");
    }

    private final void N0(String str, long j10, TextInputLayout textInputLayout, String str2, String str3, boolean z10) {
        if (B0(str) && j10 == -1) {
            R(textInputLayout, str2, false);
            Q(true);
            MfErrorView mfErrorView = this.Q;
            if (mfErrorView != null) {
                mfErrorView.b(str3);
            }
        } else if (B0(str) || j10 != -1) {
            R(textInputLayout, str2, z10);
            Q(z10);
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x01d5, code lost:
        r1.add(java.lang.Boolean.valueOf(r2));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean O0() {
        /*
            r30 = this;
            r8 = r30
            le.l0 r0 = r30.w()
            r9 = -1
            if (r0 == 0) goto L_0x0010
            long r0 = r0.r()
            r11 = r0
            goto L_0x0011
        L_0x0010:
            r11 = r9
        L_0x0011:
            le.l0 r0 = r30.w()
            if (r0 == 0) goto L_0x001d
            long r0 = r0.v()
            r13 = r0
            goto L_0x001e
        L_0x001d:
            r13 = r9
        L_0x001e:
            le.l0 r0 = r30.w()
            if (r0 == 0) goto L_0x002a
            long r0 = r0.t()
            r6 = r0
            goto L_0x002b
        L_0x002a:
            r6 = r9
        L_0x002b:
            qe.d r0 = r8.f29722l
            r15 = 1
            r16 = 0
            if (r0 == 0) goto L_0x003a
            boolean r0 = r0.c()
            if (r0 != r15) goto L_0x003a
            r0 = 1
            goto L_0x003b
        L_0x003a:
            r0 = 0
        L_0x003b:
            if (r0 == 0) goto L_0x0053
            boolean r0 = r30.C0()
            if (r0 != 0) goto L_0x0053
            int r0 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0053
            int r0 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0053
            int r0 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0053
            r30.G0()
            return r16
        L_0x0053:
            qe.d r0 = r8.f29722l
            r17 = 0
            if (r0 == 0) goto L_0x005e
            qe.c r0 = r0.a()
            goto L_0x0060
        L_0x005e:
            r0 = r17
        L_0x0060:
            boolean r18 = r8.L0(r11, r0)
            com.google.android.material.textfield.TextInputLayout r4 = r8.f29725o
            if (r4 == 0) goto L_0x008c
            java.lang.String r5 = r8.f29727q
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 62
            r26 = 0
            java.lang.String r19 = "TXTMOB_Daily_limit_is_requiredX"
            java.lang.String r19 = com.pokerstars.mf.z2.r(r19, r20, r21, r22, r23, r24, r25, r26)
            java.lang.String r1 = "daily"
            r0 = r30
            r2 = r11
            r9 = r6
            r6 = r19
            r7 = r18
            r0.N0(r1, r2, r4, r5, r6, r7)
            goto L_0x008d
        L_0x008c:
            r9 = r6
        L_0x008d:
            java.lang.String r0 = "Daily limit is required."
            java.lang.String r1 = "24Hours"
            r8.w0(r0, r1)
            qe.d r0 = r8.f29722l
            if (r0 == 0) goto L_0x009d
            qe.c r0 = r0.e()
            goto L_0x009f
        L_0x009d:
            r0 = r17
        L_0x009f:
            boolean r0 = r8.L0(r13, r0)
            if (r0 == 0) goto L_0x00ae
            if (r18 == 0) goto L_0x00ab
            int r0 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r0 < 0) goto L_0x00ae
        L_0x00ab:
            r19 = 1
            goto L_0x00b0
        L_0x00ae:
            r19 = 0
        L_0x00b0:
            com.google.android.material.textfield.TextInputLayout r4 = r8.f29730t
            if (r4 == 0) goto L_0x00d4
            java.lang.String r5 = r8.f29732v
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 62
            r29 = 0
            java.lang.String r22 = "TXTMOB_Weekly_limit_is_requiredX"
            java.lang.String r6 = com.pokerstars.mf.z2.r(r22, r23, r24, r25, r26, r27, r28, r29)
            java.lang.String r1 = "weekly"
            r0 = r30
            r2 = r13
            r7 = r19
            r0.N0(r1, r2, r4, r5, r6, r7)
        L_0x00d4:
            java.lang.String r0 = "Weekly limit is required."
            java.lang.String r1 = "7Day"
            r8.w0(r0, r1)
            qe.d r0 = r8.f29722l
            if (r0 == 0) goto L_0x00e3
            qe.c r17 = r0.b()
        L_0x00e3:
            r0 = r17
            boolean r0 = r8.L0(r9, r0)
            if (r0 == 0) goto L_0x010b
            if (r18 == 0) goto L_0x00f8
            if (r19 == 0) goto L_0x00f8
            int r0 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r0 < 0) goto L_0x00ff
            int r0 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r0 < 0) goto L_0x00ff
            goto L_0x0107
        L_0x00f8:
            if (r18 == 0) goto L_0x0101
            int r0 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r0 < 0) goto L_0x00ff
            goto L_0x0107
        L_0x00ff:
            r0 = 0
            goto L_0x0108
        L_0x0101:
            if (r19 == 0) goto L_0x0107
            int r0 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r0 < 0) goto L_0x00ff
        L_0x0107:
            r0 = 1
        L_0x0108:
            r17 = r0
            goto L_0x010d
        L_0x010b:
            r17 = 0
        L_0x010d:
            com.google.android.material.textfield.TextInputLayout r4 = r8.f29735y
            if (r4 == 0) goto L_0x0131
            java.lang.String r5 = r8.A
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 62
            r29 = 0
            java.lang.String r22 = "TXTMOB_Monthly_limit_is_requiredX"
            java.lang.String r6 = com.pokerstars.mf.z2.r(r22, r23, r24, r25, r26, r27, r28, r29)
            java.lang.String r1 = "monthly"
            r0 = r30
            r2 = r9
            r7 = r17
            r0.N0(r1, r2, r4, r5, r6, r7)
        L_0x0131:
            java.lang.String r0 = "Monthly limit is required."
            java.lang.String r1 = "30Day"
            r8.w0(r0, r1)
            qe.d r0 = r8.f29722l
            if (r0 == 0) goto L_0x01fb
            java.lang.String r1 = r0.d()
            if (r1 == 0) goto L_0x01fb
            char[] r2 = new char[r15]
            r0 = 124(0x7c, float:1.74E-43)
            r2[r16] = r0
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            java.util.List r0 = kotlin.text.s.N0(r1, r2, r3, r4, r5, r6)
            if (r0 == 0) goto L_0x01fb
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.s.u(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L_0x0161:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x01dd
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            int r3 = r2.hashCode()
            switch(r3) {
                case -791707519: goto L_0x01c6;
                case 96673: goto L_0x01b2;
                case 3387192: goto L_0x0192;
                case 95346201: goto L_0x0184;
                case 1236635661: goto L_0x0178;
                default: goto L_0x0174;
            }
        L_0x0174:
            r3 = -1
            goto L_0x01d4
        L_0x0178:
            java.lang.String r3 = "monthly"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0181
            goto L_0x0174
        L_0x0181:
            r2 = r17
            goto L_0x018f
        L_0x0184:
            java.lang.String r3 = "daily"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x018d
            goto L_0x0174
        L_0x018d:
            r2 = r18
        L_0x018f:
            r3 = -1
            goto L_0x01d5
        L_0x0192:
            java.lang.String r3 = "none"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x019b
            goto L_0x0174
        L_0x019b:
            r3 = -1
            int r2 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r2 == 0) goto L_0x01a4
            if (r18 != 0) goto L_0x01a4
            return r16
        L_0x01a4:
            int r2 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r2 == 0) goto L_0x01ab
            if (r19 != 0) goto L_0x01ab
            return r16
        L_0x01ab:
            int r2 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r2 == 0) goto L_0x01d4
            if (r17 != 0) goto L_0x01d4
            return r16
        L_0x01b2:
            r3 = -1
            java.lang.String r5 = "all"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x01bd
            goto L_0x01d4
        L_0x01bd:
            if (r18 == 0) goto L_0x01c4
            if (r19 == 0) goto L_0x01c4
            if (r17 == 0) goto L_0x01c4
            goto L_0x01d4
        L_0x01c4:
            r2 = 0
            goto L_0x01d5
        L_0x01c6:
            r3 = -1
            java.lang.String r5 = "weekly"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x01d1
            goto L_0x01d4
        L_0x01d1:
            r2 = r19
            goto L_0x01d5
        L_0x01d4:
            r2 = 1
        L_0x01d5:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.add(r2)
            goto L_0x0161
        L_0x01dd:
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L_0x01e4
            goto L_0x01fb
        L_0x01e4:
            java.util.Iterator r0 = r1.iterator()
        L_0x01e8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x01fb
            java.lang.Object r1 = r0.next()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L_0x01e8
            r15 = 0
        L_0x01fb:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.i6.O0():boolean");
    }

    /* access modifiers changed from: private */
    public static final void q0(i6 i6Var, CompoundButton compoundButton, boolean z10) {
        l0 w10 = i6Var.w();
        if (w10 != null) {
            w10.U0(z10);
        }
        i6Var.J0();
        sd.c.f28159a.x("noLimits", d.a.kBEInputType_switch, String.valueOf(z10));
    }

    /* access modifiers changed from: private */
    public static final void r0(i6 i6Var, View view) {
        SwitchCompat switchCompat = i6Var.G;
        boolean z10 = false;
        if (switchCompat != null && !switchCompat.isChecked()) {
            z10 = true;
        }
        if (z10) {
            i6Var.P = true;
            i6Var.I0();
        }
    }

    /* access modifiers changed from: private */
    public static final void s0(i6 i6Var, View view) {
        boolean z10;
        SwitchCompat switchCompat = i6Var.G;
        if (switchCompat == null || switchCompat.isChecked()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            i6Var.P = false;
            i6Var.I0();
        }
    }

    private final void t0() {
        d1.j(this.f29729s, d1.b.a.NumberSigned, "24Hours", (Function1) null, new c(this), 4, (Object) null);
        TextInputEditText textInputEditText = this.f29726p;
        if (textInputEditText != null) {
            textInputEditText.addTextChangedListener(new d(this, textInputEditText, new e(this)));
        }
    }

    private final void u0() {
        d1.j(this.C, d1.b.a.NumberSigned, "30Day", (Function1) null, new f(this), 4, (Object) null);
        TextInputEditText textInputEditText = this.f29736z;
        if (textInputEditText != null) {
            textInputEditText.addTextChangedListener(new g(this, textInputEditText, new h(this)));
        }
    }

    private final void v0() {
        d1.j(this.f29734x, d1.b.a.NumberSigned, "7Day", (Function1) null, new i(this), 4, (Object) null);
        TextInputEditText textInputEditText = this.f29731u;
        if (textInputEditText != null) {
            textInputEditText.addTextChangedListener(new j(this, textInputEditText, new k(this)));
        }
    }

    private final void w0(String str, String str2) {
        this.S = str;
        this.X = str2;
    }

    private final String x0(long j10, String str) {
        return f1.l(j10, e1.Companion.a(str), 2, 0, (q) null, false, 56, (Object) null);
    }

    /* access modifiers changed from: private */
    public final String y0() {
        String symbol = z0().getSymbol();
        return symbol + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
    }

    private final e1 z0() {
        return this.P ? this.f29723m : this.f29724n;
    }

    public boolean I() {
        SwitchCompat switchCompat = this.G;
        boolean z10 = true;
        if (switchCompat == null || !switchCompat.isChecked()) {
            z10 = false;
        }
        if (z10) {
            return false;
        }
        return super.I();
    }

    @NotNull
    public List<d1> O() {
        boolean z10;
        boolean z11;
        qe.c b10;
        qe.c e10;
        qe.c a10;
        d1[] d1VarArr = new d1[3];
        d1 d1Var = this.f29729s;
        qe.d dVar = this.f29722l;
        boolean z12 = true;
        if (dVar == null || (a10 = dVar.a()) == null || !a10.f()) {
            z10 = false;
        } else {
            z10 = true;
        }
        d1 d1Var2 = null;
        if (!z10) {
            d1Var = null;
        }
        d1VarArr[0] = d1Var;
        d1 d1Var3 = this.f29734x;
        qe.d dVar2 = this.f29722l;
        if (dVar2 == null || (e10 = dVar2.e()) == null || !e10.f()) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z11) {
            d1Var3 = null;
        }
        d1VarArr[1] = d1Var3;
        d1 d1Var4 = this.C;
        qe.d dVar3 = this.f29722l;
        if (dVar3 == null || (b10 = dVar3.b()) == null || !b10.f()) {
            z12 = false;
        }
        if (z12) {
            d1Var2 = d1Var4;
        }
        d1VarArr[2] = d1Var2;
        return r.o(d1VarArr);
    }

    public boolean T() {
        boolean z10;
        if (C0()) {
            return true;
        }
        if (!M0() || !O0()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            Q(true);
        } else {
            K0();
        }
        return z10;
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        super.m(jsonObject, i10);
        RelativeLayout relativeLayout = this.I;
        if (relativeLayout != null) {
            if (!we.g0.E()) {
                i14 = 0;
            } else {
                i14 = 8;
            }
            relativeLayout.setVisibility(i14);
        }
        TextView textView = this.F;
        if (textView != null) {
            textView.setText(z2.r("TXTMOB_No_Limits", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }
        TextView textView2 = this.K;
        if (textView2 != null) {
            textView2.setText(m0.f28724a.f(u(), this.R, b.f29737l));
        }
        TextView textView3 = this.K;
        if (textView3 != null) {
            textView3.setMovementMethod(LinkMovementMethod.getInstance());
        }
        SwitchCompat switchCompat = this.G;
        if (switchCompat != null) {
            switchCompat.setOnCheckedChangeListener(new e6(this));
        }
        LinearLayoutCompat linearLayoutCompat = this.O;
        if (linearLayoutCompat != null) {
            if (this.f29723m == this.f29724n) {
                i13 = 8;
            } else {
                this.P = true;
                i13 = 0;
            }
            linearLayoutCompat.setVisibility(i13);
        }
        TextView textView4 = this.H;
        if (textView4 != null) {
            textView4.setOnClickListener(new f6(this));
            textView4.setText(this.f29723m.getCode());
            Context context = textView4.getContext();
            if (this.P) {
                i12 = k1.deposit_active_switch_frame;
            } else {
                i12 = k1.deposit_inactive_switch_frame;
            }
            textView4.setBackground(androidx.core.content.a.getDrawable(context, i12));
        }
        TextView textView5 = this.H;
        if (textView5 != null) {
            textView5.setText(this.f29723m.getCode().toUpperCase(Locale.ROOT));
        }
        TextView textView6 = this.L;
        if (textView6 != null) {
            textView6.setOnClickListener(new g6(this));
            textView6.setText(this.f29724n.getCode());
            Context context2 = textView6.getContext();
            if (!this.P) {
                i11 = k1.deposit_active_switch_frame;
            } else {
                i11 = k1.deposit_inactive_switch_frame;
            }
            textView6.setBackground(androidx.core.content.a.getDrawable(context2, i11));
        }
        t0();
        v0();
        u0();
        j4 j4Var = j4.f31247a;
        if (!j4Var.P()) {
            LinearLayoutCompat linearLayoutCompat2 = this.O;
            if (linearLayoutCompat2 != null) {
                linearLayoutCompat2.setVisibility(8);
            }
            this.P = false;
        }
        SwitchCompat switchCompat2 = this.G;
        if (switchCompat2 != null) {
            switchCompat2.setChecked(j4Var.i0());
        }
        I0();
    }

    @NotNull
    public String q() {
        return "sn.r2d.depositlimits";
    }

    public void s(boolean z10) {
        TextInputEditText textInputEditText;
        TextInputEditText textInputEditText2;
        super.s(z10);
        if (z10) {
            sd.a.h(q());
            sd.c.f28159a.C(q());
            TextInputEditText textInputEditText3 = this.f29726p;
            if (textInputEditText3 != null && (textInputEditText = this.f29731u) != null && (textInputEditText2 = this.f29736z) != null) {
                l8 l8Var = l8.f31330a;
                l8Var.p(textInputEditText3, textInputEditText, textInputEditText2);
                l8Var.u(y0());
            }
        }
    }
}
