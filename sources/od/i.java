package od;

import android.widget.TextView;
import cf.b0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import od.e;
import org.jetbrains.annotations.NotNull;

public final class i<T extends e> extends b<T> {

    /* renamed from: m  reason: collision with root package name */
    private Object f27598m;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(List list, e eVar, Object obj, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, eVar, (i10 & 4) != 0 ? null : obj, function1);
    }

    /* renamed from: M */
    public void onBindViewHolder(@NotNull b0 b0Var, int i10) {
        float f10;
        super.onBindViewHolder(b0Var, i10);
        e eVar = (e) getItem(i10);
        boolean z10 = !Intrinsics.a(eVar, this.f27598m);
        b0Var.itemView.setEnabled(z10);
        TextView n10 = b0Var.n();
        if (n10 != null) {
            n10.setText(eVar.getLabel());
            if (z10) {
                f10 = 1.0f;
            } else {
                f10 = 0.3f;
            }
            n10.setAlpha(f10);
        }
    }

    /* renamed from: R */
    public boolean H(@NotNull T t10, @NotNull T t11) {
        return Intrinsics.a(t10.getLabel(), t11.getLabel());
    }

    /* renamed from: S */
    public boolean I(@NotNull T t10, @NotNull CharSequence charSequence) {
        return s.U(t10.getLabel(), charSequence, true);
    }

    public final void T(Object obj) {
        this.f27598m = obj;
    }

    public i(@NotNull List<? extends T> list, T t10, Object obj, @NotNull Function1<? super T, Unit> function1) {
        super(list, t10, function1);
        this.f27598m = obj;
    }
}
