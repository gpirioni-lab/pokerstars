package od;

import android.text.Spannable;
import android.widget.TextView;
import cf.b0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import le.j0;
import org.jetbrains.annotations.NotNull;
import we.a;

public final class f extends b<j0> {
    public f(@NotNull List<j0> list, j0 j0Var, @NotNull Function1<? super j0, Unit> function1) {
        super(list, j0Var, function1);
    }

    /* renamed from: M */
    public void onBindViewHolder(@NotNull b0 b0Var, int i10) {
        super.onBindViewHolder(b0Var, i10);
        j0 j0Var = (j0) getItem(i10);
        TextView n10 = b0Var.n();
        if (n10 != null) {
            Spannable b10 = a.b(j0Var.c());
            String d10 = j0Var.d();
            n10.setText(b10 + " (" + d10 + ")");
        }
    }

    /* renamed from: R */
    public boolean H(@NotNull j0 j0Var, @NotNull j0 j0Var2) {
        return Intrinsics.a(j0Var.c(), j0Var2.c());
    }

    /* renamed from: S */
    public boolean I(@NotNull j0 j0Var, @NotNull CharSequence charSequence) {
        String f10 = a.f(j0Var.c());
        String c10 = j0Var.c();
        CharSequence n12 = s.n1(charSequence);
        if (s.U(f10, n12, true) || s.U(c10, n12, true) || s.U(j0Var.d(), n12, true)) {
            return true;
        }
        return false;
    }
}
