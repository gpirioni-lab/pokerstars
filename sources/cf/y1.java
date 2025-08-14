package cf;

import ae.z3;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.pokerstars.casinog.views.ImageViewWithTopRightNudge;
import d0.a;
import le.n;
import org.jetbrains.annotations.NotNull;
import we.o0;

public class y1 extends x1 {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final z3 f30256f;

    public y1(@NotNull View view) {
        super(view);
        this.f30256f = z3.a(view);
    }

    public void v(@NotNull n nVar) {
        boolean z10;
        Drawable drawable;
        String e10 = nVar.e();
        ImageViewWithTopRightNudge imageViewWithTopRightNudge = this.f30256f.f20418e;
        boolean z11 = false;
        if (e10 == null || e10.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        imageViewWithTopRightNudge.setNudgeVisible(!z10);
        ImageViewWithTopRightNudge imageViewWithTopRightNudge2 = this.f30256f.f20418e;
        if (e10 == null || e10.length() == 0) {
            z11 = true;
        }
        if (!z11) {
            drawable = a.b(this.f30256f.f20418e.getContext(), o0.m(e10));
        } else {
            drawable = null;
        }
        imageViewWithTopRightNudge2.setNudgeDrawable(drawable);
    }
}
