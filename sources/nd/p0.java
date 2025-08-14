package nd;

import androidx.fragment.app.Fragment;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import le.a0;
import le.b0;
import org.jetbrains.annotations.NotNull;

public final class p0 extends x {
    public p0(@NotNull List<b0> list, @NotNull Fragment fragment, @NotNull JsonElement jsonElement) {
        super(list, fragment);
        for (b0 b10 : list) {
            List<a0> b11 = b10.b();
            for (a0 n10 : b11 == null ? r.j() : b11) {
                JsonObject n11 = n10.n();
                if (n11 != null) {
                    n11.add("wizardQuery", jsonElement);
                }
            }
        }
    }

    public void L(@NotNull List<b0> list) {
        List<b0> list2 = this.f27458i;
        if (list2 == null) {
            this.f27458i = list;
        } else if (Intrinsics.a(list2, list)) {
            return;
        }
        this.f27457h = x.F(list);
        this.f27458i = list;
        notifyDataSetChanged();
    }
}
