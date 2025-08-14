package pn;

import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.h;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import on.f;
import on.g;
import org.jetbrains.annotations.NotNull;
import sk.u;

public final class n {

    public static final class a implements f<R> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ cl.n f45664a;

        public a(cl.n nVar) {
            this.f45664a = nVar;
        }

        public Object collect(@NotNull g<? super R> gVar, @NotNull d<? super Unit> dVar) {
            Object a10 = n.a(new b(this.f45664a, gVar, (d<? super b>) null), dVar);
            if (a10 == d.f()) {
                return a10;
            }
            return Unit.f39065a;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.internal.FlowCoroutineKt$scopedFlow$1$1", f = "FlowCoroutine.kt", l = {51}, m = "invokeSuspend")
    static final class b extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f45665q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f45666r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ cl.n<m0, g<? super R>, d<? super Unit>, Object> f45667s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ g<R> f45668t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(cl.n<? super m0, ? super g<? super R>, ? super d<? super Unit>, ? extends Object> nVar, g<? super R> gVar, d<? super b> dVar) {
            super(2, dVar);
            this.f45667s = nVar;
            this.f45668t = gVar;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            b bVar = new b(this.f45667s, this.f45668t, dVar);
            bVar.f45666r = obj;
            return bVar;
        }

        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f45665q;
            if (i10 == 0) {
                u.b(obj);
                cl.n<m0, g<? super R>, d<? super Unit>, Object> nVar = this.f45667s;
                g<R> gVar = this.f45668t;
                this.f45665q = 1;
                if (nVar.invoke((m0) this.f45666r, gVar, this) == f10) {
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

    public static final <R> Object a(@NotNull Function2<? super m0, ? super d<? super R>, ? extends Object> function2, @NotNull d<? super R> dVar) {
        m mVar = new m(dVar.getContext(), dVar);
        Object c10 = rn.b.c(mVar, mVar, function2);
        if (c10 == d.f()) {
            h.c(dVar);
        }
        return c10;
    }

    @NotNull
    public static final <R> f<R> b(@NotNull cl.n<? super m0, ? super g<? super R>, ? super d<? super Unit>, ? extends Object> nVar) {
        return new a(nVar);
    }
}
