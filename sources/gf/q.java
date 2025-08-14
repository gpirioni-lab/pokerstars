package gf;

import java.util.Map;
import org.jetbrains.annotations.NotNull;

public interface q {
    @NotNull
    q a(@NotNull String str);

    @NotNull
    q b(@NotNull String str);

    @NotNull
    Map<String, String> build();
}
