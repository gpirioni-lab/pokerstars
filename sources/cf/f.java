package cf;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import ld.m1;
import org.jetbrains.annotations.NotNull;
import we.o0;

public abstract class f extends RecyclerView.f0 {

    /* renamed from: d  reason: collision with root package name */
    private final ImageView f29567d;

    public f(@NotNull View view) {
        super(view);
        this.f29567d = (ImageView) view.findViewById(m1.f26671f6);
    }

    public static /* synthetic */ void p(f fVar, Long l10, String str, Function1 function1, int i10, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 4) != 0) {
                function1 = null;
            }
            if ((i11 & 8) != 0) {
                i10 = 17;
            }
            fVar.n(l10, str, function1, i10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadImage");
    }

    public static /* synthetic */ void q(f fVar, Long l10, String str, Function1 function1, int i10, boolean z10, boolean z11, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 4) != 0) {
                function1 = null;
            }
            fVar.o(l10, str, function1, (i11 & 8) != 0 ? 17 : i10, (i11 & 16) != 0 ? false : z10, (i11 & 32) != 0 ? true : z11);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadImage");
    }

    public final ImageView m() {
        return this.f29567d;
    }

    /* access modifiers changed from: protected */
    public final void n(Long l10, String str, Function1<? super Boolean, Unit> function1, int i10) {
        o0.s(o0.f28741a, this.f29567d, str, o0.c(l10), function1, i10, false, false, 96, (Object) null);
    }

    /* access modifiers changed from: protected */
    public final void o(Long l10, String str, Function1<? super Boolean, Unit> function1, int i10, boolean z10, boolean z11) {
        o0.f28741a.r(this.f29567d, str, o0.c(l10), function1, i10, z10, z11);
    }

    public void r(boolean z10) {
    }
}
