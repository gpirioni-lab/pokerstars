package cf;

import ae.c;
import android.view.View;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class w extends o {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final c f30156d;

    public w(@NotNull View view, @NotNull String str) {
        super(view, str, false, 4, (DefaultConstructorMarker) null);
        this.f30156d = c.a(view);
    }

    public final void u(@NotNull f0 f0Var, int i10) {
        c cVar = this.f30156d;
        cVar.f19286d.setText(String.valueOf(i10 + 1));
        cVar.f19285c.setText(f0Var.b());
        cVar.f19284b.setText(f0Var.a());
        cVar.f19289g.setText(f0Var.d());
        cVar.f19288f.setText(f0Var.c());
    }
}
