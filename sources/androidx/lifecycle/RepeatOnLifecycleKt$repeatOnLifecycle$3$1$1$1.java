package androidx.lifecycle;

import androidx.lifecycle.m;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m0;
import ln.n0;
import ln.o;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;

final class RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1 implements s {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ m.a f5881a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ m0<y1> f5882b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ ln.m0 f5883c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ m.a f5884d;

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ o<Unit> f5885e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ un.a f5886f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ Function2<ln.m0, d<? super Unit>, Object> f5887g;

    @f(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", f = "RepeatOnLifecycle.kt", l = {171, 110}, m = "invokeSuspend")
    static final class a extends l implements Function2<ln.m0, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        Object f5888q;

        /* renamed from: r  reason: collision with root package name */
        Object f5889r;

        /* renamed from: s  reason: collision with root package name */
        int f5890s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ un.a f5891t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ Function2<ln.m0, d<? super Unit>, Object> f5892u;

        @f(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1", f = "RepeatOnLifecycle.kt", l = {111}, m = "invokeSuspend")
        /* renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$a$a  reason: collision with other inner class name */
        static final class C0077a extends l implements Function2<ln.m0, d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f5893q;

            /* renamed from: r  reason: collision with root package name */
            private /* synthetic */ Object f5894r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ Function2<ln.m0, d<? super Unit>, Object> f5895s;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0077a(Function2<? super ln.m0, ? super d<? super Unit>, ? extends Object> function2, d<? super C0077a> dVar) {
                super(2, dVar);
                this.f5895s = function2;
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                C0077a aVar = new C0077a(this.f5895s, dVar);
                aVar.f5894r = obj;
                return aVar;
            }

            public final Object invoke(@NotNull ln.m0 m0Var, d<? super Unit> dVar) {
                return ((C0077a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f5893q;
                if (i10 == 0) {
                    u.b(obj);
                    Function2<ln.m0, d<? super Unit>, Object> function2 = this.f5895s;
                    this.f5893q = 1;
                    if (function2.invoke((ln.m0) this.f5894r, this) == f10) {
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

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(un.a aVar, Function2<? super ln.m0, ? super d<? super Unit>, ? extends Object> function2, d<? super a> dVar) {
            super(2, dVar);
            this.f5891t = aVar;
            this.f5892u = function2;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f5891t, this.f5892u, dVar);
        }

        public final Object invoke(@NotNull ln.m0 m0Var, d<? super Unit> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Throwable th2;
            un.a aVar;
            un.a aVar2;
            Function2<ln.m0, d<? super Unit>, Object> function2;
            Object f10 = d.f();
            int i10 = this.f5890s;
            if (i10 == 0) {
                u.b(obj);
                aVar2 = this.f5891t;
                function2 = this.f5892u;
                this.f5888q = aVar2;
                this.f5889r = function2;
                this.f5890s = 1;
                if (aVar2.b((Object) null, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                function2 = (Function2) this.f5889r;
                u.b(obj);
                aVar2 = (un.a) this.f5888q;
            } else if (i10 == 2) {
                aVar = (un.a) this.f5888q;
                try {
                    u.b(obj);
                    Unit unit = Unit.f39065a;
                    aVar.c((Object) null);
                    return Unit.f39065a;
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                C0077a aVar3 = new C0077a(function2, (d<? super C0077a>) null);
                this.f5888q = aVar2;
                this.f5889r = null;
                this.f5890s = 2;
                if (n0.f(aVar3, this) == f10) {
                    return f10;
                }
                aVar = aVar2;
                Unit unit2 = Unit.f39065a;
                aVar.c((Object) null);
                return Unit.f39065a;
            } catch (Throwable th4) {
                Throwable th5 = th4;
                aVar = aVar2;
                th2 = th5;
                aVar.c((Object) null);
                throw th2;
            }
        }
    }

    RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1(m.a aVar, m0<y1> m0Var, ln.m0 m0Var2, m.a aVar2, o<? super Unit> oVar, un.a aVar3, Function2<? super ln.m0, ? super d<? super Unit>, ? extends Object> function2) {
        this.f5881a = aVar;
        this.f5882b = m0Var;
        this.f5883c = m0Var2;
        this.f5884d = aVar2;
        this.f5885e = oVar;
        this.f5886f = aVar3;
        this.f5887g = function2;
    }

    public final void k(@NotNull v vVar, @NotNull m.a aVar) {
        if (aVar == this.f5881a) {
            this.f5882b.f39149a = k.d(this.f5883c, (CoroutineContext) null, (o0) null, new a(this.f5886f, this.f5887g, (d<? super a>) null), 3, (Object) null);
            return;
        }
        if (aVar == this.f5884d) {
            y1 y1Var = (y1) this.f5882b.f39149a;
            if (y1Var != null) {
                y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
            }
            this.f5882b.f39149a = null;
        }
        if (aVar == m.a.ON_DESTROY) {
            o<Unit> oVar = this.f5885e;
            t.a aVar2 = t.f39789b;
            oVar.resumeWith(t.b(Unit.f39065a));
        }
    }
}
