package on;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import nn.a;
import nn.r;
import org.jetbrains.annotations.NotNull;
import pn.e;

class d<T> extends e<T> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Function2<r<? super T>, kotlin.coroutines.d<? super Unit>, Object> f44396d;

    public d(@NotNull Function2<? super r<? super T>, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> function2, @NotNull CoroutineContext coroutineContext, int i10, @NotNull a aVar) {
        super(coroutineContext, i10, aVar);
        this.f44396d = function2;
    }

    static /* synthetic */ <T> Object o(d<T> dVar, r<? super T> rVar, kotlin.coroutines.d<? super Unit> dVar2) {
        Object invoke = dVar.f44396d.invoke(rVar, dVar2);
        return invoke == d.f() ? invoke : Unit.f39065a;
    }

    /* access modifiers changed from: protected */
    public Object g(@NotNull r<? super T> rVar, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        return o(this, rVar, dVar);
    }

    @NotNull
    public String toString() {
        return "block[" + this.f44396d + "] -> " + super.toString();
    }
}
