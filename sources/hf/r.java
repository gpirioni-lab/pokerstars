package hf;

import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.w1;
import org.jetbrains.annotations.NotNull;
import vf.b0;

public final class r extends b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final JsonObject f38643a;

    public r(@NotNull JsonObject jsonObject) {
        this.f38643a = jsonObject;
    }

    public void a(Fragment fragment) {
        String z10 = w1.z(this.f38643a, "d");
        if (z10 != null) {
            b0 b0Var = b0.f40106c;
            b0Var.B(z10, !b0.p(b0Var, z10, false, 2, (Object) null));
        }
    }
}
