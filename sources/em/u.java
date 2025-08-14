package em;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import nm.c;
import nm.f;
import org.jetbrains.annotations.NotNull;

public interface u extends d, l {
    @NotNull
    Collection<g> E(@NotNull Function1<? super f, Boolean> function1);

    @NotNull
    c f();

    @NotNull
    Collection<u> u();
}
