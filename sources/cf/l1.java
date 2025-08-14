package cf;

import ae.j;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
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
import ld.m1;
import le.n;
import le.r;
import org.jetbrains.annotations.NotNull;
import tf.q;
import we.o0;

public final class l1 extends s {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final j f29815e;

    public l1(@NotNull View view) {
        super(view);
        this.f29815e = j.a(view);
    }

    private final void v(n nVar) {
        String d10 = nVar.d();
        String e10 = nVar.e();
        e1 q10 = z.f31853c.q();
        TextView textView = (TextView) this.itemView.findViewById(m1.f26674p3);
        if (textView == null) {
            return;
        }
        if (TextUtils.isEmpty(d10) || Intrinsics.a(SessionDescription.SUPPORTED_SDP_VERSION, d10) || Intrinsics.a(f1.l(0, q10, 1, 0, (q) null, false, 56, (Object) null), d10)) {
            textView.setBackgroundResource(0);
            return;
        }
        textView.setVisibility(0);
        textView.setText(d10);
        if (e10 != null && !TextUtils.isEmpty(e10)) {
            textView.setVisibility(0);
            textView.setBackground(a.b(textView.getContext(), o0.m(e10)));
        }
    }

    public void u(Fragment fragment) {
        boolean z10;
        String a10;
        j jVar = this.f29815e;
        String d10 = p().d();
        boolean z11 = true;
        if (d10 == null || d10.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            jVar.f19669e.setVisibility(0);
            jVar.f19669e.setText(p().d());
        }
        r s10 = p().s();
        if (!(s10 == null || (a10 = s10.a()) == null)) {
            jVar.f19668d.setVisibility(0);
            jVar.f19668d.setImageDrawable(a.b(jVar.f19668d.getContext(), o0.m(a10)));
        }
        n a11 = p().a();
        if (a11 != null && a11.f()) {
            v(a11);
        }
        if (p().c() != null) {
            JsonObject L = w1.L(y7.e().h(p().c()));
            d.h(this.itemView, L);
            if (L.has("title")) {
                d.h(jVar.f19667c, L.get("title"));
            }
            if (L.has(ProductAction.ACTION_DETAIL)) {
                d.h(jVar.f19667c, L.get(ProductAction.ACTION_DETAIL));
            }
            if (L.has("mainLayout")) {
                d.h(this.itemView, L.get("mainLayout"));
            }
        }
        View view = this.itemView;
        if (p().n() == null) {
            z11 = false;
        }
        view.setClickable(z11);
    }
}
