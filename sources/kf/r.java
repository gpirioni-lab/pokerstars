package kf;

import com.google.gson.JsonObject;
import jf.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class r extends a {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final JsonObject f39041b;

    public r(@NotNull JsonObject jsonObject) {
        super((a.C0674a) null, 1, (DefaultConstructorMarker) null);
        this.f39041b = jsonObject;
    }

    public boolean a(@NotNull a aVar) {
        return true;
    }

    public boolean b(@NotNull a aVar) {
        return aVar.x(this.f39041b);
    }
}
