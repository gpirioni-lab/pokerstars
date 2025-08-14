package pn;

import kotlin.Unit;
import kotlin.coroutines.d;
import nn.u;
import on.g;
import org.jetbrains.annotations.NotNull;

public final class w<T> implements g<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final u<T> f45684a;

    public w(@NotNull u<? super T> uVar) {
        this.f45684a = uVar;
    }

    public Object emit(T t10, @NotNull d<? super Unit> dVar) {
        Object t11 = this.f45684a.t(t10, dVar);
        return t11 == d.f() ? t11 : Unit.f39065a;
    }
}
