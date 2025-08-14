package on;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.m0;
import nn.a;
import nn.r;
import nn.t;
import org.jetbrains.annotations.NotNull;
import pn.e;
import pn.w;

final class c<T> extends e<T> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f44373f = AtomicIntegerFieldUpdater.newUpdater(c.class, "consumed");
    private volatile int consumed;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final t<T> f44374d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f44375e;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(t tVar, boolean z10, CoroutineContext coroutineContext, int i10, a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(tVar, z10, (i11 & 4) != 0 ? g.f39114a : coroutineContext, (i11 & 8) != 0 ? -3 : i10, (i11 & 16) != 0 ? a.SUSPEND : aVar);
    }

    private final void o() {
        if (this.f44375e) {
            boolean z10 = true;
            if (f44373f.getAndSet(this, 1) != 0) {
                z10 = false;
            }
            if (!z10) {
                throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once".toString());
            }
        }
    }

    public Object collect(@NotNull g<? super T> gVar, @NotNull d<? super Unit> dVar) {
        if (this.f45610b == -3) {
            o();
            Object a10 = j.c(gVar, this.f44374d, this.f44375e, dVar);
            if (a10 == d.f()) {
                return a10;
            }
            return Unit.f39065a;
        }
        Object collect = super.collect(gVar, dVar);
        if (collect == d.f()) {
            return collect;
        }
        return Unit.f39065a;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String e() {
        return "channel=" + this.f44374d;
    }

    /* access modifiers changed from: protected */
    public Object g(@NotNull r<? super T> rVar, @NotNull d<? super Unit> dVar) {
        Object a10 = j.c(new w(rVar), this.f44374d, this.f44375e, dVar);
        return a10 == d.f() ? a10 : Unit.f39065a;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public e<T> h(@NotNull CoroutineContext coroutineContext, int i10, @NotNull a aVar) {
        return new c(this.f44374d, this.f44375e, coroutineContext, i10, aVar);
    }

    @NotNull
    public f<T> i() {
        return new c(this.f44374d, this.f44375e, (CoroutineContext) null, 0, (a) null, 28, (DefaultConstructorMarker) null);
    }

    @NotNull
    public t<T> n(@NotNull m0 m0Var) {
        o();
        if (this.f45610b == -3) {
            return this.f44374d;
        }
        return super.n(m0Var);
    }

    public c(@NotNull t<? extends T> tVar, boolean z10, @NotNull CoroutineContext coroutineContext, int i10, @NotNull a aVar) {
        super(coroutineContext, i10, aVar);
        this.f44374d = tVar;
        this.f44375e = z10;
        this.consumed = 0;
    }
}
