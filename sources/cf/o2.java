package cf;

import ae.r2;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.fragment.app.Fragment;
import d0.a;
import ld.f0;
import le.r;
import org.jetbrains.annotations.NotNull;
import we.o0;

public final class o2 extends s {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final r2 f29932e;

    public o2(@NotNull View view) {
        super(view);
        this.f29932e = r2.a(view);
    }

    /* access modifiers changed from: private */
    public static final void w(Fragment fragment, View view) {
        if (fragment != null) {
            f0.A0().r0();
        }
    }

    public void u(Fragment fragment) {
        String a10;
        r2 r2Var = this.f29932e;
        this.itemView.setBackground((Drawable) null);
        String d10 = p().d();
        if (d10 != null) {
            r2Var.f20143g.setVisibility(0);
            r2Var.f20143g.setText(d10);
        }
        r2Var.f20140d.setVisibility(0);
        r s10 = p().s();
        if (!(s10 == null || (a10 = s10.a()) == null)) {
            r2Var.f20141e.setVisibility(0);
            r2Var.f20141e.setImageDrawable(a.b(r2Var.f20141e.getContext(), o0.m(a10)));
        }
        if (p().q()) {
            r2Var.f20139c.setVisibility(0);
            r2Var.f20139c.setOnClickListener(new n2(fragment));
        }
    }
}
