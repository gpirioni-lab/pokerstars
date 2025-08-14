package androidx.lifecycle;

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
import sk.u;

public abstract class p implements m0 {

    @f(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1", f = "Lifecycle.kt", l = {337}, m = "invokeSuspend")
    static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f5972q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ p f5973r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ Function2<m0, d<? super Unit>, Object> f5974s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(p pVar, Function2<? super m0, ? super d<? super Unit>, ? extends Object> function2, d<? super a> dVar) {
            super(2, dVar);
            this.f5973r = pVar;
            this.f5974s = function2;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f5973r, this.f5974s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f5972q;
            if (i10 == 0) {
                u.b(obj);
                m a10 = this.f5973r.a();
                Function2<m0, d<? super Unit>, Object> function2 = this.f5974s;
                this.f5972q = 1;
                if (h0.a(a10, function2, this) == f10) {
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

    @f(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1", f = "Lifecycle.kt", l = {356}, m = "invokeSuspend")
    static final class b extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f5975q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ p f5976r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ Function2<m0, d<? super Unit>, Object> f5977s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(p pVar, Function2<? super m0, ? super d<? super Unit>, ? extends Object> function2, d<? super b> dVar) {
            super(2, dVar);
            this.f5976r = pVar;
            this.f5977s = function2;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new b(this.f5976r, this.f5977s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f5975q;
            if (i10 == 0) {
                u.b(obj);
                m a10 = this.f5976r.a();
                Function2<m0, d<? super Unit>, Object> function2 = this.f5977s;
                this.f5975q = 1;
                if (h0.b(a10, function2, this) == f10) {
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

    @NotNull
    public abstract m a();

    @NotNull
    public final y1 b(@NotNull Function2<? super m0, ? super d<? super Unit>, ? extends Object> function2) {
        return k.d(this, (CoroutineContext) null, (o0) null, new a(this, function2, (d<? super a>) null), 3, (Object) null);
    }

    @NotNull
    public final y1 c(@NotNull Function2<? super m0, ? super d<? super Unit>, ? extends Object> function2) {
        return k.d(this, (CoroutineContext) null, (o0) null, new b(this, function2, (d<? super b>) null), 3, (Object) null);
    }
}
