package cf;

import android.graphics.Typeface;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import be.k;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfErrorView;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.AcceptanceCriterion;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRAcceptanceCriterionType;
import com.pokerstars.mpsrv.PYRUserDataUpdateType;
import com.pokerstars.mpsrv.UserInfo;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.m1;
import le.l0;
import org.jetbrains.annotations.NotNull;
import we.i2;
import we.p1;
import we.v1;
import we.x;
import wf.a0;
import wf.d1;
import wf.m0;
import wf.n0;
import wf.p0;
import wf.s0;
import wf.x0;
import wf.y;

public final class j7 extends i0 {
    /* access modifiers changed from: private */
    public final TextInputEditText A;
    @NotNull
    private final String B;
    /* access modifiers changed from: private */
    @NotNull
    public final d1 C;
    private final TextInputLayout D;
    /* access modifiers changed from: private */
    public final TextInputEditText E;
    @NotNull
    private final String F;
    /* access modifiers changed from: private */
    @NotNull
    public final d1 G;
    private final TextInputLayout H;
    private final TextInputEditText I;
    @NotNull
    private final String K;
    @NotNull
    private final m0 L;
    @NotNull
    private final d1 O;
    private final TextView P;
    /* access modifiers changed from: private */
    public final TextInputLayout Q;
    /* access modifiers changed from: private */
    public final TextInputEditText R;
    @NotNull
    private final String S;
    @NotNull
    private final d1 T;
    /* access modifiers changed from: private */
    public final MfErrorView X;
    @NotNull
    private final String Y = z2.r("TXTMOB_Please_select_2", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public final qe.e f29772l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final p0 f29773m;

    /* renamed from: n  reason: collision with root package name */
    private final TextView f29774n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public final TextInputLayout f29775o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public final TextInputEditText f29776p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final String f29777q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final d1 f29778r;

    /* renamed from: s  reason: collision with root package name */
    private final TextInputLayout f29779s;

    /* renamed from: t  reason: collision with root package name */
    private final TextInputEditText f29780t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final String f29781u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final m0 f29782v;
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final d1 f29783w;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final y f29784x;
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    private final wf.f f29785y;

    /* renamed from: z  reason: collision with root package name */
    private final TextInputLayout f29786z;

    static final class a extends t implements Function1<String, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j7 f29787l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(j7 j7Var) {
            super(1);
            this.f29787l = j7Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.f39065a;
        }

        public final void invoke(@NotNull String str) {
            l0 w10 = this.f29787l.w();
            if (w10 != null) {
                w10.G0(str);
            }
        }
    }

    static final class b extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j7 f29788l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(j7 j7Var) {
            super(0);
            this.f29788l = j7Var;
        }

