package kotlin.coroutines;

import org.jetbrains.annotations.NotNull;

public interface d<T> {
    @NotNull
    CoroutineContext getContext();

    void resumeWith(@NotNull Object obj);
}
