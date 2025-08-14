package wf;

import android.text.Editable;
import android.view.View;
import android.view.ViewParent;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.f1;
import com.google.android.material.textfield.TextInputLayout;
import com.pokerstars.mf.l8;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.r;
import we.a1;
import we.i1;
import we.k0;
import we.v1;

public final class d1 extends r0 {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final b f40616i = new b((DefaultConstructorMarker) null);

    /* renamed from: d  reason: collision with root package name */
    private EditText f40617d;

    /* renamed from: e  reason: collision with root package name */
    private TextInputLayout f40618e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private String f40619f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final a1 f40620g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final x0 f40621h;

    static final class a extends t implements Function2<Integer, Integer, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f40622l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ d1 f40623m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String str, d1 d1Var) {
            super(2);
            this.f40622l = str;
            this.f40623m = d1Var;
        }

        public final void a(int i10, int i11) {
            EditText a10;
            if (s.e0(this.f40622l).i(i10) && (a10 = this.f40623m.a()) != null) {
                v1.f28794a.o(a10);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) obj).intValue(), ((Number) obj2).intValue());
            return Unit.f39065a;
        }
    }

    public static final class b {

        public enum a {
            Number,
            NumberSigned,
            Decimal,
            Text,
            Address,
            Postcode,
            PostcodeNumeric,
            Name,
            Username,
            Password,
            Email,
            FiscalCode,
            DocumentNumber;

            /* renamed from: wf.d1$b$a$a  reason: collision with other inner class name */
            public /* synthetic */ class C0713a {

                /* renamed from: a  reason: collision with root package name */
                public static final /* synthetic */ int[] f40624a = null;

                /* JADX WARNING: Can't wrap try/catch for region: R(28:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|(2:25|26)|27|29) */
                /* JADX WARNING: Can't wrap try/catch for region: R(29:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|29) */
                /* JADX WARNING: Failed to process nested try/catch */
                /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
                /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
                /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0046 */
                /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0050 */
                /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x005a */
                /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0064 */
                /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x006e */
                /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0078 */
                /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
                /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
                /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
                /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
                static {
                    /*
                        wf.d1$b$a[] r0 = wf.d1.b.a.values()
                        int r0 = r0.length
                        int[] r0 = new int[r0]
                        wf.d1$b$a r1 = wf.d1.b.a.Number     // Catch:{ NoSuchFieldError -> 0x0010 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                        r2 = 1
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                    L_0x0010:
                        wf.d1$b$a r1 = wf.d1.b.a.NumberSigned     // Catch:{ NoSuchFieldError -> 0x0019 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                        r2 = 2
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                    L_0x0019:
                        wf.d1$b$a r1 = wf.d1.b.a.Decimal     // Catch:{ NoSuchFieldError -> 0x0022 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                        r2 = 3
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                    L_0x0022:
                        wf.d1$b$a r1 = wf.d1.b.a.Text     // Catch:{ NoSuchFieldError -> 0x002b }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                        r2 = 4
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
                    L_0x002b:
                        wf.d1$b$a r1 = wf.d1.b.a.Address     // Catch:{ NoSuchFieldError -> 0x0034 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                        r2 = 5
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
                    L_0x0034:
                        wf.d1$b$a r1 = wf.d1.b.a.Postcode     // Catch:{ NoSuchFieldError -> 0x003d }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                        r2 = 6
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
                    L_0x003d:
                        wf.d1$b$a r1 = wf.d1.b.a.PostcodeNumeric     // Catch:{ NoSuchFieldError -> 0x0046 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                        r2 = 7
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
                    L_0x0046:
                        wf.d1$b$a r1 = wf.d1.b.a.Name     // Catch:{ NoSuchFieldError -> 0x0050 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                        r2 = 8
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0050 }
                    L_0x0050:
                        wf.d1$b$a r1 = wf.d1.b.a.Username     // Catch:{ NoSuchFieldError -> 0x005a }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x005a }
                        r2 = 9
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x005a }
                    L_0x005a:
                        wf.d1$b$a r1 = wf.d1.b.a.Password     // Catch:{ NoSuchFieldError -> 0x0064 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
                        r2 = 10
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0064 }
                    L_0x0064:
                        wf.d1$b$a r1 = wf.d1.b.a.Email     // Catch:{ NoSuchFieldError -> 0x006e }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006e }
                        r2 = 11
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006e }
                    L_0x006e:
                        wf.d1$b$a r1 = wf.d1.b.a.FiscalCode     // Catch:{ NoSuchFieldError -> 0x0078 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                        r2 = 12
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
                    L_0x0078:
                        wf.d1$b$a r1 = wf.d1.b.a.DocumentNumber     // Catch:{ NoSuchFieldError -> 0x0082 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0082 }
                        r2 = 13
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0082 }
                    L_0x0082:
                        f40624a = r0
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: wf.d1.b.a.C0713a.<clinit>():void");
                }
            }

            public final int getInputType() {
                switch (C0713a.f40624a[ordinal()]) {
                    case 1:
                        return 2;
                    case 2:
                        return 4098;
                    case 3:
                        return 12290;
                    case 4:
                        return 1;
                    case 5:
                        return 532481;
                    case 6:
                    case 12:
                    case 13:
                        return 4240;
                    case 7:
                        return 3;
                    case 8:
                        return 8288;
                    case 9:
                        return 524432;
                    case 10:
                        return 128;
                    case 11:
                        return 32;
                    default:
                        throw new r();
                }
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class c extends ue.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d1 f40625a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function1<String, Unit> f40626b;

        c(d1 d1Var, Function1<? super String, Unit> function1) {
            this.f40625a = d1Var;
            this.f40626b = function1;
        }

        public void a(@NotNull String str) {
            TextInputLayout n10 = this.f40625a.n();
            if (n10 != null) {
                d1 d1Var = this.f40625a;
                d1Var.t(n10, d1Var.m(), true);
            }
            Function1<String, Unit> function1 = this.f40626b;
            if (function1 != null) {
                function1.invoke(str);
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d1(EditText editText, TextInputLayout textInputLayout, String str, a1 a1Var, x0 x0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(editText, textInputLayout, str, a1Var, (i10 & 16) != 0 ? new g() : x0Var);
    }

    public static /* synthetic */ void j(d1 d1Var, b.a aVar, String str, Function1 function1, Function1 function12, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "";
        }
        if ((i10 & 4) != 0) {
            function1 = null;
        }
        if ((i10 & 8) != 0) {
            function12 = null;
        }
        d1Var.i(aVar, str, function1, function12);
    }

    /* access modifiers changed from: private */
    public static final void k(Function1 function1, d1 d1Var, View view, boolean z10) {
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z10));
        }
        if (!z10) {
            d1Var.p();
        }
    }

    private final void s(TextInputLayout textInputLayout, boolean z10) {
        try {
            a1.f28614a.a(z10, f1.a(textInputLayout));
        } catch (Exception e10) {
            com.pokerstars.mf.d1.f(e10);
        }
    }

    public EditText a() {
        return this.f40617d;
    }

    public boolean c() {
        return r().length() == 0;
    }

    public final void h(@NotNull b1 b1Var) {
        EditText a10;
        y0 a11 = this.f40621h.a(this, b1Var);
        TextInputLayout textInputLayout = this.f40618e;
        if (textInputLayout != null) {
            t(textInputLayout, a11.a(), a11.b());
        }
        if (!b1Var.isValid() && (a10 = a()) != null) {
            a10.setHint(this.f40619f);
        }
    }

    public final void i(@NotNull b.a aVar, @NotNull String str, Function1<? super String, Unit> function1, Function1<? super Boolean, Unit> function12) {
        EditText a10 = a();
        if (a10 != null) {
            a10.setInputType(aVar.getInputType());
            a10.setTag(l8.f31330a.m(), str);
            a10.setFilters(this.f40620g.c());
            a10.addTextChangedListener(new c(this, function1));
            a10.setOnFocusChangeListener(new c1(function12, this));
        }
        TextInputLayout textInputLayout = this.f40618e;
        if (textInputLayout != null) {
            textInputLayout.setHint((CharSequence) this.f40619f);
            textInputLayout.setEndIconVisible(false);
        }
    }

    public final void l() {
        this.f40618e = null;
        q((EditText) null);
    }

    @NotNull
    public final String m() {
        return this.f40619f;
    }

    public final TextInputLayout n() {
        return this.f40618e;
    }

    @NotNull
    public final a1 o() {
        return this.f40620g;
    }

    public final b1 p() {
        if (!b()) {
            return null;
        }
        b1 f10 = f();
        h(f10);
        return f10;
    }

    public void q(EditText editText) {
        this.f40617d = editText;
    }

    @NotNull
    public final String r() {
        String str;
        Editable text;
        i1 i1Var = i1.f28685a;
        EditText a10 = a();
        if (a10 == null || (text = a10.getText()) == null || (str = text.toString()) == null) {
            str = "";
        }
        return i1Var.p(str, this.f40620g.getConfig().getPrefix());
    }

    public final void t(@NotNull TextInputLayout textInputLayout, @NotNull String str, boolean z10) {
        String str2;
        CharSequence error = textInputLayout.getError();
        textInputLayout.setHint((CharSequence) str);
        if (z10) {
            str2 = null;
        } else {
            str2 = StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
        }
        textInputLayout.setError(str2);
        if (!Intrinsics.a(textInputLayout.getError(), error)) {
            s(textInputLayout, z10);
        }
        textInputLayout.setExpandedHintEnabled(z10);
        EditText editText = textInputLayout.getEditText();
        if (editText != null) {
            editText.setHint((CharSequence) null);
        }
    }

    public final void u(@NotNull String str, boolean z10) {
        this.f40619f = str;
        TextInputLayout textInputLayout = this.f40618e;
        if (textInputLayout != null) {
            t(textInputLayout, str, z10);
        }
    }

    public d1(EditText editText, TextInputLayout textInputLayout, @NotNull String str, @NotNull a1 a1Var, @NotNull x0 x0Var) {
        super(editText, (t0) a1Var);
        EditText a10;
        this.f40617d = editText;
        this.f40618e = textInputLayout;
        this.f40619f = str;
        this.f40620g = a1Var;
        this.f40621h = x0Var;
        String prefix = a1Var.getConfig().getPrefix();
        if (!(prefix == null || (a10 = a()) == null)) {
            v1.f28794a.p(a10, new a(prefix, this));
        }
        TextInputLayout textInputLayout2 = this.f40618e;
        ViewParent parent = textInputLayout2 != null ? textInputLayout2.getParent() : null;
        if ((a1Var instanceof w0) && (parent instanceof ConstraintLayout)) {
            ((w0) a1Var).a(new k0(this.f40618e, (ConstraintLayout) parent));
        }
    }
}
