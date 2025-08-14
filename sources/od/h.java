package od;

import android.widget.TextView;
import cf.b0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import le.n0;
import org.jetbrains.annotations.NotNull;
import we.a;

public final class h extends b<n0> {

    /* renamed from: m  reason: collision with root package name */
    private final boolean f27597m = true;

    public h(@NotNull List<n0> list, n0 n0Var, @NotNull Function1<? super n0, Unit> function1) {
        super(list, n0Var, function1);
    }

    /* access modifiers changed from: protected */
    public boolean K() {
        return this.f27597m;
    }

    /* renamed from: M */
    public void onBindViewHolder(@NotNull b0 b0Var, int i10) {
        super.onBindViewHolder(b0Var, i10);
        n0 n0Var = (n0) getItem(i10);
        TextView n10 = b0Var.n();
        if (n10 != null) {
            n10.setText(n0Var.c());
        }
    }

    /* renamed from: R */
    public boolean H(@NotNull n0 n0Var, @NotNull n0 n0Var2) {
        return Intrinsics.a(n0Var.a(), n0Var2.a());
    }

    /* renamed from: S */
    public boolean I(@NotNull n0 n0Var, @NotNull CharSequence charSequence) {
        String str;
        String c10 = n0Var.c();
        String str2 = "";
        if (c10 == null || (str = a.f28610a.i(c10)) == null) {
            str = str2;
        }
        String a10 = n0Var.a();
        if (a10 != null) {
            str2 = a10;
        }
        if (s.U(str, charSequence, true) || s.U(str2, charSequence, true)) {
            return true;
        }
        return false;
    }
}
