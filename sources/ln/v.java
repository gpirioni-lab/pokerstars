package ln;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

public final class v extends a2 implements u {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final w f43835e;

    public v(@NotNull w wVar) {
        this.f43835e = wVar;
    }

    public boolean a(@NotNull Throwable th2) {
        return w().O(th2);
    }

    @NotNull
    public y1 getParent() {
        return w();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        v((Throwable) obj);
        return Unit.f39065a;
    }

    public void v(Throwable th2) {
        this.f43835e.E(w());
    }
}