        public final void invoke() {
            TextInputLayout e02 = this.f29788l.f29775o;
            if (e02 != null) {
                e02.setEnabled(true);
            }
            TextInputEditText Y = this.f29788l.f29776p;
            if (Y != null) {
                Y.setEnabled(true);
            }
        }
    }

    static final class c extends t implements Function1<String, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j7 f29789l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(j7 j7Var) {
            super(1);
            this.f29789l = j7Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.f39065a;
        }

        public final void invoke(@NotNull String str) {
            j7 j7Var = this.f29789l;
            j7Var.p0(j7Var.G);
            MfErrorView X = this.f29789l.X;
            if (X != null) {
                X.a();
            }
        }
    }

    static final class d extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j7 f29790l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(j7 j7Var) {
            super(1);
            this.f29790l = j7Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            TextInputEditText Z = this.f29790l.E;
            if (Z != null) {
                Z.setHint(z10 ? this.f29790l.f29772l.b() : "");
            }
        }
    }

    public static final class e extends x {

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ j7 f29791g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(j7 j7Var, TextInputEditText textInputEditText, String str, String str2) {
            super(textInputEditText, str, str2);
            this.f29791g = j7Var;
        }

        public void c(@NotNull String str, int i10) {
            try {
                l0 w10 = this.f29791g.w();
                if (w10 != null) {
                    w10.J0(this.f29791g.f29772l.a().parse(str));
                }
            } catch (ParseException unused) {
                l0 w11 = this.f29791g.w();
                if (w11 != null) {
                    w11.J0((Date) null);
                }
            }
        }
    }

    static final class f extends t implements Function1<String, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j7 f29792l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(j7 j7Var) {
            super(1);
            this.f29792l = j7Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.f39065a;
        }

        public final void invoke(@NotNull String str) {
            j7 j7Var = this.f29792l;
            j7Var.p0(j7Var.C);
            MfErrorView X = this.f29792l.X;
            if (X != null) {
                X.a();
            }
        }
    }

    static final class g extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j7 f29793l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(j7 j7Var) {
            super(1);
            this.f29793l = j7Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            TextInputEditText a02 = this.f29793l.A;
            if (a02 != null) {
                a02.setHint(z10 ? this.f29793l.f29772l.b() : "");
            }
        }
    }

    public static final class h extends x {

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ j7 f29794g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(j7 j7Var, TextInputEditText textInputEditText, String str, String str2) {
            super(textInputEditText, str, str2);
            this.f29794g = j7Var;
        }

        public void c(@NotNull String str, int i10) {
            try {
                l0 w10 = this.f29794g.w();
                if (w10 != null) {
                    w10.N0(this.f29794g.f29772l.a().parse(str));
                }
            } catch (ParseException unused) {
                l0 w11 = this.f29794g.w();
                if (w11 != null) {
                    w11.N0((Date) null);
                }
            }
        }
    }

    static final class i extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j7 f29795l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(j7 j7Var) {
            super(0);
            this.f29795l = j7Var;
        }

        public final void invoke() {
            TextInputLayout f02 = this.f29795l.Q;
            if (f02 != null) {
                f02.setEnabled(true);
            }
            TextInputEditText b02 = this.f29795l.R;
            if (b02 != null) {
                b02.setEnabled(true);
            }
        }
    }

    static final class j extends t implements Function1<String, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j7 f29796l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(j7 j7Var) {
            super(1);
            this.f29796l = j7Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.f39065a;
        }

        public final void invoke(@NotNull String str) {
            l0 w10 = this.f29796l.w();
            if (w10 != null) {
                w10.b1(str);
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j7(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        View view2 = view;
        qe.e n10 = j4.f31247a.n();
        this.f29772l = n10;
        p0 p0Var = new p0();
        this.f29773m = p0Var;
        this.f29774n = (TextView) view2.findViewById(m1.tvDocumentTypeHint);
        TextInputLayout textInputLayout = (TextInputLayout) view2.findViewById(m1.tilDocumentType);
        this.f29775o = textInputLayout;
        TextInputEditText textInputEditText = (TextInputEditText) view2.findViewById(m1.etDocumentType);
        this.f29776p = textInputEditText;
        String r10 = z2.r("TXTCLI_Document_Type", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.f29777q = r10;
        this.f29778r = new d1(textInputEditText, textInputLayout, r10, p0Var, (x0) null, 16, (DefaultConstructorMarker) null);
        TextInputLayout textInputLayout2 = (TextInputLayout) view2.findViewById(m1.tilDocumentNumber);
        this.f29779s = textInputLayout2;
        TextInputEditText textInputEditText2 = (TextInputEditText) view2.findViewById(m1.etDocumentNumber);
        this.f29780t = textInputEditText2;
        String r11 = z2.r("TXTCLI_Document_Number", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.f29781u = r11;
        m0 m0Var = new m0(s0.DocumentNumber);
        this.f29782v = m0Var;
        this.f29783w = new d1(textInputEditText2, textInputLayout2, r11, m0Var, (x0) null, 16, (DefaultConstructorMarker) null);
        y yVar = new y(n10);
        this.f29784x = yVar;
        wf.f fVar = new wf.f();
        this.f29785y = fVar;
        TextInputLayout textInputLayout3 = (TextInputLayout) view2.findViewById(m1.tilIssueDate);
        this.f29786z = textInputLayout3;
        TextInputEditText textInputEditText3 = (TextInputEditText) view2.findViewById(m1.etIssueDate);
        this.A = textInputEditText3;
        String r12 = z2.r("TXTCLI_Issue_Date", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.B = r12;
        y yVar2 = yVar;
        wf.f fVar2 = fVar;
        this.C = new d1(textInputEditText3, textInputLayout3, r12, yVar2, fVar2);
        TextInputLayout textInputLayout4 = (TextInputLayout) view2.findViewById(m1.tilExpiryDate);
        this.D = textInputLayout4;
        TextInputEditText textInputEditText4 = (TextInputEditText) view2.findViewById(m1.etExpiryDate);
        this.E = textInputEditText4;
        String r13 = z2.r("TXTCLI_Expiry_Date", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.F = r13;
        this.G = new d1(textInputEditText4, textInputLayout4, r13, yVar2, fVar2);
        TextInputLayout textInputLayout5 = (TextInputLayout) view2.findViewById(m1.tilPlaceOfIssue);
        this.H = textInputLayout5;
        TextInputEditText textInputEditText5 = (TextInputEditText) view2.findViewById(m1.etPlaceOfIssue);
        this.I = textInputEditText5;
        String r14 = z2.r("TXTCLI_Place_of_Issue", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.K = r14;
        m0 m0Var2 = new m0(s0.PlaceOfIssue);
        this.L = m0Var2;
        this.O = new d1(textInputEditText5, textInputLayout5, r14, m0Var2, (x0) null, 16, (DefaultConstructorMarker) null);
        this.P = (TextView) view2.findViewById(m1.tvIssuingAuthorityHint);
        TextInputLayout textInputLayout6 = (TextInputLayout) view2.findViewById(m1.tilIssuingAuthority);
        this.Q = textInputLayout6;
        TextInputEditText textInputEditText6 = (TextInputEditText) view2.findViewById(m1.etIssuingAuthority);
        this.R = textInputEditText6;
        String r15 = z2.r("TXTCLI_Issuing_Authority", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.S = r15;
        this.T = new d1(textInputEditText6, textInputLayout6, r15, p0Var, (x0) null, 16, (DefaultConstructorMarker) null);
        this.X = (MfErrorView) view2.findViewById(m1.errorView);
    }

    private final void h0() {
        d1.j(this.f29783w, d1.b.a.DocumentNumber, (String) null, new a(this), (Function1) null, 10, (Object) null);
    }

    private final void i0() {
        d1.j(this.f29778r, d1.b.a.Text, (String) null, (Function1) null, (Function1) null, 14, (Object) null);
        TextView textView = this.f29774n;
        if (textView != null) {
            textView.setText(this.Y);
        }
        TextInputEditText textInputEditText = this.f29776p;
        if (textInputEditText != null) {
            v1.f28794a.n(textInputEditText);
        }
        i7 i7Var = new i7(this);
        TextInputLayout textInputLayout = this.f29775o;
        if (textInputLayout != null) {
            textInputLayout.setOnClickListener(i7Var);
        }
        TextInputEditText textInputEditText2 = this.f29776p;
        if (textInputEditText2 != null) {
            textInputEditText2.setOnClickListener(i7Var);
        }
    }

    /* access modifiers changed from: private */
    public static final void j0(j7 j7Var, View view) {
        TextInputLayout textInputLayout = j7Var.f29775o;
        if (textInputLayout != null) {
            textInputLayout.setEnabled(false);
        }
        TextInputEditText textInputEditText = j7Var.f29776p;
        if (textInputEditText != null) {
            textInputEditText.setEnabled(false);
        }
        be.j.f20641h0.a(new b(j7Var));
    }

    private final void k0() {
        d1.j(this.G, d1.b.a.NumberSigned, (String) null, new c(this), new d(this), 2, (Object) null);
        TextInputEditText textInputEditText = this.E;
        if (textInputEditText != null) {
            textInputEditText.setTypeface(Typeface.MONOSPACE);
            textInputEditText.addTextChangedListener(new e(this, this.E, this.f29772l.f(), this.f29772l.b()));
        }
    }

    private final void l0() {
        d1.j(this.C, d1.b.a.NumberSigned, (String) null, new f(this), new g(this), 2, (Object) null);
        TextInputEditText textInputEditText = this.A;
        if (textInputEditText != null) {
            textInputEditText.setTypeface(Typeface.MONOSPACE);
            textInputEditText.addTextChangedListener(new h(this, this.A, this.f29772l.f(), this.f29772l.b()));
        }
    }

    private final void m0() {
        d1.j(this.T, d1.b.a.Text, (String) null, (Function1) null, (Function1) null, 14, (Object) null);
        TextView textView = this.P;
        if (textView != null) {
            textView.setText(this.Y);
        }
        TextInputEditText textInputEditText = this.R;
        if (textInputEditText != null) {
            v1.f28794a.n(textInputEditText);
        }
        h7 h7Var = new h7(this);
        TextInputLayout textInputLayout = this.Q;
        if (textInputLayout != null) {
            textInputLayout.setOnClickListener(h7Var);
        }
        TextInputEditText textInputEditText2 = this.R;
        if (textInputEditText2 != null) {
            textInputEditText2.setOnClickListener(h7Var);
        }
    }

    /* access modifiers changed from: private */
    public static final void n0(j7 j7Var, View view) {
        TextInputLayout textInputLayout = j7Var.Q;
        if (textInputLayout != null) {
            textInputLayout.setEnabled(false);
        }
        TextInputEditText textInputEditText = j7Var.R;
        if (textInputEditText != null) {
            textInputEditText.setEnabled(false);
        }
        k.f20644h0.a(new i(j7Var));
    }

    private final void o0() {
        d1.j(this.O, d1.b.a.Text, (String) null, new j(this), (Function1) null, 10, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void p0(d1 d1Var) {
        String str;
        Editable text;
        String obj;
        if (d1Var.b()) {
            EditText a10 = d1Var.a();
            Integer num = null;
            if (a10 == null || (text = a10.getText()) == null || (obj = text.toString()) == null) {
                str = null;
            } else {
                str = s.n1(obj).toString();
            }
            EditText a11 = d1Var.a();
            if (a11 != null) {
                num = Integer.valueOf(a11.getSelectionEnd());
            }
            if (str != null && num != null) {
                d1Var.h(this.f29784x.d(str, num.intValue()));
            }
        }
    }

    private final void q0() {
        UserInfo F2 = MfRAMService.R1().F2();
        if (F2 != null) {
            s0();
            r0(F2);
            u0(F2);
            t0(F2);
            w0(F2);
            v0();
        }
    }

    private final void r0(UserInfo userInfo) {
        TextInputEditText textInputEditText;
        if (p1.u(userInfo.getDocumentNumber()) && (textInputEditText = this.f29780t) != null) {
            textInputEditText.setText(userInfo.getDocumentNumber());
        }
    }

    private final void s0() {
        wf.i iVar;
        int i10;
        l0 w10 = w();
        wf.i iVar2 = null;
        if (w10 != null) {
            iVar = w10.A();
        } else {
            iVar = null;
        }
        UserInfo F2 = MfRAMService.R1().F2();
        if (F2 != null) {
            i10 = F2.getDocumentType();
        } else {
            i10 = 0;
        }
        a0 a0Var = a0.f40584a;
        if (iVar != null) {
            iVar2 = iVar;
        } else if (i10 != 0) {
            iVar2 = a0Var.a(i10);
        }
        a0Var.h(iVar2);
    }

    private final void t0(UserInfo userInfo) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.f29772l.f(), Locale.getDefault());
        if (userInfo.getDocumentExpiryDate() != -1) {
            Date date = new Date(userInfo.getDocumentExpiryDate() * ((long) 1000));
            TextInputEditText textInputEditText = this.E;
            if (textInputEditText != null) {
                textInputEditText.setText(simpleDateFormat.format(date));
            }
        }
    }

    private final void u0(UserInfo userInfo) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.f29772l.f(), Locale.getDefault());
        if (userInfo.getDocumentIssueDate() != -1) {
            Date date = new Date(userInfo.getDocumentIssueDate() * ((long) 1000));
            TextInputEditText textInputEditText = this.A;
            if (textInputEditText != null) {
                textInputEditText.setText(simpleDateFormat.format(date));
            }
        }
    }

    private final void v0() {
        wf.k kVar;
        int i10;
        l0 w10 = w();
        wf.k kVar2 = null;
        if (w10 != null) {
            kVar = w10.H();
        } else {
            kVar = null;
        }
        UserInfo F2 = MfRAMService.R1().F2();
        if (F2 != null) {
            i10 = F2.getDocumentIssuingAuthority();
        } else {
            i10 = 0;
        }
        a0 a0Var = a0.f40584a;
        if (kVar != null) {
            kVar2 = kVar;
        } else if (i10 != 0) {
            kVar2 = a0Var.b(i10);
        }
        a0Var.i(kVar2);
    }

    private final void w0(UserInfo userInfo) {
        TextInputEditText textInputEditText;
        if (p1.u(userInfo.getDocumentPlaceOfIssue()) && (textInputEditText = this.I) != null) {
            textInputEditText.setText(userInfo.getDocumentPlaceOfIssue());
        }
    }

    private final void x0(String str) {
        MfErrorView mfErrorView = this.X;
        if (mfErrorView != null) {
            mfErrorView.b(str);
        }
        i2.l(this.I);
    }

    private final void y0() {
        wf.i iVar;
        boolean z10;
        wf.i iVar2;
        l0 w10 = w();
        String str = null;
        if (w10 != null) {
            iVar = w10.A();
        } else {
            iVar = null;
        }
        if (iVar != null) {
            l0 w11 = w();
            if (w11 != null) {
                iVar2 = w11.A();
            } else {
                iVar2 = null;
            }
            if (iVar2 != a0.f40584a.c()) {
                TextInputEditText textInputEditText = this.f29780t;
                if (textInputEditText != null) {
                    textInputEditText.setText((CharSequence) null);
                }
                TextInputEditText textInputEditText2 = this.A;
                if (textInputEditText2 != null) {
                    textInputEditText2.setText((CharSequence) null);
                }
                TextInputEditText textInputEditText3 = this.E;
                if (textInputEditText3 != null) {
                    textInputEditText3.setText((CharSequence) null);
                }
                TextInputEditText textInputEditText4 = this.I;
                if (textInputEditText4 != null) {
                    textInputEditText4.setText((CharSequence) null);
                }
            }
        }
        wf.i c10 = a0.f40584a.c();
        TextInputEditText textInputEditText5 = this.f29776p;
        if (textInputEditText5 != null) {
            if (c10 != null) {
                str = c10.getLabel();
            }
            textInputEditText5.setText(str);
        }
        TextView textView = this.f29774n;
        if (textView != null) {
            int i10 = 0;
            if (c10 == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                i10 = 8;
            }
            textView.setVisibility(i10);
        }
        l0 w12 = w();
        if (w12 != null) {
            w12.H0(c10);
        }
    }

    private final void z0() {
        float f10;
        boolean z10;
        int i10;
        String str;
        a0 a0Var = a0.f40584a;
        wf.k d10 = a0Var.d();
        TextInputEditText textInputEditText = this.R;
        if (textInputEditText != null) {
            if (d10 != null) {
                str = d10.getLabel();
            } else {
                str = null;
            }
            textInputEditText.setText(str);
        }
        TextView textView = this.P;
        boolean z11 = true;
        if (textView != null) {
            if (d10 == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            textView.setVisibility(i10);
        }
        TextInputLayout textInputLayout = this.Q;
        if (textInputLayout != null) {
            if (a0Var.c() == null) {
                z11 = false;
            }
            textInputLayout.setEnabled(z11);
            if (z11) {
                f10 = 1.0f;
            } else {
                f10 = 0.5f;
            }
            textInputLayout.setAlpha(f10);
        }
        l0 w10 = w();
        if (w10 != null) {
            w10.O0(d10);
        }
    }

    public boolean I() {
        if (a0.f40584a.c() != null) {
            return super.I();
        }
        i2.l(this.f29776p);
        return false;
    }

    @NotNull
    public List<d1> O() {
        d1[] d1VarArr = new d1[6];
        boolean z10 = false;
        d1VarArr[0] = this.f29778r;
        d1VarArr[1] = this.f29783w;
        d1VarArr[2] = this.C;
        d1VarArr[3] = this.G;
        d1VarArr[4] = this.O;
        d1 d1Var = this.T;
        if (a0.f40584a.c() != null) {
            z10 = true;
        }
        if (!z10) {
            d1Var = null;
        }
        d1VarArr[5] = d1Var;
        return r.o(d1VarArr);
    }

    @NotNull
    public List<PYRUserDataUpdateType> S() {
        return r.m(PYRUserDataUpdateType.PYRUPD_DocumentType, PYRUserDataUpdateType.PYRUPD_DocumentNumber, PYRUserDataUpdateType.PYRUPD_DocumentIssueDateYear, PYRUserDataUpdateType.PYRUPD_DocumentIssueDateMonth, PYRUserDataUpdateType.PYRUPD_DocumentIssueDateDay, PYRUserDataUpdateType.PYRUPD_DocumentIssuingAuthority, PYRUserDataUpdateType.PYRUPD_DocumentPlaceOfIssue, PYRUserDataUpdateType.PYRUPD_DocumentExpiryDateYear, PYRUserDataUpdateType.PYRUPD_DocumentExpiryDateMonth, PYRUserDataUpdateType.PYRUPD_DocumentExpiryDateDay);
    }

    public boolean T() {
        boolean z10;
        if (!i0.D(this, false, 1, (Object) null)) {
            return false;
        }
        int i10 = 0;
        for (Object next : Authentication.validateDocumentInfoDates(n0.f40665a.l(w()), Configuration.generateNewRequestId()).getCriteria()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                r.t();
            }
            AcceptanceCriterion acceptanceCriterion = (AcceptanceCriterion) next;
            if (acceptanceCriterion.getType() == PYRAcceptanceCriterionType.PYRAC_AcceptanceCriterionTypeAccepted) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                x0(acceptanceCriterion.getError().getMessage());
                return false;
            }
            i10 = i11;
        }
        return true;
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        i0();
        h0();
        l0();
        k0();
        o0();
        m0();
        q0();
    }

    @NotNull
    public String q() {
        return "sn.r2d.documents";
    }

    public void s(boolean z10) {
        super.s(z10);
        if (z10) {
            sd.a.h(q());
            sd.c.f28159a.C(q());
            y0();
            z0();
        }
    }

    public void t() {
        a0.f40584a.g();
        super.t();
    }
}
