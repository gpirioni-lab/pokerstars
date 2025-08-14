package cf;

import ae.m3;
import android.view.View;
import androidx.fragment.app.Fragment;
import d0.a;
import le.n;
import le.r;
import org.jetbrains.annotations.NotNull;
import we.o0;

public final class w4 extends s {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final m3 f30180e;

    public w4(@NotNull View view) {
        super(view);
        this.f30180e = m3.a(view);
    }

    public void u(Fragment fragment) {
        boolean z10;
        String str;
        String a10;
        m3 m3Var = this.f30180e;
        r s10 = p().s();
        if (!(s10 == null || (a10 = s10.a()) == null)) {
            m3Var.f19866c.setVisibility(0);
            m3Var.f19866c.setImageDrawable(a.b(m3Var.f19866c.getContext(), o0.m(a10)));
        }
        String d10 = p().d();
        boolean z11 = true;
        if (d10 == null || r.E(d10)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            m3Var.f19868e.setVisibility(0);
            m3Var.f19868e.setText(p().d());
            m3Var.f19865b.setVisibility(0);
        }
        n a11 = p().a();
        if (a11 == null || (str = a11.d()) == null) {
            str = "";
        }
        if (str.length() <= 0) {
            z11 = false;
        }
        if (z11) {
            m3Var.f19865b.setVisibility(0);
        }
        m3Var.f19865b.setText(we.a.f28610a.c(str));
    }
}
