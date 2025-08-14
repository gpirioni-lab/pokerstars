package gn;

import gn.g;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import pl.y;

public abstract class b {
    @NotNull
    public final g a(@NotNull y yVar) {
        for (h next : b()) {
            if (next.b(yVar)) {
                return next.a(yVar);
            }
        }
        return g.a.f41727b;
    }

    @NotNull
    public abstract List<h> b();
}
