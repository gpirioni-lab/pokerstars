package androidx.lifecycle;

import androidx.lifecycle.m;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.c1;
import ln.i;
import ln.m0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

public final class h0 {

    @f(c = "androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2", f = "PausingDispatcher.kt", l = {203}, m = "invokeSuspend")
    static final class a extends l implements Function2<m0, d<? super T>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f5925q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f5926r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ m f5927s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ m.b f5928t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ Function2<m0, d<? super T>, Object> f5929u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(m mVar, m.b bVar, Function2<? super m0, ? super d<? super T>, ? extends Object> function2, d<? super a> dVar) {
            super(2, dVar);
            this.f5927s = mVar;
            this.f5928t = bVar;
            this.f5929u = function2;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            a aVar = new a(this.f5927s, this.f5928t, this.f5929u, dVar);
            aVar.f5926r = obj;
            return aVar;
        }

        public final Object invoke(@NotNull m0 m0Var, d<? super T> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            o oVar;
            Object f10 = d.f();
            int i10 = this.f5925q;
            if (i10 == 0) {
                u.b(obj);
                y1 y1Var = (y1) ((m0) this.f5926r).W().get(y1.f43843c0);
                if (y1Var != null) {
                    g0 g0Var = new g0();
                    o oVar2 = new o(this.f5927s, this.f5928t, g0Var.f5922b, y1Var);
                    try {
                        Function2<m0, d<? super T>, Object> function2 = this.f5929u;
                        this.f5926r = oVar2;
                        this.f5925q = 1;
                        obj = i.g(g0Var, function2, this);
                        if (obj == f10) {
                            return f10;
                        }
                        oVar = oVar2;
                    } catch (Throwable th2) {
                        th = th2;
                        oVar = oVar2;
                        oVar.b();
                        throw th;
                    }
                } else {
                    throw new IllegalStateException("when[State] methods should have a parent job".toString());
                }
            } else if (i10 == 1) {
                oVar = (o) this.f5926r;
                try {
                    u.b(obj);
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oVar.b();
            return obj;
        }
    }

    public static final <T> Object a(@NotNull m mVar, @NotNull Function2<? super m0, ? super d<? super T>, ? extends Object> function2, @NotNull d<? super T> dVar) {
        return c(mVar, m.b.CREATED, function2, dVar);
    }

    public static final <T> Object b(@NotNull m mVar, @NotNull Function2<? super m0, ? super d<? super T>, ? extends Object> function2, @NotNull d<? super T> dVar) {
        return c(mVar, m.b.STARTED, function2, dVar);
    }

    public static final <T> Object c(@NotNull m mVar, @NotNull m.b bVar, @NotNull Function2<? super m0, ? super d<? super T>, ? extends Object> function2, @NotNull d<? super T> dVar) {
        return i.g(c1.c().b1(), new a(mVar, bVar, function2, (d<? super a>) null), dVar);
    }
}
