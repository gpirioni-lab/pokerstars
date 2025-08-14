package cf;

import ae.x;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import le.n;
import org.jetbrains.annotations.NotNull;

public final class r1 extends s {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final x f30004e;

    public r1(@NotNull View view) {
        super(view);
        this.f30004e = x.a(view);
    }

    public void u(Fragment fragment) {
        x xVar = this.f30004e;
        String d10 = p().d();
        int i10 = 0;
        if (d10 != null) {
            if (!(!r.E(d10))) {
                d10 = null;
            }
            if (d10 != null) {
                xVar.f20304d.setVisibility(0);
                xVar.f20304d.setText(d10);
            }
        }
        n a10 = p().a();
        if (a10 != null) {
            ImageView imageView = xVar.f20302b;
            if (!a10.f()) {
                i10 = 4;
            }
            imageView.setVisibility(i10);
        }
    }
}
