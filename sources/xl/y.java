package xl;

import java.util.EnumMap;
import org.jetbrains.annotations.NotNull;

public final class y {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final EnumMap<b, r> f46879a;

    public y(@NotNull EnumMap<b, r> enumMap) {
        this.f46879a = enumMap;
    }

    public final r a(b bVar) {
        return this.f46879a.get(bVar);
    }

    @NotNull
    public final EnumMap<b, r> b() {
        return this.f46879a;
    }
}
