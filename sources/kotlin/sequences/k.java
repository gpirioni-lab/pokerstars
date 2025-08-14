package kotlin.sequences;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;

public abstract class k<T> {
    public abstract Object c(T t10, @NotNull d<? super Unit> dVar);

    public abstract Object d(@NotNull Iterator<? extends T> it, @NotNull d<? super Unit> dVar);

    public final Object g(@NotNull Sequence<? extends T> sequence, @NotNull d<? super Unit> dVar) {
        Object d10 = d(sequence.iterator(), dVar);
        return d10 == d.f() ? d10 : Unit.f39065a;
    }
}
