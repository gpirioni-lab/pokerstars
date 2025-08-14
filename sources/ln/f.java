package ln;

import java.util.Collection;
import java.util.List;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;

public final class f {
    public static final <T> Object a(@NotNull Collection<? extends t0<? extends T>> collection, @NotNull d<? super List<? extends T>> dVar) {
        if (collection.isEmpty()) {
            return r.j();
        }
        return new e((t0[]) collection.toArray(new t0[0])).c(dVar);
    }

    public static final <T> Object b(@NotNull t0<? extends T>[] t0VarArr, @NotNull d<? super List<? extends T>> dVar) {
        return t0VarArr.length == 0 ? r.j() : new e(t0VarArr).c(dVar);
    }
}
