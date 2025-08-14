package gn;

import org.jetbrains.annotations.NotNull;
import pl.y;

public interface f {

    public static final class a {
        public static String a(@NotNull f fVar, @NotNull y yVar) {
            if (!fVar.b(yVar)) {
                return fVar.getDescription();
            }
            return null;
        }
    }

    String a(@NotNull y yVar);

    boolean b(@NotNull y yVar);

    @NotNull
    String getDescription();
}
