package cf;

import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import be.o;
import ce.k;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfCountryPickerView;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.l8;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.UserInfo;
import ge.m;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.m1;
import le.k0;
import org.jetbrains.annotations.NotNull;
import we.a;
import we.h1;
import we.i2;
import we.p1;
import we.v1;
import we.z;
import wf.d1;
import wf.e0;
import wf.j0;
import wf.l0;
import wf.m0;
import wf.s;
import wf.s0;
import wf.w;
import wf.x0;

public final class x6 extends h0 {
    @NotNull

    /* renamed from: i0  reason: collision with root package name */
    public static final a f30226i0 = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public final EditText A;
    @NotNull
    private final String B;
    @NotNull
    private final m0 C;
    @NotNull
    private final d1 D;
    /* access modifiers changed from: private */
    public final TextInputLayout E;
    /* access modifiers changed from: private */
    public final EditText F;
    /* access modifiers changed from: private */
    @NotNull
    public final String G;
    @NotNull
    private final m0 H;
    @NotNull
    private final d1 I;
    /* access modifiers changed from: private */
    public final TextInputLayout K;
    /* access modifiers changed from: private */
    public final EditText L;
    /* access modifiers changed from: private */
    @NotNull
    public final String O;
    @NotNull
    private final l0 P;
    @NotNull
    private final d1 Q;
    private final View R;
    private final MfCountryPickerView S;
    private final TextInputLayout T;
    /* access modifiers changed from: private */
    public final EditText X;
    @NotNull
    private final String Y;
    @NotNull
    private final j0 Z;
    @NotNull

    /* renamed from: a0  reason: collision with root package name */
    private final d1 f30227a0;

    /* renamed from: f0  reason: collision with root package name */
    private final TextView f30228f0;
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    private final String f30229g0;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    public final qe.h f30230h0;

    /* renamed from: n  reason: collision with root package name */
    private final ConstraintLayout f30231n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public final TextInputLayout f30232o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public final EditText f30233p;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public final String f30234q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final m0 f30235r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final d1 f30236s;

    /* renamed from: t  reason: collision with root package name */
    private final View f30237t;

    /* renamed from: u  reason: collision with root package name */
    private final TextInputLayout f30238u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public final EditText f30239v;
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final String f30240w;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final m0 f30241x;
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    private final d1 f30242y;

    /* renamed from: z  reason: collision with root package name */
    private final TextInputLayout f30243z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
            r2 = r2.getText();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void c(java.lang.StringBuilder r1, android.widget.EditText r2) {
            /*
                r0 = this;
                if (r2 == 0) goto L_0x000d
                android.text.Editable r2 = r2.getText()
                if (r2 == 0) goto L_0x000d
                java.lang.String r2 = r2.toString()
                goto L_0x000e
            L_0x000d:
                r2 = 0
            L_0x000e:
                r0.d(r1, r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: cf.x6.a.c(java.lang.StringBuilder, android.widget.EditText):void");
        }

        /* access modifiers changed from: private */
        public final void d(StringBuilder sb2, String str) {
            boolean z10;
            if (str == null || r.E(str)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                sb2.append(str + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            }
        }
    }

    static final class b extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ x6 f30244l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(x6 x6Var) {
            super(1);
            this.f30244l = x6Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            EditText d02;
            if (this.f30244l.f30230h0.getPrefix() != null && (d02 = this.f30244l.X) != null) {
                v1.f28794a.q(d02);
            }
        }
    }

    public static final class c extends h1 {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ x6 f30245d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(EditText editText, x6 x6Var, d dVar) {
            super(editText, dVar);
            this.f30245d = x6Var;
        }

        public void b(@NotNull String str) {
            if (this.f30245d.N0()) {
                TextInputLayout l02 = this.f30245d.f30232o;
                if (l02 != null) {
                    x6 x6Var = this.f30245d;
                    x6Var.R(l02, x6Var.f30234q, true);
                }
                TextInputLayout m02 = this.f30245d.K;
                if (m02 != null) {
                    x6 x6Var2 = this.f30245d;
                    x6Var2.R(m02, x6Var2.O, true);
                }
                TextInputLayout n02 = this.f30245d.E;
                if (n02 != null) {
                    x6 x6Var3 = this.f30245d;
                    x6Var3.R(n02, x6Var3.G, true);
                }
            }
        }
    }

    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ x6 f30246l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(x6 x6Var) {
            super(0);
            this.f30246l = x6Var;
        }

