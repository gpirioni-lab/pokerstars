package cf;

import ae.z3;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z;
import d0.a;
import kotlin.jvm.internal.Intrinsics;
import le.j;
import le.n;
import le.r;
import org.jetbrains.annotations.NotNull;
import tf.q;
import we.o0;

public class x1 extends s {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final z3 f30216e;

    public x1(@NotNull View view) {
        super(view);
        this.f30216e = z3.a(view);
    }

    public void u(Fragment fragment) {
        boolean z10;
        String a10;
        boolean z11;
        z3 z3Var = this.f30216e;
        String d10 = p().d();
        boolean z12 = true;
        if (d10 == null || d10.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            z3Var.f20420g.setVisibility(0);
            z3Var.f20420g.setText(p().d());
        }
        j o10 = p().o();
        if (o10 != null) {
            z3Var.f20415b.setVisibility(0);
            Context context = z3Var.f20415b.getContext();
            String f10 = o10.f();
            if (f10 == null) {
                f10 = "";
            }
            z3Var.f20415b.setBackground(a.b(context, o0.m(f10)));
            z3Var.f20416c.setVisibility(0);
            String g10 = o10.g();
            if (g10 != null) {
                z3Var.f20416c.setImageResource(o0.m(g10));
            }
            String e10 = o10.e();
            if (e10 == null || e10.length() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                z3Var.f20415b.setText(e10);
            }
        }
        r s10 = p().s();
        if (!(s10 == null || (a10 = s10.a()) == null)) {
            z3Var.f20418e.setVisibility(0);
            z3Var.f20418e.setImageDrawable(a.b(z3Var.f20418e.getContext(), o0.m(a10)));
        }
        n a11 = p().a();
        if (a11 != null && a11.f()) {
            v(a11);
        }
        if (p().c() != null) {
            JsonObject L = w1.L(y7.e().h(p().c()));
            d.h(this.itemView, L);
            if (L.has("title")) {
                d.h(z3Var.f20417d, L.get("title"));
            }
            if (L.has(ProductAction.ACTION_DETAIL)) {
                d.h(z3Var.f20417d, L.get(ProductAction.ACTION_DETAIL));
            }
            if (L.has("mainLayout")) {
                d.h(this.itemView, L.get("mainLayout"));
            }
        }
        View view = this.itemView;
        if (p().n() == null) {
            z12 = false;
        }
        view.setClickable(z12);
    }

    public void v(@NotNull n nVar) {
        boolean z10;
        String d10 = nVar.d();
        String e10 = nVar.e();
        e1 q10 = z.f31853c.q();
        z3 z3Var = this.f30216e;
        boolean z11 = true;
        if (d10 == null || d10.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 && !Intrinsics.a(SessionDescription.SUPPORTED_SDP_VERSION, d10) && !Intrinsics.a(f1.l(0, q10, 1, 0, (q) null, false, 56, (Object) null), d10)) {
            z3Var.f20417d.setVisibility(0);
            z3Var.f20417d.setText(d10);
        }
        if (!(e10 == null || e10.length() == 0)) {
            z11 = false;
        }
        if (!z11) {
            z3Var.f20417d.setVisibility(0);
            z3Var.f20417d.setBackground(a.b(z3Var.f20418e.getContext(), o0.m(e10)));
        }
    }
}
