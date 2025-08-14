package ze;

import ae.b4;
import android.content.Context;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.x1;
import com.pokerstars.mf.y7;
import org.jetbrains.annotations.NotNull;
import we.i;

public final class v extends FrameLayout {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final b4 f40900a = b4.c(LayoutInflater.from(getContext()), this, true);

    /* renamed from: b  reason: collision with root package name */
    private x1 f40901b;

    public v(@NotNull Context context) {
        super(context);
        a(false);
    }

    private final void a(boolean z10) {
        String str;
        if (z10) {
            str = "@quick-limit-selected-style";
        } else {
            str = "@quick-limit-deselected-style";
        }
        d.K(this, w1.L(y7.e().h(str)));
    }

    public final void b() {
        a(false);
    }

    public final void c() {
        a(true);
        i.e(i.f28681a, this.f40900a.b(), (a1) null, 2, (Object) null);
    }

    public final x1 getLimit() {
        return this.f40901b;
    }

    public final void setLimit(x1 x1Var) {
        this.f40901b = x1Var;
    }

    public final void setup(@NotNull x1 x1Var) {
        this.f40901b = x1Var;
        this.f40900a.f19282c.setText(x1Var.a());
    }
}
