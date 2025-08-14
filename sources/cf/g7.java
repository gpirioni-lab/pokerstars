package cf;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.w;
import cf.h0;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.l8;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.mpsrvConstants;
import ge.m;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.j1;
import ld.k1;
import ld.m1;
import le.l0;
import ln.m0;
import nn.p;
import nn.r;
import org.jetbrains.annotations.NotNull;
import sd.d;
import sk.u;
import we.i2;
import we.p1;
import we.z;
import wf.d1;
import wf.j0;
import wf.k0;
import wf.s;
import wf.x0;

public final class g7 extends h0 {
    @NotNull
    public static final a E = new a((DefaultConstructorMarker) null);
    @NotNull
    private final String A;
    @NotNull
    private final j0 B;
    @NotNull
    private final d1 C;
    private final boolean D;

    /* renamed from: n  reason: collision with root package name */
    private final ConstraintLayout f29623n;

    /* renamed from: o  reason: collision with root package name */
    private final TextView f29624o;

    /* renamed from: p  reason: collision with root package name */
    private final TextView f29625p;

    /* renamed from: q  reason: collision with root package name */
    private final ImageView f29626q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public final MaterialCardView f29627r;

    /* renamed from: s  reason: collision with root package name */
    private final TextInputLayout f29628s;

    /* renamed from: t  reason: collision with root package name */
    private final EditText f29629t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final String f29630u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final k0 f29631v;
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final d1 f29632w;

    /* renamed from: x  reason: collision with root package name */
    private final View f29633x;

    /* renamed from: y  reason: collision with root package name */
    private final TextInputLayout f29634y;

    /* renamed from: z  reason: collision with root package name */
    private final EditText f29635z;

    public static final class a {

        @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.casinog.views.viewholders.WidgetR2DPostcodeViewHolder$Companion$addTextChangedDebounceListener$1", f = "WidgetR2DPostcodeViewHolder.kt", l = {331}, m = "invokeSuspend")
        /* renamed from: cf.g7$a$a  reason: collision with other inner class name */
        static final class C0467a extends l implements Function2<r<? super CharSequence>, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f29636q;

            /* renamed from: r  reason: collision with root package name */
            private /* synthetic */ Object f29637r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ EditText f29638s;

            /* renamed from: cf.g7$a$a$a  reason: collision with other inner class name */
            static final class C0468a extends t implements Function0<Unit> {

                /* renamed from: l  reason: collision with root package name */
                final /* synthetic */ EditText f29639l;

                /* renamed from: m  reason: collision with root package name */
                final /* synthetic */ TextWatcher f29640m;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                C0468a(EditText editText, TextWatcher textWatcher) {
                    super(0);
                    this.f29639l = editText;
                    this.f29640m = textWatcher;
                }

                public final void invoke() {
                    this.f29639l.removeTextChangedListener(this.f29640m);
                }
            }

            /* renamed from: cf.g7$a$a$b */
            public static final class b implements TextWatcher {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ r f29641a;

                public b(r rVar) {
                    this.f29641a = rVar;
                }

                public void afterTextChanged(Editable editable) {
                }

                public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
                }

                public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
                    this.f29641a.k(charSequence);
                }
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0467a(EditText editText, kotlin.coroutines.d<? super C0467a> dVar) {
                super(2, dVar);
                this.f29638s = editText;
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                C0467a aVar = new C0467a(this.f29638s, dVar);
                aVar.f29637r = obj;
                return aVar;
            }

