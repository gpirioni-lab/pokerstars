package ze;

import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.core.graphics.e;
import androidx.core.view.h0;
import androidx.core.view.n0;
import androidx.core.view.t2;
import androidx.core.view.v2;
import androidx.core.view.x2;
import com.pokerstars.mpbba.impl.activities.DialogActivityImpl;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import we.r1;

public final class g extends v2.b implements h0 {

    /* renamed from: a  reason: collision with root package name */
    private boolean f40859a;

    /* renamed from: b  reason: collision with root package name */
    private View f40860b;

    /* renamed from: c  reason: collision with root package name */
    private x2 f40861c;

    public g(@NotNull Window window) {
        super(1);
        t2.b(window, true ^ r1.b());
        if (Build.VERSION.SDK_INT <= 29) {
            window.setSoftInputMode(16);
        }
    }

    @NotNull
    public x2 onApplyWindowInsets(@NotNull View view, @NotNull x2 x2Var) {
        int i10;
        int i11;
        this.f40860b = view;
        this.f40861c = x2Var;
        if (this.f40859a) {
            i10 = x2.m.e();
        } else {
            i10 = x2.m.e() + x2.m.a();
        }
        e f10 = x2Var.f(i10);
        int i12 = f10.f4500a;
        if (DialogActivityImpl.isTopPaddingHandled) {
            i11 = 0;
        } else {
            i11 = f10.f4501b;
        }
        view.setPadding(i12, i11, f10.f4502c, f10.f4503d);
        return x2.f4850b;
    }

    public void onEnd(@NotNull v2 v2Var) {
        View view;
        if (this.f40859a && (v2Var.c() & x2.m.a()) != 0) {
            this.f40859a = false;
            if (this.f40861c != null && (view = this.f40860b) != null) {
                n0.i(view, this.f40861c);
            }
        }
    }

    public void onPrepare(@NotNull v2 v2Var) {
        if ((v2Var.c() & x2.m.a()) != 0) {
            this.f40859a = true;
        }
    }

    @NotNull
    public x2 onProgress(@NotNull x2 x2Var, @NotNull List<v2> list) {
        return x2Var;
    }
}
