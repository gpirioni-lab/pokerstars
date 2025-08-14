package on;

import java.util.List;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;

public interface b0<T> extends f<T> {
    @NotNull
    List<T> b();

    Object collect(@NotNull g<? super T> gVar, @NotNull d<?> dVar);
}
