package on;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import pn.r;
import sk.u;

final /* synthetic */ class k {

    @f(c = "kotlinx.coroutines.flow.FlowKt__CollectKt$launchIn$1", f = "Collect.kt", l = {50}, m = "invokeSuspend")
    static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f44432q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ f<T> f44433r;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(f<? extends T> fVar, d<? super a> dVar) {
            super(2, dVar);
            this.f44433r = fVar;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f44433r, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f44432q;
            if (i10 == 0) {
                u.b(obj);
                f<T> fVar = this.f44433r;
                this.f44432q = 1;
                if (h.h(fVar, this) == f10) {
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

    public static final Object a(@NotNull f<?> fVar, @NotNull d<? super Unit> dVar) {
        Object collect = fVar.collect(r.f45671a, dVar);
        return collect == d.f() ? collect : Unit.f39065a;
    }

    public static final <T> Object b(@NotNull f<? extends T> fVar, @NotNull Function2<? super T, ? super d<? super Unit>, ? extends Object> function2, @NotNull d<? super Unit> dVar) {
        Object h10 = h.h(l.b(h.E(fVar, function2), 0, (nn.a) null, 2, (Object) null), dVar);
        return h10 == d.f() ? h10 : Unit.f39065a;
    }

    public static final <T> Object c(@NotNull g<? super T> gVar, @NotNull f<? extends T> fVar, @NotNull d<? super Unit> dVar) {
        h.v(gVar);
        Object collect = fVar.collect(gVar, dVar);
        if (collect == d.f()) {
            return collect;
        }
        return Unit.f39065a;
    }

    @NotNull
    public static final <T> y1 d(@NotNull f<? extends T> fVar, @NotNull m0 m0Var) {
        return k.d(m0Var, (CoroutineContext) null, (o0) null, new a(fVar, (d<? super a>) null), 3, (Object) null);
    }
}
