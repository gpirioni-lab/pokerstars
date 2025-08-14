package pn;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.e;
import org.jetbrains.annotations.NotNull;

final class x<T> implements d<T>, e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d<T> f45685a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final CoroutineContext f45686b;

    public x(@NotNull d<? super T> dVar, @NotNull CoroutineContext coroutineContext) {
        this.f45685a = dVar;
        this.f45686b = coroutineContext;
    }

    public e getCallerFrame() {
        d<T> dVar = this.f45685a;
        if (dVar instanceof e) {
            return (e) dVar;
        }
        return null;
    }

    @NotNull
    public CoroutineContext getContext() {
        return this.f45686b;
    }

    public void resumeWith(@NotNull Object obj) {
        this.f45685a.resumeWith(obj);
    }
}
