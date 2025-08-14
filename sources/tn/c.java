package tn;

import kotlin.coroutines.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

public interface c<R> {
    void e(@NotNull d dVar, @NotNull Function1<? super d<? super R>, ? extends Object> function1);

    <Q> void h(@NotNull f<? extends Q> fVar, @NotNull Function2<? super Q, ? super d<? super R>, ? extends Object> function2);
}
