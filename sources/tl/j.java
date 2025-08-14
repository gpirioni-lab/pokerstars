package tl;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import pl.b;
import pl.e;
import ym.q;

public final class j implements q {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final j f46523b = new j();

    private j() {
    }

    public void a(@NotNull b bVar) {
        throw new IllegalStateException("Cannot infer visibility for " + bVar);
    }

    public void b(@NotNull e eVar, @NotNull List<String> list) {
        throw new IllegalStateException("Incomplete hierarchy for class " + eVar.getName() + ", unresolved classes " + list);
    }
}
