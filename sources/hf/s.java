package hf;

import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.w1;
import org.jetbrains.annotations.NotNull;

public final class s extends b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final JsonObject f38648a;

    public s(@NotNull JsonObject jsonObject) {
        this.f38648a = jsonObject;
    }

    public void a(Fragment fragment) {
        String z10 = w1.z(this.f38648a, "d");
        if (z10 != null) {
            f4.b bVar = f4.f31157e;
            bVar.a().z(z10, !f4.k(bVar.a(), z10, false, 2, (Object) null));
        }
    }
}
