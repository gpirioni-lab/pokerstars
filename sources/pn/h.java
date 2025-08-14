package pn;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nn.a;
import on.f;
import org.jetbrains.annotations.NotNull;

public final class h<T> extends g<T, T> {
    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(f fVar, CoroutineContext coroutineContext, int i10, a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, (i11 & 2) != 0 ? g.f39114a : coroutineContext, (i11 & 4) != 0 ? -3 : i10, (i11 & 8) != 0 ? a.SUSPEND : aVar);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public e<T> h(@NotNull CoroutineContext coroutineContext, int i10, @NotNull a aVar) {
        return new h(this.f45619d, coroutineContext, i10, aVar);
    }

    @NotNull
    public f<T> i() {
        return this.f45619d;
    }

    /* access modifiers changed from: protected */
    public Object r(@NotNull on.g<? super T> gVar, @NotNull d<? super Unit> dVar) {
        Object collect = this.f45619d.collect(gVar, dVar);
        return collect == d.f() ? collect : Unit.f39065a;
    }

    public h(@NotNull f<? extends T> fVar, @NotNull CoroutineContext coroutineContext, int i10, @NotNull a aVar) {
        super(fVar, coroutineContext, i10, aVar);
    }
}
