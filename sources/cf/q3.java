package cf;

import ae.j3;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.pokerstars.mf.w1;
import d0.a;
import le.n;
import le.r;
import org.jetbrains.annotations.NotNull;
import we.o0;

public final class q3 extends s {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final j3 f29971e;

    public q3(@NotNull View view) {
        super(view);
        this.f29971e = j3.a(view);
    }

    public void u(Fragment fragment) {
        boolean z10;
        String str;
        boolean z11;
        String a10;
        j3 j3Var = this.f29971e;
        r s10 = p().s();
        if (!(s10 == null || (a10 = s10.a()) == null)) {
            j3Var.f19715d.setVisibility(0);
            j3Var.f19715d.setImageDrawable(a.b(j3Var.f19715d.getContext(), o0.m(a10)));
        }
        String d10 = p().d();
        boolean z12 = true;
        if (d10 == null || r.E(d10)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            j3Var.f19717f.setVisibility(0);
            j3Var.f19717f.setText(p().d());
            j3Var.f19713b.setVisibility(0);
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
            j3Var.f19713b.setVisibility(0);
        }
        j3Var.f19713b.setText(we.a.f28610a.c(str));
        String z13 = w1.z(p().p(), "title");
        if (z13 != null && !r.E(z13)) {
            z12 = false;
        }
        if (!z12) {
            j3Var.f19714c.setVisibility(0);
            j3Var.f19714c.setText(z13);
        }
    }
}
