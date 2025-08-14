package pn;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.e;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import nn.r;
import on.f;
import org.jetbrains.annotations.NotNull;
import sk.u;

public abstract class g<S, T> extends e<T> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    protected final f<S> f45619d;

    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2", f = "ChannelFlow.kt", l = {152}, m = "invokeSuspend")
    static final class a extends l implements Function2<on.g<? super T>, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f45620q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f45621r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ g<S, T> f45622s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(g<S, T> gVar, d<? super a> dVar) {
            super(2, dVar);
            this.f45622s = gVar;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            a aVar = new a(this.f45622s, dVar);
            aVar.f45621r = obj;
            return aVar;
        }

        public final Object invoke(@NotNull on.g<? super T> gVar, d<? super Unit> dVar) {
            return ((a) create(gVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f45620q;
            if (i10 == 0) {
                u.b(obj);
                g<S, T> gVar = this.f45622s;
                this.f45620q = 1;
                if (gVar.r((on.g) this.f45621r, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    public g(@NotNull f<? extends S> fVar, @NotNull CoroutineContext coroutineContext, int i10, @NotNull nn.a aVar) {
        super(coroutineContext, i10, aVar);
        this.f45619d = fVar;
    }

    static /* synthetic */ <S, T> Object o(g<S, T> gVar, on.g<? super T> gVar2, d<? super Unit> dVar) {
        if (gVar.f45610b == -3) {
            CoroutineContext context = dVar.getContext();
            CoroutineContext plus = context.plus(gVar.f45609a);
            if (Intrinsics.a(plus, context)) {
                Object r10 = gVar.r(gVar2, dVar);
                if (r10 == d.f()) {
                    return r10;
                }
                return Unit.f39065a;
            }
            e.b bVar = e.V;
            if (Intrinsics.a(plus.get(bVar), context.get(bVar))) {
                Object q10 = gVar.q(gVar2, plus, dVar);
                if (q10 == d.f()) {
                    return q10;
                }
                return Unit.f39065a;
            }
        }
        Object collect = super.collect(gVar2, dVar);
        if (collect == d.f()) {
            return collect;
        }
        return Unit.f39065a;
    }

    static /* synthetic */ <S, T> Object p(g<S, T> gVar, r<? super T> rVar, d<? super Unit> dVar) {
        Object r10 = gVar.r(new w(rVar), dVar);
        return r10 == d.f() ? r10 : Unit.f39065a;
    }

    private final Object q(on.g<? super T> gVar, CoroutineContext coroutineContext, d<? super Unit> dVar) {
        Object c10 = f.c(coroutineContext, f.d(gVar, dVar.getContext()), (Object) null, new a(this, (d<? super a>) null), dVar, 4, (Object) null);
        if (c10 == d.f()) {
            return c10;
        }
        return Unit.f39065a;
    }

    public Object collect(@NotNull on.g<? super T> gVar, @NotNull d<? super Unit> dVar) {
        return o(this, gVar, dVar);
    }

    /* access modifiers changed from: protected */
    public Object g(@NotNull r<? super T> rVar, @NotNull d<? super Unit> dVar) {
        return p(this, rVar, dVar);
    }

    /* access modifiers changed from: protected */
    public abstract Object r(@NotNull on.g<? super T> gVar, @NotNull d<? super Unit> dVar);

    @NotNull
    public String toString() {
        return this.f45619d + " -> " + super.toString();
    }
}
