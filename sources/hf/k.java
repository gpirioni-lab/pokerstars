package hf;

import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.w1;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import vf.q;

public final class k extends b {

    /* renamed from: a  reason: collision with root package name */
    private final int f38613a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f38614b;

    /* renamed from: c  reason: collision with root package name */
    private final List<String> f38615c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f38616d;

    /* renamed from: e  reason: collision with root package name */
    private final String f38617e;

    public k(@NotNull JsonObject jsonObject) {
        ArrayList<String> arrayList;
        JsonObject u10 = w1.u(jsonObject, "filterData");
        this.f38617e = w1.z(u10, "uuid");
        this.f38613a = w1.r(u10, "filterType", 0);
        this.f38614b = w1.c(w1.n(u10, "filterValues"));
        if (u10.has("filterValuesExcluded")) {
            arrayList = w1.c(w1.n(u10, "filterValuesExcluded"));
        } else {
            arrayList = null;
        }
        this.f38615c = arrayList;
        this.f38616d = w1.p(jsonObject, "checked", false);
    }

    /* access modifiers changed from: protected */
    public void a(Fragment fragment) {
        q.S(this.f38613a, this.f38614b, this.f38615c, this.f38616d);
    }

    public final boolean b() {
        return this.f38616d;
    }
}
