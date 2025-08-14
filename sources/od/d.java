package od;

import android.widget.TextView;
import cf.b0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import le.i;
import org.jetbrains.annotations.NotNull;
import we.a;

public final class d extends b<i> {

    /* renamed from: m  reason: collision with root package name */
    private final boolean f27595m = true;

    public d(@NotNull List<i> list, @NotNull i iVar, @NotNull Function1<? super i, Unit> function1) {
        super(list, iVar, function1);
    }

    /* access modifiers changed from: protected */
    public boolean K() {
        return this.f27595m;
    }

    /* renamed from: M */
    public void onBindViewHolder(@NotNull b0 b0Var, int i10) {
        super.onBindViewHolder(b0Var, i10);
        i iVar = (i) getItem(i10);
        TextView n10 = b0Var.n();
        if (n10 != null) {
            n10.setText(a.b(iVar.c()));
        }
    }

    /* renamed from: R */
    public boolean H(@NotNull i iVar, @NotNull i iVar2) {
        return Intrinsics.a(iVar.c(), iVar2.c());
    }

    /* renamed from: S */
    public boolean I(@NotNull i iVar, @NotNull CharSequence charSequence) {
        String i10 = a.f28610a.i(a.f(iVar.c()));
        String c10 = iVar.c();
        if (s.U(i10, charSequence, true) || s.U(c10, charSequence, true)) {
            return true;
        }
        return false;
    }
}
