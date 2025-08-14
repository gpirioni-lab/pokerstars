package pm;

import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import pl.b;
import pl.t;

public final class q {
    @NotNull
    public static final b a(@NotNull Collection<? extends b> collection) {
        Integer d10;
        collection.isEmpty();
        b bVar = null;
        for (b bVar2 : collection) {
            if (bVar == null || ((d10 = t.d(bVar.getVisibility(), bVar2.getVisibility())) != null && d10.intValue() < 0)) {
                bVar = bVar2;
            }
        }
        return bVar;
    }
}