        public final String invoke() {
            return this.f30246l.f30230h0.getPrefix();
        }
    }

    static final class e extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ x6 f30247l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(x6 x6Var) {
            super(0);
            this.f30247l = x6Var;
        }

        public final void invoke() {
            TextInputLayout m02 = this.f30247l.K;
            if (m02 != null) {
                m02.setEnabled(true);
            }
            EditText e02 = this.f30247l.L;
            if (e02 != null) {
                e02.setEnabled(true);
            }
        }
    }

    static final class f extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ x6 f30248l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(x6 x6Var) {
            super(0);
            this.f30248l = x6Var;
        }

        public final void invoke() {
            TextInputLayout n02 = this.f30248l.E;
            if (n02 != null) {
                n02.setEnabled(true);
            }
            EditText g02 = this.f30248l.F;
            if (g02 != null) {
                g02.setEnabled(true);
            }
        }
    }

    static final class g extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final g f30249l = new g();

        g() {
            super(0);
        }

        public final void invoke() {
            ke.a.f26474a.c();
        }
    }

    public static final class h implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x6 f30250a;

        static final class a extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f30251l = new a();

            a() {
                super(0);
            }

            public final void invoke() {
                ke.a.f26474a.a();
            }
        }

        h(x6 x6Var) {
            this.f30250a = x6Var;
        }

        public void a(Object obj, Object obj2, Error error) {
            z.b(a.f30251l);
            if (obj2 instanceof qe.a) {
                qe.a aVar = (qe.a) obj2;
                this.f30250a.B0(aVar.b(), aVar.a());
                return;
            }
            this.f30250a.B0(r.j(), this.f30250a.E0());
        }
    }

    public static final class i implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x6 f30252a;

        i(x6 x6Var) {
            this.f30252a = x6Var;
        }

        public void a(Object obj, Object obj2, Error error) {
            if (obj2 instanceof ne.d) {
                String str = "";
                if (this.f30252a.M0()) {
                    EditText f02 = this.f30252a.f30239v;
                    if (f02 != null) {
                        f02.requestFocus();
                        String g10 = ((ne.d) obj2).g();
                        if (r.E(g10)) {
                            g10 = str;
                        }
                        f02.setText(g10);
                    }
                    EditText c02 = this.f30252a.A;
                    if (c02 != null) {
                        c02.requestFocus();
                        String a10 = ((ne.d) obj2).a();
                        if (r.E(a10)) {
                            a10 = str;
                        }
                        c02.setText(a10);
                    }
                } else {
                    EditText b02 = this.f30252a.f30233p;
                    if (b02 != null) {
                        b02.requestFocus();
                        String h10 = ((ne.d) obj2).h();
                        if (r.E(h10)) {
                            h10 = str;
                        }
                        b02.setText(h10);
                    }
                }
                EditText g02 = this.f30252a.F;
                if (g02 != null) {
                    g02.requestFocus();
                    ne.d dVar = (ne.d) obj2;
                    String b10 = dVar.b();
                    if (r.E(b10)) {
                        b10 = str;
                    }
                    g02.setText(b10);
                    h0.f29689m.a(dVar.b());
                }
                EditText e02 = this.f30252a.L;
                if (e02 != null) {
                    e02.requestFocus();
                    String f10 = ((ne.d) obj2).f();
                    if (r.E(f10)) {
                        f10 = str;
                    }
                    e02.setText(f10);
                }
                EditText d02 = this.f30252a.X;
                if (d02 != null) {
                    x6 x6Var = this.f30252a;
                    d02.requestFocus();
                    String d10 = ((ne.d) obj2).d();
                    if (!r.E(d10)) {
                        str = d10;
                    }
                    x6Var.S0(str);
                }
            }
        }
    }

    public x6(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        String str2;
        String str3;
        String str4;
        this.f30231n = (ConstraintLayout) view.findViewById(m1.mainLayout);
        TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(m1.tilAddress1);
        this.f30232o = textInputLayout;
        EditText editText = (EditText) view.findViewById(m1.etAddress1);
        this.f30233p = editText;
        String r10 = z2.r("TXTCLI_Street_Address", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.f30234q = r10;
        m0 m0Var = new m0(s0.AddressLine1);
        this.f30235r = m0Var;
        this.f30236s = new d1(editText, textInputLayout, r10, m0Var, (x0) null, 16, (DefaultConstructorMarker) null);
        this.f30237t = view.findViewById(m1.vStreetNameAndHouseDivider);
        TextInputLayout textInputLayout2 = (TextInputLayout) view.findViewById(m1.tilStreetName);
        this.f30238u = textInputLayout2;
        EditText editText2 = (EditText) view.findViewById(m1.etStreetName);
        this.f30239v = editText2;
        String r11 = z2.r("TXTWCL_Street_Name", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.f30240w = r11;
        m0 m0Var2 = new m0(s0.AddressStreetName);
        this.f30241x = m0Var2;
        this.f30242y = new d1(editText2, textInputLayout2, r11, m0Var2, (x0) null, 16, (DefaultConstructorMarker) null);
        TextInputLayout textInputLayout3 = (TextInputLayout) view.findViewById(m1.tilHouseNumber);
        this.f30243z = textInputLayout3;
        EditText editText3 = (EditText) view.findViewById(m1.etHouseNumber);
        this.A = editText3;
        String r12 = z2.r("TXTWCL_House_number", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.B = r12;
        m0 m0Var3 = new m0(s0.AddressHouseNumber);
        this.C = m0Var3;
        this.D = new d1(editText3, textInputLayout3, r12, m0Var3, (x0) null, 16, (DefaultConstructorMarker) null);
        TextInputLayout textInputLayout4 = (TextInputLayout) view.findViewById(m1.tilTown);
        this.E = textInputLayout4;
        EditText editText4 = (EditText) view.findViewById(m1.etTown);
        this.F = editText4;
        String r13 = z2.r("TXTMOB_Town_city", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.G = r13;
        m0 m0Var4 = new m0(s0.AddressCity);
        this.H = m0Var4;
        this.I = new d1(editText4, textInputLayout4, r13, m0Var4, (x0) null, 16, (DefaultConstructorMarker) null);
        TextInputLayout textInputLayout5 = (TextInputLayout) view.findViewById(m1.tilRegion);
        this.K = textInputLayout5;
        EditText editText5 = (EditText) view.findViewById(m1.etRegion);
        this.L = editText5;
        if (N0()) {
            str2 = "TXTCLI_County";
        } else if (L0()) {
            str2 = "TXTCLI_Department";
        } else if (O0()) {
            str2 = "TXTCLI_Province";
        } else {
            str2 = "TXTCLI_State_territory";
        }
        String r14 = z2.r(str2, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.O = r14;
        l0 l0Var = new l0(J0());
        this.P = l0Var;
        this.Q = new d1(editText5, textInputLayout5, r14, l0Var, (x0) null, 16, (DefaultConstructorMarker) null);
        this.R = view.findViewById(m1.vRegionAndCountryDivider);
        this.S = (MfCountryPickerView) view.findViewById(m1.cpvCountryPickerView);
        TextInputLayout textInputLayout6 = (TextInputLayout) view.findViewById(m1.tilPostcode);
        this.T = textInputLayout6;
        EditText editText6 = (EditText) view.findViewById(m1.etPostcode);
        this.X = editText6;
        if (N0()) {
            str3 = "Eircode";
        } else {
            str3 = z2.r("TXTWCL_Postcode", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        }
        String str5 = str3;
        this.Y = str5;
        j0 j0Var = new j0();
        this.Z = j0Var;
        this.f30227a0 = new d1(editText6, textInputLayout6, str5, j0Var, (x0) null, 16, (DefaultConstructorMarker) null);
        this.f30228f0 = (TextView) view.findViewById(m1.tvPostCodeControlLabel);
        if (N0()) {
            str4 = "TXTMOB_Search_by_Eircode";
        } else {
            str4 = "TXTMOB_Search_by_Postcode";
        }
        this.f30229g0 = z2.r(str4, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.f30230h0 = j0Var.getConfig();
    }

    /* access modifiers changed from: private */
    public static final void A0(x6 x6Var, View view) {
        TextInputLayout textInputLayout = x6Var.E;
        if (textInputLayout != null) {
            textInputLayout.setEnabled(false);
        }
        EditText editText = x6Var.F;
        if (editText != null) {
            editText.setEnabled(false);
        }
        be.f.f20629h0.a(new f(x6Var));
        x6Var.X0();
    }

    /* access modifiers changed from: private */
    public final void B0(List<ne.b> list, String str) {
        m z10 = z();
        if (z10 != null) {
            z10.k(true);
        }
        U0();
        new k(w(), list, str, U()).D0();
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x003e A[EDGE_INSN: B:32:0x003e->B:20:0x003e ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void C0() {
        /*
            r7 = this;
            java.util.List r0 = r7.O()
            boolean r1 = r0 instanceof java.util.Collection
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x0012
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x0012
        L_0x0010:
            r2 = 0
            goto L_0x003e
        L_0x0012:
            java.util.Iterator r0 = r0.iterator()
        L_0x0016:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0010
            java.lang.Object r1 = r0.next()
            wf.d1 r1 = (wf.d1) r1
            android.widget.EditText r1 = r1.a()
            if (r1 == 0) goto L_0x003b
            android.text.Editable r1 = r1.getText()
            if (r1 == 0) goto L_0x003b
            int r1 = r1.length()
            if (r1 != 0) goto L_0x0036
            r1 = 1
            goto L_0x0037
        L_0x0036:
            r1 = 0
        L_0x0037:
            if (r1 != r2) goto L_0x003b
            r1 = 1
            goto L_0x003c
        L_0x003b:
            r1 = 0
        L_0x003c:
            if (r1 == 0) goto L_0x0016
        L_0x003e:
            boolean r0 = r7.N0()
            if (r0 == 0) goto L_0x0049
            if (r2 == 0) goto L_0x0049
            java.lang.String r0 = ""
            goto L_0x004d
        L_0x0049:
            java.lang.String r0 = r7.E0()
        L_0x004d:
            r2 = r0
            android.widget.EditText r0 = r7.X
            if (r0 == 0) goto L_0x0057
            android.text.Editable r0 = r0.getText()
            goto L_0x0058
        L_0x0057:
            r0 = 0
        L_0x0058:
            java.lang.String r3 = java.lang.String.valueOf(r0)
            boolean r4 = r7.P0()
            cf.x6$g r0 = cf.x6.g.f30249l
            we.z.b(r0)
            wf.s r1 = wf.s.f40719a
            r5 = 0
            cf.x6$h r6 = new cf.x6$h
            r6.<init>(r7)
            r1.f(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.x6.C0():void");
    }

    private final void D0(String str) {
        s.f40719a.k(str, new i(this));
    }

    /* access modifiers changed from: private */
    public final String E0() {
        String str;
        String countryCode;
        Editable text;
        StringBuilder sb2 = new StringBuilder();
        if (M0()) {
            a aVar = f30226i0;
            aVar.c(sb2, this.f30239v);
            aVar.c(sb2, this.A);
        } else {
            f30226i0.c(sb2, this.f30233p);
        }
        a aVar2 = f30226i0;
        aVar2.c(sb2, this.F);
        if (J0()) {
            aVar2.c(sb2, this.L);
        }
        EditText editText = this.X;
        if (editText == null || (text = editText.getText()) == null || (str = text.toString()) == null) {
            str = "";
        }
        String H2 = p1.H(str);
        if ((!r.E(H2)) && !Intrinsics.a(H2, this.f30230h0.getPrefix())) {
            sb2.append(H2 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        }
        UserInfo F2 = MfRAMService.R1().F2();
        if (!(F2 == null || (countryCode = F2.getCountryCode()) == null)) {
            sb2.append(we.a.f(countryCode));
        }
        return sb2.toString();
    }

    private final String F0() {
        String str;
        String countryCode;
        String str2;
        String str3;
        String str4;
        String str5;
        StringBuilder sb2 = new StringBuilder();
        UserInfo F2 = MfRAMService.R1().F2();
        String str6 = null;
        if (M0()) {
            a aVar = f30226i0;
            if (F2 != null) {
                str4 = F2.getStreetName();
            } else {
                str4 = null;
            }
            aVar.d(sb2, str4);
            if (F2 != null) {
                str5 = F2.getHouseNumber();
            } else {
                str5 = null;
            }
            aVar.d(sb2, str5);
        } else {
            a aVar2 = f30226i0;
            if (F2 != null) {
                str3 = F2.getStreet();
            } else {
                str3 = null;
            }
            aVar2.d(sb2, str3);
        }
        a aVar3 = f30226i0;
        if (F2 != null) {
            str = F2.getCity();
        } else {
            str = null;
        }
        aVar3.d(sb2, str);
        if (J0()) {
            s sVar = s.f40719a;
            boolean J0 = J0();
            if (F2 != null) {
                str2 = F2.getStateCode();
            } else {
                str2 = null;
            }
            aVar3.d(sb2, sVar.g(J0, str2));
        }
        if (F2 != null) {
            str6 = F2.getZipCode();
        }
        aVar3.d(sb2, str6);
        if (!(F2 == null || (countryCode = F2.getCountryCode()) == null)) {
            sb2.append(we.a.f(countryCode));
        }
        return sb2.toString();
    }

    private final le.g G0() {
        return MfRAMService.R1().p2();
    }

    private final boolean H0() {
        return j4.f31247a.G() && x() != e0.ChangeAddress;
    }

    private final String I0() {
        UserInfo F2 = MfRAMService.R1().F2();
        String countryCode = F2 != null ? F2.getCountryCode() : null;
        return countryCode == null ? "" : countryCode;
    }

    private final boolean J0() {
        return j4.f31247a.t();
    }

    private final boolean K0() {
        return j4.f31247a.I();
    }

    private final boolean L0() {
        return sf.f.a(MfRAMService.R1().F2());
    }

    /* access modifiers changed from: private */
    public final boolean M0() {
        return sf.f.b(MfRAMService.R1().F2());
    }

    /* access modifiers changed from: private */
    public final boolean N0() {
        return sf.f.c(MfRAMService.R1().F2());
    }

    private final boolean O0() {
        return sf.f.d(MfRAMService.R1().F2());
    }

    private final boolean P0() {
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        Boolean bool4;
        Editable text;
        Editable text2;
        Editable text3;
        Editable text4;
        Editable text5;
        Object obj = null;
        if (N0()) {
            EditText editText = this.X;
            if (editText != null) {
                obj = editText.getText();
            }
            return this.Z.b(String.valueOf(obj)).isValid();
        }
        Object[] objArr = new Boolean[5];
        EditText editText2 = this.f30233p;
        if (editText2 == null || (text5 = editText2.getText()) == null) {
            bool = null;
        } else {
            bool = Boolean.valueOf(r.E(text5));
        }
        if (M0()) {
            bool = null;
        }
        objArr[0] = bool;
        EditText editText3 = this.f30239v;
        if (editText3 == null || (text4 = editText3.getText()) == null) {
            bool2 = null;
        } else {
            bool2 = Boolean.valueOf(r.E(text4));
        }
        if (!M0()) {
            bool2 = null;
        }
        objArr[1] = bool2;
        EditText editText4 = this.A;
        if (editText4 == null || (text3 = editText4.getText()) == null) {
            bool3 = null;
        } else {
            bool3 = Boolean.valueOf(r.E(text3));
        }
        if (!M0()) {
            bool3 = null;
        }
        objArr[2] = bool3;
        EditText editText5 = this.F;
        if (editText5 == null || (text2 = editText5.getText()) == null) {
            bool4 = null;
        } else {
            bool4 = Boolean.valueOf(r.E(text2));
        }
        objArr[3] = bool4;
        EditText editText6 = this.X;
        if (!(editText6 == null || (text = editText6.getText()) == null)) {
            obj = Boolean.valueOf(!r.E(text));
        }
        objArr[4] = obj;
        List<Boolean> o10 = r.o(objArr);
        if (!(o10 instanceof Collection) || !o10.isEmpty()) {
            for (Boolean booleanValue : o10) {
                if (!booleanValue.booleanValue()) {
                    return false;
                }
            }
        }
        return true;
    }

    private final void Q0() {
        String str;
        String str2;
        boolean z10;
        le.l0 w10 = w();
        String str3 = null;
        if (w10 != null) {
            str = w10.c0();
        } else {
            str = null;
        }
        UserInfo F2 = MfRAMService.R1().F2();
        if (F2 == null || (str2 = F2.getCity()) == null) {
            str2 = "";
        }
        MfRAMService R1 = MfRAMService.R1();
        w wVar = w.f40773a;
        if (str == null) {
            if (str2.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                str = str2;
            } else {
                str = null;
            }
        }
        String G2 = MfRAMService.R1().G2();
        k0 u22 = MfRAMService.R1().u2();
        if (u22 != null) {
            str3 = u22.a();
        }
        R1.t6(wVar.e(str, G2, str3));
    }

    private final void R0() {
        String str;
        String str2;
        boolean z10;
        le.l0 w10 = w();
        String str3 = null;
        if (w10 != null) {
            str = w10.W();
        } else {
            str = null;
        }
        UserInfo F2 = MfRAMService.R1().F2();
        if (F2 == null || (str2 = F2.getStateCode()) == null) {
            str2 = "";
        }
        MfRAMService R1 = MfRAMService.R1();
        w wVar = w.f40773a;
        if (str == null) {
            if (str2.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                str3 = str2;
            }
        } else {
            str3 = str;
        }
        R1.y6(wVar.g(str3));
    }

    /* access modifiers changed from: private */
    public final void S0(String str) {
        EditText editText = this.X;
        if (editText != null) {
            editText.setText(str);
            editText.setSelection(editText.length());
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: le.k0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: le.k0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: le.k0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: le.k0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void T0(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 0
            r1 = 3
            java.util.List r1 = we.a.h(r0, r0, r1, r0)
            java.util.Iterator r1 = r1.iterator()
        L_0x000a:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0027
            java.lang.Object r2 = r1.next()
            r3 = r2
            le.k0 r3 = (le.k0) r3
            java.lang.String r3 = r3.a()
            java.lang.String r4 = we.p1.C(r7)
            r5 = 1
            boolean r3 = kotlin.text.r.B(r3, r4, r5)
            if (r3 == 0) goto L_0x000a
            r0 = r2
        L_0x0027:
            le.k0 r0 = (le.k0) r0
            if (r0 == 0) goto L_0x0036
            android.widget.EditText r7 = r6.L
            if (r7 == 0) goto L_0x0036
            java.lang.String r0 = r0.b()
            r7.setText(r0)
        L_0x0036:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.x6.T0(java.lang.String):void");
    }

    private final void U0() {
        String str;
        String str2;
        Editable text;
        Editable text2;
        String str3;
        Editable text3;
        String str4;
        String str5;
        Editable text4;
        Editable text5;
        le.l0 w10 = w();
        if (w10 != null) {
            String str6 = null;
            w10.j0((String) null);
            if (M0()) {
                EditText editText = this.f30239v;
                if (editText == null || (text5 = editText.getText()) == null) {
                    str4 = null;
                } else {
                    str4 = text5.toString();
                }
                w10.j1(str4);
                EditText editText2 = this.A;
                if (editText2 == null || (text4 = editText2.getText()) == null) {
                    str5 = null;
                } else {
                    str5 = text4.toString();
                }
                w10.M0(str5);
            } else {
                EditText editText3 = this.f30233p;
                if (editText3 == null || (text3 = editText3.getText()) == null) {
                    str3 = null;
                } else {
                    str3 = text3.toString();
                }
                w10.k0(str3);
            }
            k0 u22 = MfRAMService.R1().u2();
            if (u22 != null) {
                str = u22.b();
            } else {
                str = null;
            }
            w10.g1(str);
            EditText editText4 = this.F;
            if (!(editText4 == null || (text2 = editText4.getText()) == null)) {
                str6 = text2.toString();
            }
            w10.k1(str6);
            EditText editText5 = this.X;
            if (editText5 == null || (text = editText5.getText()) == null || (str2 = text.toString()) == null) {
                str2 = "";
            }
            w10.e1(p1.H(str2));
        }
    }

    private final void V0() {
        String a10;
        if (J0()) {
            String str = null;
            if (!we.a.a(I0(), MfRAMService.R1().u2())) {
                MfRAMService.R1().y6((k0) null);
            }
            if (!we.a.h(I0(), (a.C0444a) null, 2, (Object) null).isEmpty()) {
                k0 u22 = MfRAMService.R1().u2();
                if (u22 == null || (a10 = u22.a()) == null) {
                    UserInfo F2 = MfRAMService.R1().F2();
                    if (F2 != null) {
                        str = F2.getStateCode();
                    }
                } else {
                    str = a10;
                }
                T0(str);
            }
        }
    }

    private final void W0() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        TextInputLayout textInputLayout = this.f30232o;
        int i16 = 0;
        if (textInputLayout != null) {
            if (!M0()) {
                i15 = 0;
            } else {
                i15 = 8;
            }
            textInputLayout.setVisibility(i15);
        }
        TextInputLayout textInputLayout2 = this.f30238u;
        if (textInputLayout2 != null) {
            if (M0()) {
                i14 = 0;
            } else {
                i14 = 8;
            }
            textInputLayout2.setVisibility(i14);
        }
        View view = this.f30237t;
        if (view != null) {
            if (M0()) {
                i13 = 0;
            } else {
                i13 = 8;
            }
            view.setVisibility(i13);
        }
        TextInputLayout textInputLayout3 = this.f30243z;
        if (textInputLayout3 != null) {
            if (M0()) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            textInputLayout3.setVisibility(i12);
        }
        TextInputLayout textInputLayout4 = this.K;
        if (textInputLayout4 != null) {
            if (J0()) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            textInputLayout4.setVisibility(i11);
        }
        TextView textView = this.f30228f0;
        if (textView != null) {
            if (H0()) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            textView.setVisibility(i10);
        }
        View view2 = this.R;
        if (view2 != null) {
            if (!J0()) {
                i16 = 8;
            }
            view2.setVisibility(i16);
        }
    }

    private final void X0() {
        EditText editText;
        String str;
        if (K0() && (editText = this.F) != null) {
            le.g G0 = G0();
            if (G0 == null || (str = G0.a()) == null) {
                str = "";
            }
            editText.setText(str);
        }
    }

    private final boolean r0() {
        return !Intrinsics.a(E0(), F0());
    }

    /* access modifiers changed from: private */
    public static final void s0(x6 x6Var, View view) {
        sd.c.f28159a.q("postCode");
        ge.a U = x6Var.U();
        if (U != null) {
            U.h();
        }
    }

    private final void t0() {
        String str;
        String str2;
        d1.j(this.f30236s, d1.b.a.Address, "addressLine1", (Function1) null, (Function1) null, 12, (Object) null);
        EditText editText = this.f30233p;
        if (editText != null) {
            le.l0 w10 = w();
            String str3 = null;
            if (w10 != null) {
                str = w10.c();
            } else {
                str = null;
            }
            if (p1.u(str)) {
                le.l0 w11 = w();
                if (w11 != null) {
                    str3 = w11.c();
                }
                editText.setText(str3);
                return;
            }
            UserInfo F2 = MfRAMService.R1().F2();
            if (F2 != null) {
                str2 = F2.getStreet();
            } else {
                str2 = null;
            }
            if (p1.u(str2)) {
                UserInfo F22 = MfRAMService.R1().F2();
                if (F22 != null) {
                    str3 = F22.getStreet();
                }
                editText.setText(p1.C(str3));
            }
        }
    }

    private final void u0() {
        String str;
        String str2;
        d1.j(this.D, d1.b.a.Address, "houseNumber", (Function1) null, (Function1) null, 12, (Object) null);
        EditText editText = this.A;
        if (editText != null) {
            le.l0 w10 = w();
            String str3 = null;
            if (w10 != null) {
                str = w10.F();
            } else {
                str = null;
            }
            if (p1.u(str)) {
                le.l0 w11 = w();
                if (w11 != null) {
                    str3 = w11.F();
                }
                editText.setText(str3);
                return;
            }
            UserInfo F2 = MfRAMService.R1().F2();
            if (F2 != null) {
                str2 = F2.getHouseNumber();
            } else {
                str2 = null;
            }
            if (p1.u(str2)) {
                UserInfo F22 = MfRAMService.R1().F2();
                if (F22 != null) {
                    str3 = F22.getHouseNumber();
                }
                editText.setText(p1.C(str3));
            }
        }
    }

    private final void v0() {
        boolean z10;
        String str;
        String zipCode;
        String U;
        d1.j(this.f30227a0, this.Z.g(), "postCode", (Function1) null, new b(this), 4, (Object) null);
        EditText editText = this.X;
        if (editText != null) {
            if (this.f30230h0.getPrefix() == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            editText.setLongClickable(z10);
            editText.addTextChangedListener(new c(editText, this, new d(this)));
            le.l0 w10 = w();
            String str2 = null;
            if (w10 != null) {
                str = w10.U();
            } else {
                str = null;
            }
            String str3 = "";
            if (p1.u(str)) {
                le.l0 w11 = w();
                if (!(w11 == null || (U = w11.U()) == null)) {
                    str3 = U;
                }
                S0(str3);
                return;
            }
            UserInfo F2 = MfRAMService.R1().F2();
            if (F2 != null) {
                str2 = F2.getZipCode();
            }
            if (p1.u(str2)) {
                UserInfo F22 = MfRAMService.R1().F2();
                if (!(F22 == null || (zipCode = F22.getZipCode()) == null)) {
                    str3 = zipCode;
                }
                S0(str3);
            }
        }
    }

    private final void w0() {
        String str;
        String str2;
        d1.j(this.Q, d1.b.a.Address, "region", (Function1) null, (Function1) null, 12, (Object) null);
        EditText editText = this.L;
        if (editText != null) {
            le.l0 w10 = w();
            String str3 = null;
            if (w10 != null) {
                str = w10.W();
            } else {
                str = null;
            }
            if (p1.u(str)) {
                le.l0 w11 = w();
                if (w11 != null) {
                    str3 = w11.W();
                }
                editText.setText(str3);
            } else {
                UserInfo F2 = MfRAMService.R1().F2();
                if (F2 != null) {
                    str2 = F2.getStateCode();
                } else {
                    str2 = null;
                }
                if (p1.u(str2)) {
                    UserInfo F22 = MfRAMService.R1().F2();
                    if (F22 != null) {
                        str3 = F22.getStateCode();
                    }
                    T0(str3);
                }
            }
            v1.f28794a.n(editText);
        }
        v6 v6Var = new v6(this);
        TextInputLayout textInputLayout = this.K;
        if (textInputLayout != null) {
            textInputLayout.setOnClickListener(v6Var);
        }
        EditText editText2 = this.L;
        if (editText2 != null) {
            editText2.setOnClickListener(v6Var);
        }
    }

    /* access modifiers changed from: private */
    public static final void x0(x6 x6Var, View view) {
        TextInputLayout textInputLayout = x6Var.K;
        if (textInputLayout != null) {
            textInputLayout.setEnabled(false);
        }
        EditText editText = x6Var.L;
        if (editText != null) {
            editText.setEnabled(false);
        }
        o.a.c(o.f20652n0, new e(x6Var), a.C0444a.ALL, false, 4, (Object) null);
    }

    private final void y0() {
        String str;
        String str2;
        d1.j(this.f30242y, d1.b.a.Address, "streetName", (Function1) null, (Function1) null, 12, (Object) null);
        EditText editText = this.f30239v;
        if (editText != null) {
            le.l0 w10 = w();
            String str3 = null;
            if (w10 != null) {
                str = w10.b0();
            } else {
                str = null;
            }
            if (p1.u(str)) {
                le.l0 w11 = w();
                if (w11 != null) {
                    str3 = w11.b0();
                }
                editText.setText(str3);
                return;
            }
            UserInfo F2 = MfRAMService.R1().F2();
            if (F2 != null) {
                str2 = F2.getStreetName();
            } else {
                str2 = null;
            }
            if (p1.u(str2)) {
                UserInfo F22 = MfRAMService.R1().F2();
                if (F22 != null) {
                    str3 = F22.getStreetName();
                }
                editText.setText(p1.C(str3));
            }
        }
    }

    private final void z0() {
        String str;
        String str2;
        d1.j(this.I, d1.b.a.Address, "townCity", (Function1) null, (Function1) null, 12, (Object) null);
        EditText editText = this.F;
        if (editText != null) {
            le.l0 w10 = w();
            String str3 = null;
            if (w10 != null) {
                str = w10.c0();
            } else {
                str = null;
            }
            if (p1.u(str)) {
                le.l0 w11 = w();
                if (w11 != null) {
                    str3 = w11.c0();
                }
                editText.setText(str3);
            } else {
                UserInfo F2 = MfRAMService.R1().F2();
                if (F2 != null) {
                    str2 = F2.getCity();
                } else {
                    str2 = null;
                }
                if (p1.u(str2)) {
                    UserInfo F22 = MfRAMService.R1().F2();
                    if (F22 != null) {
                        str3 = F22.getCity();
                    }
                    editText.setText(p1.C(str3));
                }
            }
        }
        if (K0()) {
            EditText editText2 = this.F;
            if (editText2 != null) {
                v1.f28794a.n(editText2);
            }
            w6 w6Var = new w6(this);
            R0();
            Q0();
            TextInputLayout textInputLayout = this.E;
            if (textInputLayout != null) {
                textInputLayout.setOnClickListener(w6Var);
            }
            EditText editText3 = this.F;
            if (editText3 != null) {
                editText3.setOnClickListener(w6Var);
            }
        }
    }

    /* access modifiers changed from: protected */
    public boolean C(boolean z10) {
        if (!N0() || !P0()) {
            return super.C(z10);
        }
        return true;
    }

    public boolean I() {
        Editable text;
        String str;
        Editable text2;
        String str2;
        Editable text3;
        String str3 = null;
        if (M0()) {
            EditText editText = this.f30239v;
            if (editText == null || (text3 = editText.getText()) == null) {
                str2 = null;
            } else {
                str2 = text3.toString();
            }
            if (!p1.u(str2)) {
                EditText editText2 = this.f30239v;
                if (editText2 != null) {
                    editText2.requestFocus();
                }
                i2.f28687a.t(this.f30239v);
            }
        }
        if (!M0()) {
            EditText editText3 = this.f30233p;
            if (editText3 == null || (text2 = editText3.getText()) == null) {
                str = null;
            } else {
                str = text2.toString();
            }
            if (!p1.u(str)) {
                EditText editText4 = this.f30233p;
                if (editText4 != null) {
                    editText4.requestFocus();
                }
                i2.f28687a.t(this.f30233p);
                return true;
            }
        }
        EditText editText5 = this.X;
        if (!(editText5 == null || (text = editText5.getText()) == null)) {
            str3 = text.toString();
        }
        if (!p1.u(str3)) {
            return super.I();
        }
        EditText editText6 = this.X;
        if (editText6 != null) {
            editText6.requestFocus();
        }
        return true;
    }

    @NotNull
    public List<d1> O() {
        if (M0()) {
            return r.m(this.f30242y, this.D, this.I, this.Q, this.f30227a0);
        }
        return r.m(this.f30236s, this.I, this.Q, this.f30227a0);
    }

    public boolean T() {
        boolean D2 = i0.D(this, false, 1, (Object) null);
        boolean r02 = r0();
        Q(D2);
        if (D2 && !r02) {
            return true;
        }
        if (!D2 || !r02) {
            return false;
        }
        C0();
        return false;
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        m z10;
        super.m(jsonObject, i10);
        i2.f28687a.g(this.f30231n);
        W0();
        TextView textView = this.f30228f0;
        if (textView != null) {
            textView.setText(this.f30229g0);
            textView.setOnClickListener(new u6(this));
        }
        v0();
        t0();
        y0();
        u0();
        w0();
        z0();
        MfCountryPickerView mfCountryPickerView = this.S;
        if (mfCountryPickerView != null) {
            MfCountryPickerView.h(mfCountryPickerView, true, A(), (Function0) null, 4, (Object) null);
        }
        if (x() == e0.ChangeAddress && (z10 = z()) != null) {
            z10.f(z2.v(z2.f31909a, "TXTCLI_Apply__forChanges", (String) null, 2, (Object) null));
        }
    }

    public void s(boolean z10) {
        EditText editText;
        EditText editText2;
        EditText editText3;
        EditText editText4;
        String b10;
        super.s(z10);
        if (z10) {
            W0();
            TextView textView = this.f30228f0;
            if (textView != null) {
                textView.setText(this.f30229g0);
            }
            V0();
            X0();
            le.l0 w10 = w();
            if (!(w10 == null || (b10 = w10.b()) == null)) {
                S0("");
                D0(b10);
                le.l0 w11 = w();
                if (w11 != null) {
                    w11.j0((String) null);
                }
            }
            m z11 = z();
            if (z11 != null) {
                z11.k(true);
            }
            EditText editText5 = this.f30233p;
            if (editText5 != null && (editText = this.F) != null && (editText2 = this.X) != null && (editText3 = this.A) != null && (editText4 = this.L) != null) {
                l8.f31330a.p(editText5, editText, editText2, editText3, editText4);
            }
        } else if (r0() && E()) {
            U0();
        }
    }

    public void t() {
        if (r0() && E()) {
            U0();
        }
        MfRAMService.R1().y6((k0) null);
        MfRAMService.R1().t6((le.g) null);
        super.t();
    }
}
