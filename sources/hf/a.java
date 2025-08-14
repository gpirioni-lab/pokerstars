package hf;

import com.google.gson.JsonObject;
import com.pokerstars.mf.w1;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.b;

public abstract class a extends b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final JsonObject f38568a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final b f38569b;

    public a(@NotNull JsonObject jsonObject) {
        this.f38568a = jsonObject;
        JsonObject u10 = w1.u(jsonObject, "wizardData");
        b bVar = (b) w1.j(w1.u(jsonObject, "wizardQuery"), b.class);
        this.f38569b = bVar;
        re.a aVar = (re.a) w1.j(u10, re.a.class);
        List<re.a> a10 = bVar.a();
        Iterator<re.a> it = a10.iterator();
        Integer a11 = aVar.a();
        while (it.hasNext()) {
            if (Intrinsics.a(it.next().a(), a11)) {
                it.remove();
            }
        }
        a10.add(aVar);
    }

    @NotNull
    public final JsonObject b() {
        return this.f38568a;
    }
}
