package cf;

import android.view.View;
import androidx.core.content.a;
import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.views.ImageViewWithNudge;
import ld.k1;
import le.a0;
import le.n;
import org.jetbrains.annotations.NotNull;

public class v4 extends u4 {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final ImageViewWithNudge f30128g;

    public v4(@NotNull View view, @NotNull String str, @NotNull Fragment fragment) {
        super(view, str, fragment, false);
        ImageViewWithNudge imageViewWithNudge = (ImageViewWithNudge) view;
        this.f30128g = imageViewWithNudge;
        G(E());
        imageViewWithNudge.setSize(12);
        imageViewWithNudge.setAlignNudgeTopRight(true);
        imageViewWithNudge.setTopOffsetDp(10);
        imageViewWithNudge.setNudgeDrawable(a.getDrawable(view.getContext(), k1.badge_circle));
    }

    public boolean E() {
        throw null;
    }

    public final void G(boolean z10) {
        this.f30128g.setNudgeVisible(z10);
    }

    public void n(@NotNull a0 a0Var) {
        super.n(a0Var);
        n a10 = a0Var.a();
        if (a10 != null) {
            G(a10.f());
        }
    }
}
