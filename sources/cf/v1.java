package cf;

import ae.d0;
import android.view.View;
import com.google.gson.JsonObject;
import com.pokerstars.mf.w1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import we.p1;

public final class v1 extends o {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final d0 f30109d;

    public v1(@NotNull View view, @NotNull String str) {
        super(view, str, false, 4, (DefaultConstructorMarker) null);
        d0 a10 = d0.a(view);
        this.f30109d = a10;
        a10.f19341d.setVisibility(8);
        a10.f19339b.setVisibility(8);
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        String N = w1.N(jsonObject.get("title"));
        d0 d0Var = this.f30109d;
        if (p1.u(N)) {
            d0Var.f19341d.setVisibility(0);
            d0Var.f19341d.setText(N);
            return;
        }
        d0Var.f19339b.setVisibility(0);
    }
}
