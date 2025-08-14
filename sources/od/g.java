package od;

import android.widget.TextView;
import cf.b0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import le.k0;
import org.jetbrains.annotations.NotNull;
import we.a;

public final class g extends b<k0> {

    /* renamed from: m  reason: collision with root package name */
    private final boolean f27596m = true;

    public g(@NotNull List<k0> list, k0 k0Var, @NotNull Function1<? super k0, Unit> function1) {
        super(list, k0Var, function1);
    }

    /* access modifiers changed from: protected */
    public boolean K() {
        return this.f27596m;
    }

    /* renamed from: M */
    public void onBindViewHolder(@NotNull b0 b0Var, int i10) {
        super.onBindViewHolder(b0Var, i10);
        k0 k0Var = (k0) getItem(i10);
        TextView n10 = b0Var.n();
        if (n10 != null) {
            n10.setText(k0Var.b());
        }
    }

    /* renamed from: R */
    public boolean H(@NotNull k0 k0Var, @NotNull k0 k0Var2) {
        return Intrinsics.a(k0Var.a(), k0Var2.a());
    }

    /* renamed from: S */
    public boolean I(@NotNull k0 k0Var, @NotNull CharSequence charSequence) {
        String i10 = a.f28610a.i(k0Var.b());
        String a10 = k0Var.a();
        if (s.U(i10, charSequence, true) || s.U(a10, charSequence, true)) {
            return true;
        }
        return false;
    }
}
