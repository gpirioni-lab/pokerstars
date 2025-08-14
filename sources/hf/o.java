package hf;

import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.w1;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import we.j;
import we.p1;

public final class o extends b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final JsonObject f38630a;

    public o(@NotNull JsonObject jsonObject) {
        this.f38630a = jsonObject;
    }

    /* access modifiers changed from: private */
    public static final void c(o oVar) {
        f0.A0().C1(false);
        MfLobbyService.n1().c0(oVar.f38630a);
    }

    /* access modifiers changed from: protected */
    public void a(Fragment fragment) {
        if (!j.f(p1.u(w1.z(this.f38630a, "d")))) {
            return;
        }
        if (f0.A0().S0()) {
            f0.M.postDelayed(new n(this), 1000);
        } else {
            MfLobbyService.n1().c0(this.f38630a);
        }
    }
}
