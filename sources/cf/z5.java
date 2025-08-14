package cf;

import android.graphics.Typeface;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.l8;
import com.pokerstars.mf.z2;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.m1;
import le.l0;
import org.jetbrains.annotations.NotNull;
import qe.e;
import we.f0;
import we.i2;
import we.p1;
import we.v1;
import wf.d1;
import wf.n0;
import wf.x;

public final class z5 extends i0 {

    /* renamed from: l  reason: collision with root package name */
    private final TextInputLayout f30359l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public final TextInputEditText f30360m;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public final e f30361n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final x f30362o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final wf.e f30363p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final String f30364q;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public final d1 f30365r;

    static final class a extends t implements Function1<String, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ z5 f30366l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(z5 z5Var) {
            super(1);
            this.f30366l = z5Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.f39065a;
        }

        public final void invoke(@NotNull String str) {
            z5 z5Var = this.f30366l;
            z5Var.Y(z5Var.f30365r);
        }
    }

    static final class b extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ z5 f30367l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(z5 z5Var) {
            super(1);
            this.f30367l = z5Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            TextInputEditText V = this.f30367l.f30360m;
            if (V != null) {
                V.setHint(z10 ? this.f30367l.f30361n.b() : "");
            }
        }
    }

    public static final class c extends we.x {

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ z5 f30368g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(z5 z5Var, TextInputEditText textInputEditText, String str, String str2) {
            super(textInputEditText, str, str2);
            this.f30368g = z5Var;
        }

        public void c(@NotNull String str, int i10) {
            try {
                l0 w10 = this.f30368g.w();
                if (w10 != null) {
                    w10.w0(this.f30368g.f30361n.a().parse(str));
                }
                n0.f40665a.o(this.f30368g.w());
            } catch (ParseException unused) {
                l0 w11 = this.f30368g.w();
                if (w11 != null) {
                    w11.w0((Date) null);
                }
            }
        }
    }

    static final class d extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ z5 f30369l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(z5 z5Var) {
            super(0);
            this.f30369l = z5Var;
        }

        public final void invoke() {
            f0.o(f0.f28664a, z2.r("TXTMOB_Date_of_Birth_is_locked", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), (String) null, (List) null, (Function0) null, false, this.f30369l.A(), 30, (Object) null);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public z5(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        View view2 = view;
        TextInputLayout textInputLayout = (TextInputLayout) view2.findViewById(m1.tilDateOfBirth);
        this.f30359l = textInputLayout;
        TextInputEditText textInputEditText = (TextInputEditText) view2.findViewById(m1.etDateOfBirth);
        this.f30360m = textInputEditText;
        e n10 = j4.f31247a.n();
        this.f30361n = n10;
        x xVar = new x(n10);
        this.f30362o = xVar;
        wf.e eVar = new wf.e();
        this.f30363p = eVar;
        String str2 = z2.r("TXTCLI_Date_of_Birth", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + " (" + n10.b() + ")";
        this.f30364q = str2;
        this.f30365r = new d1(textInputEditText, textInputLayout, str2, xVar, eVar);
    }

    /* access modifiers changed from: private */
    public final void Y(d1 d1Var) {
        Editable editable;
        if (d1Var.b()) {
            EditText a10 = d1Var.a();
            Integer num = null;
            if (a10 != null) {
                editable = a10.getText();
            } else {
                editable = null;
            }
            String obj = s.n1(String.valueOf(editable)).toString();
            EditText a11 = d1Var.a();
            if (a11 != null) {
                num = Integer.valueOf(a11.getSelectionEnd());
            }
            if (num != null) {
                d1Var.h(this.f30362o.d(obj, num.intValue()));
            }
        }
    }

    public boolean I() {
        String str;
        Editable text;
        TextInputEditText textInputEditText = this.f30360m;
        Date date = null;
        if (textInputEditText == null || (text = textInputEditText.getText()) == null) {
            str = null;
        } else {
            str = text.toString();
        }
        if (!p1.u(str)) {
            TextInputEditText textInputEditText2 = this.f30360m;
            if (textInputEditText2 != null) {
                textInputEditText2.setText("");
            }
            TextInputLayout textInputLayout = this.f30359l;
            if (textInputLayout != null) {
                R(textInputLayout, this.f30364q, true);
            }
        }
        l0 w10 = w();
        if (w10 != null) {
            date = w10.o();
        }
        if (p1.u(date)) {
            return super.I();
        }
        TextInputLayout textInputLayout2 = this.f30359l;
        if (textInputLayout2 != null) {
            textInputLayout2.requestFocus();
        }
        i2.f28687a.t(this.f30360m);
        return true;
    }

    @NotNull
    public List<d1> O() {
        return q.e(this.f30365r);
    }

    @NotNull
    public List<PYRUserDataUpdateType> S() {
        return r.m(PYRUserDataUpdateType.PYRUPD_DateOfBirthDay, PYRUserDataUpdateType.PYRUPD_DateOfBirthMonth, PYRUserDataUpdateType.PYRUPD_DateOfBirthYear);
    }

    public boolean T() {
        boolean z10;
        String str;
        TextInputEditText textInputEditText = this.f30360m;
        if (textInputEditText != null) {
            Editable text = textInputEditText.getText();
            if (text == null || r.E(text)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                Editable text2 = this.f30360m.getText();
                if (text2 != null) {
                    str = text2.toString();
                } else {
                    str = null;
                }
                if (!Intrinsics.a(str, this.f30361n.b())) {
                    l8.f31330a.x(this.f30360m);
                }
            }
        }
        boolean D = i0.D(this, false, 1, (Object) null);
        TextInputEditText textInputEditText2 = this.f30360m;
        if (textInputEditText2 != null) {
            textInputEditText2.setHint(this.f30361n.b());
        }
        return D;
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        TextInputLayout textInputLayout = this.f30359l;
        if (textInputLayout != null) {
            textInputLayout.setEndIconVisible(false);
        }
        this.f30365r.i(d1.b.a.NumberSigned, "dateOfBirth", new a(this), new b(this));
        TextInputEditText textInputEditText = this.f30360m;
        if (textInputEditText != null) {
            textInputEditText.setTypeface(Typeface.MONOSPACE);
            textInputEditText.addTextChangedListener(new c(this, this.f30360m, this.f30361n.f(), this.f30361n.b()));
        }
    }

    @NotNull
    public String q() {
        return "sn.r2d.dateofbirth";
    }

    public void s(boolean z10) {
        long j10;
        Date o10;
        TextInputLayout textInputLayout;
        super.s(z10);
        if (z10) {
            sd.a.h(q());
            sd.c.f28159a.C(q());
            TextInputEditText textInputEditText = this.f30360m;
            if (textInputEditText != null) {
                l8.f31330a.p(textInputEditText);
            }
            UserInfo F2 = MfRAMService.R1().F2();
            if (F2 != null) {
                j10 = F2.getDateOfBirth();
            } else {
                j10 = -1;
            }
            if (j10 != -1) {
                l0 w10 = w();
                if (w10 != null) {
                    w10.w0(new Date(j10 * ((long) 1000)));
                }
                TextInputEditText textInputEditText2 = this.f30360m;
                if (!(textInputEditText2 == null || (textInputLayout = this.f30359l) == null)) {
                    v1.f28794a.h((String) null, textInputLayout, textInputEditText2, new d(this));
                }
            }
            l0 w11 = w();
            if (w11 != null && (o10 = w11.o()) != null) {
                String format = new SimpleDateFormat(this.f30361n.f(), Locale.getDefault()).format(o10);
                TextInputEditText textInputEditText3 = this.f30360m;
                if (textInputEditText3 != null) {
                    textInputEditText3.setText(format);
                }
            }
        }
    }
}
