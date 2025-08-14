package pm;

import org.jetbrains.annotations.NotNull;
import pl.e;

public interface f {

    public enum a {
        CONFLICTS_ONLY,
        SUCCESS_ONLY,
        BOTH
    }

    public enum b {
        OVERRIDABLE,
        CONFLICT,
        INCOMPATIBLE,
        UNKNOWN
    }

    @NotNull
    a a();

    @NotNull
    b b(@NotNull pl.a aVar, @NotNull pl.a aVar2, e eVar);
}
