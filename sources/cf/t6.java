package cf;

import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfInfoLabelView;
import com.pokerstars.casinog.views.MfQuickLimitAmountsView;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.LimitInfo;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.m1;
import org.jetbrains.annotations.NotNull;
import tf.q;
import we.f0;
import we.h1;
import we.i2;
import we.v1;
import wf.b1;
import wf.d1;
import wf.g;
import wf.g0;
import wf.l;
import wf.m;
import wf.y0;

public abstract class t6 extends i0 {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f30062r = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private static final DecimalFormat f30063s = new DecimalFormat("0.##");

    /* renamed from: l  reason: collision with root package name */
    private final MfInfoLabelView f30064l;

    /* renamed from: m  reason: collision with root package name */
    private final TextInputLayout f30065m;

    /* renamed from: n  reason: collision with root package name */
    private final TextInputEditText f30066n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final l f30067o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final d1 f30068p;

    /* renamed from: q  reason: collision with root package name */
    private final MfQuickLimitAmountsView f30069q;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final boolean b(EditText editText) {
            return editText.getInputType() == 0;
        }
    }

    private final class b extends g {

        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f30071a;

            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            static {
                /*
                    wf.b1[] r0 = wf.b1.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    wf.b1 r1 = wf.b1.Min     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    wf.b1 r1 = wf.b1.Max     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    f30071a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: cf.t6.b.a.<clinit>():void");
            }
        }

        public b() {
        }

        @NotNull
        public y0 a(@NotNull d1 d1Var, @NotNull b1 b1Var) {
            int i10 = a.f30071a[b1Var.ordinal()];
            if (i10 == 1) {
                t6 t6Var = t6.this;
                return new y0(false, z2.r("TXTMOB_Min_limitX_N0", t6Var.V(t6Var.Y(), t6.this.d0().getConfig().b()), (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
            } else if (i10 != 2) {
                return super.a(d1Var, b1Var);
            } else {
                t6 t6Var2 = t6.this;
                return new y0(false, z2.r("TXTMOB_Max_limitX_N0", t6Var2.V(t6Var2.Y(), t6.this.d0().getConfig().a()), (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
            }
        }
    }

    static final class c extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ t6 f30072l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(t6 t6Var) {
            super(1);
            this.f30072l = t6Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            TextInputEditText W = this.f30072l.W();
            if (W != null) {
                v1.f28794a.q(W);
            }
        }
    }

    public static final class d extends h1 {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ t6 f30073d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(t6 t6Var, TextInputEditText textInputEditText, e eVar) {
            super(textInputEditText, eVar);
            this.f30073d = t6Var;
        }

        public void b(@NotNull String str) {
            String r10 = this.f30073d.c0().r();
            this.f30073d.f0(p.k(r10));
            MfQuickLimitAmountsView b02 = this.f30073d.b0();
            if (b02 != null) {
                b02.e(r10);
            }
        }
    }

    static final class e extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ t6 f30074l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(t6 t6Var) {
            super(0);
            this.f30074l = t6Var;
        }

        public final String invoke() {
            return this.f30074l.d0().getConfig().getPrefix();
        }
    }

    static final class f extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ t6 f30075l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f30076m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(t6 t6Var, String str) {
            super(0);
            this.f30075l = t6Var;
            this.f30076m = str;
        }

        public final void invoke() {
            this.f30075l.i0(this.f30076m);
        }
    }

    public t6(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f30064l = (MfInfoLabelView) view.findViewById(m1.infoLabelView);
        TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(m1.tilLimit);
        this.f30065m = textInputLayout;
        TextInputEditText textInputEditText = (TextInputEditText) view.findViewById(m1.etLimit);
        this.f30066n = textInputEditText;
        l lVar = new l(a0());
        this.f30067o = lVar;
        this.f30068p = new d1(textInputEditText, textInputLayout, Z(), lVar, new b());
        this.f30069q = (MfQuickLimitAmountsView) view.findViewById(m1.quick_amounts);
    }

    /* access modifiers changed from: private */
    public final void i0(String str) {
        f0.o(f0.f28664a, z2.r("TXTMOB_Limit_is_locked", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), str, (List) null, (Function0) null, false, A(), 28, (Object) null);
    }

    public boolean I() {
        if (!this.f30068p.c()) {
            return super.I();
        }
        TextInputLayout textInputLayout = this.f30065m;
        if (textInputLayout != null) {
            textInputLayout.requestFocus();
        }
        i2.f28687a.t(this.f30066n);
        return true;
    }

    @NotNull
    public List<d1> O() {
        return q.e(this.f30068p);
    }

    public boolean T() {
        return i0.D(this, false, 1, (Object) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String V(LimitInfo limitInfo, BigDecimal bigDecimal) {
        long j10;
        String str;
        if (bigDecimal != null) {
            j10 = g0.f40636a.k(bigDecimal);
        } else {
            j10 = 0;
        }
        long j11 = j10;
        e1.a aVar = e1.Companion;
        if (limitInfo != null) {
            str = limitInfo.getCurrency();
        } else {
            str = null;
        }
        return f1.l(j11, aVar.a(str), 2, 0, (q) null, false, 56, (Object) null);
    }

    /* access modifiers changed from: protected */
    public final TextInputEditText W() {
        return this.f30066n;
    }

    /* access modifiers changed from: protected */
    public final MfInfoLabelView X() {
        return this.f30064l;
    }

    public abstract LimitInfo Y();

    @NotNull
    public abstract String Z();

    @NotNull
    public abstract m a0();

    /* access modifiers changed from: protected */
    public final MfQuickLimitAmountsView b0() {
        return this.f30069q;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final d1 c0() {
        return this.f30068p;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final l d0() {
        return this.f30067o;
    }

    /* access modifiers changed from: protected */
    public final void e0(@NotNull String str) {
        TextInputEditText textInputEditText;
        TextInputLayout textInputLayout = this.f30065m;
        if (textInputLayout != null && (textInputEditText = this.f30066n) != null) {
            v1.f28794a.h((String) null, textInputLayout, textInputEditText, new f(this, str));
        }
    }

    public abstract void f0(BigDecimal bigDecimal);

    /* access modifiers changed from: protected */
    public final void g0(@NotNull String str) {
        TextInputEditText textInputEditText = this.f30066n;
        if (textInputEditText != null) {
            textInputEditText.setText(str);
            v1.f28794a.o(textInputEditText);
        }
    }

    /* access modifiers changed from: protected */
    public final void h0(@NotNull BigDecimal bigDecimal) {
        g0(f30063s.format(bigDecimal));
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        MfInfoLabelView mfInfoLabelView = this.f30064l;
        if (mfInfoLabelView != null) {
            mfInfoLabelView.setVisibility(8);
        }
        MfQuickLimitAmountsView mfQuickLimitAmountsView = this.f30069q;
        if (mfQuickLimitAmountsView != null) {
            mfQuickLimitAmountsView.setVisibility(8);
        }
        d1.j(this.f30068p, d1.b.a.NumberSigned, (String) null, (Function1) null, new c(this), 6, (Object) null);
        TextInputEditText textInputEditText = this.f30066n;
        if (textInputEditText != null) {
            textInputEditText.addTextChangedListener(new d(this, textInputEditText, new e(this)));
        }
    }

    public void s(boolean z10) {
        super.s(z10);
        if (z10) {
            TextInputEditText textInputEditText = this.f30066n;
            boolean z11 = true;
            if (textInputEditText == null || !f30062r.b(textInputEditText)) {
                z11 = false;
            }
            if (z11) {
                i2.l(this.f30066n);
            }
        }
    }
}
