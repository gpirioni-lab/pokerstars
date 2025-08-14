package cf;

import ae.d0;
import android.view.View;
import androidx.fragment.app.Fragment;
import org.jetbrains.annotations.NotNull;

public final class s1 extends s {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final d0 f30045e;

    public s1(@NotNull View view) {
        super(view);
        this.f30045e = d0.a(view);
    }

    public void u(Fragment fragment) {
        boolean z10;
        d0 d0Var = this.f30045e;
        String d10 = p().d();
        if (d10 == null || r.E(d10)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            d0Var.f19341d.setVisibility(0);
            d0Var.f19341d.setText(p().d());
            return;
        }
        d0Var.f19339b.setVisibility(0);
    }
}
