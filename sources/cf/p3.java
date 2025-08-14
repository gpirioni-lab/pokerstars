package cf;

import ae.n3;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.pokerstars.mf.w1;
import d0.a;
import le.n;
import le.r;
import org.jetbrains.annotations.NotNull;
import we.o0;

public final class p3 extends s {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final n3 f29948e;

    public p3(@NotNull View view) {
        super(view);
        this.f29948e = n3.a(view);
    }

    public void u(Fragment fragment) {
        boolean z10;
        String str;
        boolean z11;
        String a10;
        n3 n3Var = this.f29948e;
        r s10 = p().s();
        if (!(s10 == null || (a10 = s10.a()) == null)) {
            n3Var.f19914d.setVisibility(0);
            n3Var.f19914d.setImageDrawable(a.b(n3Var.f19914d.getContext(), o0.m(a10)));
        }
        String d10 = p().d();
        boolean z12 = true;
        if (d10 == null || r.E(d10)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            n3Var.f19916f.setVisibility(0);
            n3Var.f19916f.setText(p().d());
        }
        n a11 = p().a();
        if (a11 == null || (str = a11.d()) == null) {
            str = "";
        }
        if (str.length() > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            n3Var.f19912b.setVisibility(0);
        }
        n3Var.f19912b.setText(we.a.f28610a.c(str));
        String z13 = w1.z(p().p(), "title");
        if (z13 != null && !r.E(z13)) {
            z12 = false;
        }
        if (!z12) {
            n3Var.f19913c.setVisibility(0);
            n3Var.f19913c.setText(z13);
        }
    }
}