            public final Object invoke(@NotNull r<? super CharSequence> rVar, kotlin.coroutines.d<? super Unit> dVar) {
                return ((C0467a) create(rVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f29636q;
                if (i10 == 0) {
                    u.b(obj);
                    r rVar = (r) this.f29637r;
                    EditText editText = this.f29638s;
                    b bVar = new b(rVar);
                    editText.addTextChangedListener(bVar);
                    C0468a aVar = new C0468a(this.f29638s, bVar);
                    this.f29636q = 1;
                    if (p.a(rVar, aVar, this) == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.f39065a;
            }
        }

        @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.casinog.views.viewholders.WidgetR2DPostcodeViewHolder$Companion$addTextChangedDebounceListener$2", f = "WidgetR2DPostcodeViewHolder.kt", l = {}, m = "invokeSuspend")
        static final class b extends l implements Function2<CharSequence, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f29642q;

            /* renamed from: r  reason: collision with root package name */
            /* synthetic */ Object f29643r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ Function1<CharSequence, Unit> f29644s;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(Function1<? super CharSequence, Unit> function1, kotlin.coroutines.d<? super b> dVar) {
                super(2, dVar);
                this.f29644s = function1;
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                b bVar = new b(this.f29644s, dVar);
                bVar.f29643r = obj;
                return bVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object unused = d.f();
                if (this.f29642q == 0) {
                    u.b(obj);
                    this.f29644s.invoke((CharSequence) this.f29643r);
                    return Unit.f39065a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /* renamed from: l */
            public final Object invoke(CharSequence charSequence, kotlin.coroutines.d<? super Unit> dVar) {
                return ((b) create(charSequence, dVar)).invokeSuspend(Unit.f39065a);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final void b(EditText editText, m0 m0Var, Function1<? super CharSequence, Unit> function1) {
            on.h.D(on.h.G(on.h.o(on.h.e(new C0467a(editText, (kotlin.coroutines.d<? super C0467a>) null)), j4.f31247a.k()), new b(function1, (kotlin.coroutines.d<? super b>) null)), m0Var);
        }
    }

    public static final class b implements View.OnTouchListener {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final GestureDetector f29645a;

        public static final class a extends GestureDetector.SimpleOnGestureListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ g7 f29646a;

            a(g7 g7Var) {
                this.f29646a = g7Var;
            }

            private final void a(MotionEvent motionEvent) {
                m z10;
                if (motionEvent.getAction() == 0) {
                    we.i.e(we.i.f28681a, this.f29646a.f29627r, (a1) null, 2, (Object) null);
                    if (this.f29646a.T() && (z10 = this.f29646a.z()) != null) {
                        z10.d();
                    }
                }
            }

            public boolean onDoubleTap(@NotNull MotionEvent motionEvent) {
                a(motionEvent);
                return true;
            }

            public boolean onSingleTapConfirmed(@NotNull MotionEvent motionEvent) {
                a(motionEvent);
                return true;
            }
        }

        b(g7 g7Var) {
            Context context;
            Fragment u10 = g7Var.u();
            if (u10 != null) {
                context = u10.getContext();
            } else {
                context = null;
            }
            this.f29645a = new GestureDetector(context, new a(g7Var));
        }

        public boolean onTouch(@NotNull View view, @NotNull MotionEvent motionEvent) {
            this.f29645a.onTouchEvent(motionEvent);
            return true;
        }
    }

    static final class c extends t implements Function1<CharSequence, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ g7 f29647l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(g7 g7Var) {
            super(1);
            this.f29647l = g7Var;
        }

        public final void a(CharSequence charSequence) {
            this.f29647l.e0();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((CharSequence) obj);
            return Unit.f39065a;
        }
    }

    static final class d extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ g7 f29648l;

        static final class a extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f29649l = new a();

            a() {
                super(0);
            }

            public final void invoke() {
                sd.c.f28159a.A("postCode", d.a.kBEInputType_text);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(g7 g7Var) {
            super(1);
            this.f29648l = g7Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            if (z10) {
                this.f29648l.P(a.f29649l);
            }
        }
    }

    static final class e extends t implements Function1<CharSequence, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ g7 f29650l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(g7 g7Var) {
            super(1);
            this.f29650l = g7Var;
        }

        public final void a(CharSequence charSequence) {
            this.f29650l.e0();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((CharSequence) obj);
            return Unit.f39065a;
        }
    }

    static final class f extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final f f29651l = new f();

        f() {
            super(0);
        }

        public final void invoke() {
            sd.c.f28159a.w("INVALID_ADDRESS", "", mpsrvConstants.PYRErrorContextSignUp, "postCode");
        }
    }

    static final class g extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final g f29652l = new g();

        g() {
            super(0);
        }

        public final void invoke() {
            ke.a.f26474a.c();
        }
    }

