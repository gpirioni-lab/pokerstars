package nn;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import nn.h;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;

final /* synthetic */ class k {

    @f(c = "kotlinx.coroutines.channels.ChannelsKt__ChannelsKt$trySendBlocking$2", f = "Channels.kt", l = {39}, m = "invokeSuspend")
    static final class a extends l implements Function2<m0, d<? super h<? extends Unit>>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f44198q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f44199r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ u<E> f44200s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ E f44201t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(u<? super E> uVar, E e10, d<? super a> dVar) {
            super(2, dVar);
            this.f44200s = uVar;
            this.f44201t = e10;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            a aVar = new a(this.f44200s, this.f44201t, dVar);
            aVar.f44199r = obj;
            return aVar;
        }

        public final Object invoke(@NotNull m0 m0Var, d<? super h<Unit>> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object obj2;
            Object obj3;
            Object f10 = d.f();
            int i10 = this.f44198q;
            if (i10 == 0) {
                u.b(obj);
                m0 m0Var = (m0) this.f44199r;
                u<E> uVar = this.f44200s;
                E e10 = this.f44201t;
                t.a aVar = t.f39789b;
                this.f44198q = 1;
                if (uVar.t(e10, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                try {
                    u.b(obj);
                } catch (Throwable th2) {
                    t.a aVar2 = t.f39789b;
                    obj2 = t.b(u.a(th2));
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = t.b(Unit.f39065a);
            if (t.h(obj2)) {
                obj3 = h.f44192b.c(Unit.f39065a);
            } else {
                obj3 = h.f44192b.a(t.e(obj2));
            }
            return h.b(obj3);
        }
    }

    @NotNull
    public static final <E> Object a(@NotNull u<? super E> uVar, E e10) {
        Object k10 = uVar.k(e10);
        if (k10 instanceof h.c) {
            return ((h) j.b((CoroutineContext) null, new a(uVar, e10, (d<? super a>) null), 1, (Object) null)).k();
        }
        Unit unit = (Unit) k10;
        return h.f44192b.c(Unit.f39065a);
    }
}
