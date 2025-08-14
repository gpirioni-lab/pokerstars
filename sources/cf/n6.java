package cf;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.l8;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.PYRUserDataUpdateType;
import com.pokerstars.mpsrv.UserInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.m1;
import le.l0;
import org.jetbrains.annotations.NotNull;
import wf.d1;
import wf.m0;
import wf.s0;
import wf.x0;

public final class n6 extends y6 {

    /* renamed from: l  reason: collision with root package name */
    private final TextInputLayout f29910l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public final TextInputEditText f29911m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final String f29912n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final m0 f29913o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final d1 f29914p;

    /* renamed from: q  reason: collision with root package name */
    private final TextInputLayout f29915q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public final TextInputEditText f29916r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final String f29917s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final m0 f29918t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final d1 f29919u;

    static final class a extends t implements Function1<String, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ n6 f29920l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(n6 n6Var) {
            super(1);
            this.f29920l = n6Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.f39065a;
        }

        public final void invoke(@NotNull String str) {
            l0 w10 = this.f29920l.w();
            if (w10 != null) {
                w10.K0(str);
            }
        }
    }

    static final class b extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ n6 f29921l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(n6 n6Var) {
            super(1);
            this.f29921l = n6Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:3:0x000b, code lost:
            r5 = r5.getText();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(boolean r5) {
            /*
                r4 = this;
                if (r5 != 0) goto L_0x0028
                cf.n6 r5 = r4.f29921l
                com.google.android.material.textfield.TextInputEditText r5 = r5.f29911m
                r0 = 0
                if (r5 == 0) goto L_0x0016
                android.text.Editable r5 = r5.getText()
                if (r5 == 0) goto L_0x0016
                java.lang.String r5 = r5.toString()
                goto L_0x0017
            L_0x0016:
                r5 = r0
            L_0x0017:
                boolean r5 = we.p1.u(r5)
                if (r5 != 0) goto L_0x0028
                com.pokerstars.mf.l8 r5 = com.pokerstars.mf.l8.f31330a
                java.lang.String r1 = "FIELD_CANNOT_BE_EMPTY"
                java.lang.String r2 = "signUp"
                java.lang.String r3 = "firstName"
                r5.w(r1, r0, r2, r3)
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: cf.n6.b.invoke(boolean):void");
        }
    }

    static final class c extends t implements Function1<String, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ n6 f29922l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(n6 n6Var) {
            super(1);
            this.f29922l = n6Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.f39065a;
        }

        public final void invoke(@NotNull String str) {
            l0 w10 = this.f29922l.w();
            if (w10 != null) {
                w10.P0(str);
            }
        }
    }

    static final class d extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ n6 f29923l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(n6 n6Var) {
            super(1);
            this.f29923l = n6Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:3:0x000b, code lost:
            r5 = r5.getText();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(boolean r5) {
            /*
                r4 = this;
                if (r5 != 0) goto L_0x0028
                cf.n6 r5 = r4.f29923l
                com.google.android.material.textfield.TextInputEditText r5 = r5.f29916r
                r0 = 0
                if (r5 == 0) goto L_0x0016
                android.text.Editable r5 = r5.getText()
                if (r5 == 0) goto L_0x0016
                java.lang.String r5 = r5.toString()
                goto L_0x0017
            L_0x0016:
                r5 = r0
            L_0x0017:
                boolean r5 = we.p1.u(r5)
                if (r5 != 0) goto L_0x0028
                com.pokerstars.mf.l8 r5 = com.pokerstars.mf.l8.f31330a
                java.lang.String r1 = "FIELD_CANNOT_BE_EMPTY"
                java.lang.String r2 = "signUp"
                java.lang.String r3 = "lastName"
                r5.w(r1, r0, r2, r3)
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: cf.n6.d.invoke(boolean):void");
        }
    }

    public n6(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(m1.tilFirstName);
        this.f29910l = textInputLayout;
        TextInputEditText textInputEditText = (TextInputEditText) view.findViewById(m1.etFirstName);
        this.f29911m = textInputEditText;
        String r10 = z2.r("TXTCLI_First_Name", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.f29912n = r10;
        m0 m0Var = new m0(s0.NameFirst);
        this.f29913o = m0Var;
        this.f29914p = new d1(textInputEditText, textInputLayout, r10, m0Var, (x0) null, 16, (DefaultConstructorMarker) null);
        TextInputLayout textInputLayout2 = (TextInputLayout) view.findViewById(m1.tilLastName);
        this.f29915q = textInputLayout2;
        TextInputEditText textInputEditText2 = (TextInputEditText) view.findViewById(m1.etLastName);
        this.f29916r = textInputEditText2;
        String r11 = z2.r("TXTCLI_Last_Name", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.f29917s = r11;
        m0 m0Var2 = new m0(s0.NameLast);
        this.f29918t = m0Var2;
        this.f29919u = new d1(textInputEditText2, textInputLayout2, r11, m0Var2, (x0) null, 16, (DefaultConstructorMarker) null);
    }

    @NotNull
    public List<d1> O() {
        return r.m(this.f29914p, this.f29919u);
    }

    @NotNull
    public List<PYRUserDataUpdateType> S() {
        return r.m(PYRUserDataUpdateType.PYRUPD_NameFirst, PYRUserDataUpdateType.PYRUPD_NameLast);
    }

    public boolean T() {
        return i0.D(this, false, 1, (Object) null);
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        String str;
        super.m(jsonObject, i10);
        d1 d1Var = this.f29914p;
        d1.b.a aVar = d1.b.a.Name;
        d1Var.i(aVar, "firstName", new a(this), new b(this));
        this.f29919u.i(aVar, "lastName", new c(this), new d(this));
        UserInfo F2 = MfRAMService.R1().F2();
        String str2 = null;
        if (!(this.f29910l == null || this.f29911m == null)) {
            if (F2 != null) {
                str = F2.getFirstName();
            } else {
                str = null;
            }
            U(str, this.f29910l, this.f29911m);
        }
        if (this.f29915q != null && this.f29916r != null) {
            if (F2 != null) {
                str2 = F2.getLastName();
            }
            U(str2, this.f29915q, this.f29916r);
        }
    }

    @NotNull
    public String q() {
        return "sn.r2d.fullname";
    }

    public void s(boolean z10) {
        String I;
        TextInputEditText textInputEditText;
        String D;
        TextInputEditText textInputEditText2;
        String str;
        TextInputEditText textInputEditText3;
        super.s(z10);
        if (z10) {
            sd.a.h(q());
            sd.c.f28159a.C(q());
            TextInputEditText textInputEditText4 = this.f29911m;
            if (!(textInputEditText4 == null || (textInputEditText3 = this.f29916r) == null)) {
                l8.f31330a.p(textInputEditText4, textInputEditText3);
            }
            UserInfo F2 = MfRAMService.R1().F2();
            String str2 = null;
            if (!(this.f29910l == null || this.f29911m == null)) {
                if (F2 != null) {
                    str = F2.getFirstName();
                } else {
                    str = null;
                }
                U(str, this.f29910l, this.f29911m);
            }
            if (!(this.f29915q == null || this.f29916r == null)) {
                if (F2 != null) {
                    str2 = F2.getLastName();
                }
                U(str2, this.f29915q, this.f29916r);
            }
            l0 w10 = w();
            if (!(w10 == null || (D = w10.D()) == null || (textInputEditText2 = this.f29911m) == null)) {
                textInputEditText2.setText(D);
            }
            l0 w11 = w();
            if (w11 != null && (I = w11.I()) != null && (textInputEditText = this.f29916r) != null) {
                textInputEditText.setText(I);
            }
        }
    }
}