    static final class h extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final h f29653l = new h();

        h() {
            super(0);
        }

        public final void invoke() {
            sd.c.f28159a.x("postCode", d.a.kBEInputType_text, "");
        }
    }

    public static final class i implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g7 f29654a;

        static final class a extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f29655l = new a();

            a() {
                super(0);
            }

            public final void invoke() {
                ke.a.f26474a.a();
            }
        }

        i(g7 g7Var) {
            this.f29654a = g7Var;
        }

        public void a(Object obj, Object obj2, Error error) {
            if (obj2 instanceof qe.i) {
                qe.i iVar = (qe.i) obj2;
                ne.d b10 = iVar.b();
                if (b10 != null) {
                    this.f29654a.k0(b10);
                }
                this.f29654a.c0(iVar.a());
                this.f29654a.f0(iVar.a());
            } else {
                Fragment u10 = this.f29654a.u();
                if (u10 != null) {
                    we.a1.f28614a.a(false, u10);
                }
                this.f29654a.c0((String) null);
                this.f29654a.f0((String) null);
            }
            z.b(a.f29655l);
        }
    }

    public g7(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        String str2;
        String str3;
        this.f29623n = (ConstraintLayout) view.findViewById(m1.mainLayout);
        this.f29624o = (TextView) view.findViewById(m1.tvManualAddressControlLabel);
        this.f29625p = (TextView) view.findViewById(m1.tvAddressResult);
        this.f29626q = (ImageView) view.findViewById(m1.ivIcon);
        this.f29627r = (MaterialCardView) view.findViewById(m1.cvAddressResult);
        TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(m1.tilPropertyNumber);
        this.f29628s = textInputLayout;
        EditText editText = (EditText) view.findViewById(m1.etPropertyNumber);
        this.f29629t = editText;
        if (i0()) {
            str2 = "TXTCLI_Street_Address";
        } else {
            str2 = "TXTMOB_Property_Number";
        }
        String r10 = z2.r(str2, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.f29630u = r10;
        k0 k0Var = new k0();
        this.f29631v = k0Var;
        this.f29632w = new d1(editText, textInputLayout, r10, k0Var, (x0) null, 16, (DefaultConstructorMarker) null);
        this.f29633x = view.findViewById(m1.vPropertyNumberAndPostcode);
        TextInputLayout textInputLayout2 = (TextInputLayout) view.findViewById(m1.tilPostcode);
        this.f29634y = textInputLayout2;
        EditText editText2 = (EditText) view.findViewById(m1.etPostcode);
        this.f29635z = editText2;
        if (h0()) {
            str3 = "Eircode";
        } else {
            str3 = z2.r("TXTWCL_Postcode", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        }
        String str4 = str3;
        this.A = str4;
        j0 j0Var = new j0();
        this.B = j0Var;
        this.C = new d1(editText2, textInputLayout2, str4, j0Var, (x0) null, 16, (DefaultConstructorMarker) null);
        this.D = j4.f31247a.H();
    }

    /* access modifiers changed from: private */
    public final void c0(String str) {
        l0 w10 = w();
        if (w10 != null) {
            w10.i0(str);
        }
    }

    /* access modifiers changed from: private */
    public static final void d0(g7 g7Var, View view) {
        sd.c.f28159a.q("manualAddress");
        ge.a U = g7Var.U();
        if (U != null) {
            U.e();
        }
    }

    /* access modifiers changed from: private */
    public final void e0() {
        c0((String) null);
        if (C(false)) {
            g0();
            return;
        }
        j0();
        MaterialCardView materialCardView = this.f29627r;
        if (materialCardView != null) {
            materialCardView.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public final void f0(String str) {
        boolean z10;
        int i10;
        String str2;
        Editable text;
        boolean z11;
        int i11;
        int i12;
        Editable text2;
        int i13 = 0;
        boolean z12 = true;
        if (str == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        m z13 = z();
        if (z13 != null) {
            z13.i(false);
        }
        MaterialCardView materialCardView = this.f29627r;
        if (materialCardView != null) {
            materialCardView.setEnabled(!z10);
        }
        int color = androidx.core.content.a.getColor(this.itemView.getContext(), j1.starsGreen);
        int color2 = androidx.core.content.a.getColor(this.itemView.getContext(), j1.error_red);
        int color3 = androidx.core.content.a.getColor(this.itemView.getContext(), j1.default_dialog_text_color);
        if (z10) {
            j0();
            P(f.f29651l);
        }
        Q(!z10);
        MaterialCardView materialCardView2 = this.f29627r;
        if (materialCardView2 != null) {
            EditText editText = this.f29635z;
            if (editText == null || (text2 = editText.getText()) == null || !(!r.E(text2))) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            materialCardView2.setVisibility(i11);
            if (z10) {
                i12 = color2;
            } else {
                i12 = color;
            }
            materialCardView2.setStrokeColor(i12);
        }
        MaterialCardView materialCardView3 = this.f29627r;
        if (materialCardView3 != null) {
            EditText editText2 = this.f29635z;
            if (editText2 == null || (text = editText2.getText()) == null || !(!r.E(text))) {
                z12 = false;
            }
            if (z12) {
                MaterialCardView materialCardView4 = this.f29627r;
                if (materialCardView4 != null) {
                    if (z10) {
                        color = color2;
                    }
                    materialCardView4.setStrokeColor(color);
                }
            } else {
                i13 = 8;
            }
            materialCardView3.setVisibility(i13);
        }
        if (!z10) {
            we.i.e(we.i.f28681a, this.f29627r, (a1) null, 2, (Object) null);
        }
        TextView textView = this.f29625p;
        if (textView != null) {
            if (!z10) {
                str2 = p1.C(str);
            } else if (h0()) {
                str2 = z2.r("TXTMOB_Invalid_Eircode_Please_check_y_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            } else {
                str2 = z2.r("TXTMOB_Invalid_Address_Please_check_y_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            }
            textView.setText(str2);
            if (!z10) {
                color2 = color3;
            }
            textView.setTextColor(color2);
        }
        ImageView imageView = this.f29626q;
        if (imageView != null) {
            Context context = imageView.getContext();
            if (z10) {
                i10 = k1.pkr_ic_invalid_address;
            } else {
                i10 = k1.pkr_ic_address_found;
            }
            imageView.setImageDrawable(androidx.core.content.a.getDrawable(context, i10));
        }
    }

    private final void g0() {
        String str;
        String str2;
        Editable text;
        Editable text2;
        EditText editText = this.f29635z;
        if (editText == null || (text2 = editText.getText()) == null) {
            str = null;
        } else {
            str = text2.toString();
        }
        EditText editText2 = this.f29629t;
        if (editText2 == null || (text = editText2.getText()) == null || (str2 = text.toString()) == null) {
            str2 = "";
        }
        boolean z10 = false;
        if (str != null && (!r.E(str))) {
            z10 = true;
        }
        if (z10) {
            z.b(g.f29652l);
            P(h.f29653l);
            m z11 = z();
            if (z11 != null) {
                z11.i(true);
            }
            s.f40719a.e(str, str2, (String) null, new i(this));
        }
    }

    private final boolean h0() {
        return sf.f.c(MfRAMService.R1().F2());
    }

    private final boolean i0() {
        return sf.f.d(MfRAMService.R1().F2());
    }

    private final void j0() {
        l0 w10 = w();
        if (w10 != null) {
            w10.j0((String) null);
            w10.k0((String) null);
            w10.j1((String) null);
            w10.M0((String) null);
            w10.g1((String) null);
            w10.k1((String) null);
            w10.e1((String) null);
        }
    }

    /* access modifiers changed from: private */
    public final void k0(ne.d dVar) {
        l0 w10 = w();
        if (w10 != null) {
            w10.k0(dVar.h());
            w10.g1(dVar.e());
            h0.a aVar = h0.f29689m;
            aVar.b(w10.W());
            w10.k1(dVar.b());
            aVar.a(w10.c0());
            w10.e1(dVar.d());
            w10.j0(dVar.c());
        }
    }

    private final boolean l0() {
        l0 w10 = w();
        String a10 = w10 != null ? w10.a() : null;
        return !(a10 == null || r.E(a10));
    }

    public boolean I() {
        String str;
        Editable text;
        if (this.D) {
            EditText editText = this.f29629t;
            if (editText == null || (text = editText.getText()) == null) {
                str = null;
            } else {
                str = text.toString();
            }
            if (!p1.u(str)) {
                EditText editText2 = this.f29629t;
                if (editText2 != null) {
                    editText2.requestFocus();
                }
                i2.f28687a.t(this.f29629t);
                return true;
            }
        }
        EditText editText3 = this.f29635z;
        if (editText3 != null) {
            editText3.requestFocus();
        }
        EditText editText4 = this.f29635z;
        if (editText4 != null) {
            editText4.setSelection(editText4.length());
        }
        i2.f28687a.t(this.f29635z);
        return true;
    }

    @NotNull
    public List<d1> O() {
        if (!this.D) {
            return q.e(this.C);
        }
        return r.m(this.f29632w, this.C);
    }

    public boolean T() {
        return i0.D(this, false, 1, (Object) null) && l0();
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        EditText editText;
        EditText editText2;
        int i11;
        super.m(jsonObject, i10);
        i2.f28687a.g(this.f29623n);
        TextView textView = this.f29624o;
        if (textView != null) {
            textView.setText(z2.r("TXTWCL_Enter_address_manually", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            textView.setOnClickListener(new f7(this));
        }
        MaterialCardView materialCardView = this.f29627r;
        if (materialCardView != null) {
            materialCardView.setOnTouchListener(new b(this));
        }
        TextInputLayout textInputLayout = this.f29628s;
        int i12 = 0;
        if (textInputLayout != null) {
            if (this.D) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            textInputLayout.setVisibility(i11);
        }
        View view = this.f29633x;
        if (view != null) {
            if (!this.D) {
                i12 = 8;
            }
            view.setVisibility(i12);
        }
        d1.j(this.f29632w, d1.b.a.Address, (String) null, (Function1) null, (Function1) null, 14, (Object) null);
        Fragment u10 = u();
        if (!(u10 == null || (editText2 = this.f29629t) == null)) {
            E.b(editText2, w.a(u10), new c(this));
        }
        d1.j(this.C, this.B.g(), "postCode", (Function1) null, new d(this), 4, (Object) null);
        Fragment u11 = u();
        if (u11 != null && (editText = this.f29635z) != null) {
            E.b(editText, w.a(u11), new e(this));
        }
    }

    public void s(boolean z10) {
        String U;
        super.s(z10);
        if (z10) {
            EditText editText = this.f29635z;
            if (editText != null) {
                l8.f31330a.p(editText);
            }
            l0 w10 = w();
            if (w10 != null && (U = w10.U()) != null) {
                EditText editText2 = this.f29635z;
                if (editText2 != null) {
                    editText2.setText(U.toUpperCase(Locale.ROOT));
                }
                g0();
            }
        }
    }

    public void t() {
        Editable editable;
        l0 w10;
        EditText editText = this.f29635z;
        if (editText != null) {
            editable = editText.getText();
        } else {
            editable = null;
        }
        String valueOf = String.valueOf(editable);
        if (p1.u(valueOf) && E() && (w10 = w()) != null) {
            w10.e1(valueOf);
        }
        super.t();
    }
}
