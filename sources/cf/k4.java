package cf;

import ae.c3;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mpsrv.Translation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.m1;
import le.a0;
import org.jetbrains.annotations.NotNull;
import uf.e;
import we.g0;

public class k4 extends u4 {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final c3 f29808g;

    static final class a extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f29809l = new a();

        a() {
            super(0);
        }

        public final void invoke() {
            e.f40058a.i();
        }
    }

    static final class b extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f29810l = new b();

        b() {
            super(0);
        }

        public final void invoke() {
            e.f40058a.i();
        }
    }

    public k4(@NotNull View view, String str, @NotNull Fragment fragment, boolean z10) {
        super(view, str, fragment, z10);
        this.f29808g = c3.a(view);
    }

    private final void J() {
        this.itemView.setOnClickListener((View.OnClickListener) null);
        c3 c3Var = this.f29808g;
        if (e.f40058a.d().a()) {
            sf.e.o(c3Var.f19321c, a.f29809l);
            sf.e.o(c3Var.f19322d, b.f29810l);
            c3Var.f19321c.setOnClickListener(new g4());
            c3Var.f19322d.setOnClickListener(new h4());
            return;
        }
        c3Var.f19321c.setOnClickListener(new i4());
        c3Var.f19322d.setOnClickListener(new j4());
    }

    /* access modifiers changed from: private */
    public static final void K(View view) {
        e.f40058a.n();
    }

    /* access modifiers changed from: private */
    public static final void L(View view) {
        e.f40058a.n();
    }

    /* access modifiers changed from: private */
    public static final void M(View view) {
        e.f40058a.n();
    }

    /* access modifiers changed from: private */
    public static final void N(View view) {
        e.f40058a.i();
    }

    public void n(@NotNull a0 a0Var) {
        int i10;
        super.n(a0Var);
        c3 c3Var = this.f29808g;
        if (Intrinsics.a(a0Var.v(), "panic")) {
            String A = w1.A(a0Var.p(), "title", TtmlNode.TAG_STYLE);
            String str = "";
            if (A == null) {
                A = str;
            }
            String A2 = w1.A(a0Var.p(), "image", TtmlNode.TAG_STYLE);
            if (A2 != null) {
                str = A2;
            }
            boolean p10 = w1.p(a0Var.p(), "reverse", false);
            g0.P(c3Var.f19322d, c3Var.f19321c, m1.bodyLayout, m1.navbar_icon_text, m1.navbar_icon_view, p10);
            d.h(c3Var.f19321c, y7.e().h(A));
            d.h(c3Var.f19322d, y7.e().h(str));
            J();
            if (a0Var.d() == null && Intrinsics.a(a0Var.v(), "panic")) {
                a0Var.k(Translation.translate("TXTCLI_24h_Lockout"));
            }
            c3Var.f19321c.setText(a0Var.d());
            TextView textView = c3Var.f19321c;
            if (p10) {
                i10 = 8388629;
            } else {
                i10 = 8388627;
            }
            textView.setGravity(i10);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k4(View view, String str, Fragment fragment, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, str, fragment, (i10 & 8) != 0 ? false : z10);
    }
}
