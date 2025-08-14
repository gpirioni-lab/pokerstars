package androidx.lifecycle;

import androidx.lifecycle.m;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.c1;
import ln.m0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

public final class LifecycleCoroutineScopeImpl extends p implements s {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m f5851a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final CoroutineContext f5852b;

    @f(c = "androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1", f = "Lifecycle.kt", l = {}, m = "invokeSuspend")
    static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f5853q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f5854r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ LifecycleCoroutineScopeImpl f5855s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl, d<? super a> dVar) {
            super(2, dVar);
            this.f5855s = lifecycleCoroutineScopeImpl;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            a aVar = new a(this.f5855s, dVar);
            aVar.f5854r = obj;
            return aVar;
        }

        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f5853q == 0) {
                u.b(obj);
                m0 m0Var = (m0) this.f5854r;
                if (this.f5855s.a().b().compareTo(m.b.INITIALIZED) >= 0) {
                    this.f5855s.a().a(this.f5855s);
                } else {
                    e2.d(m0Var.W(), (CancellationException) null, 1, (Object) null);
                }
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public LifecycleCoroutineScopeImpl(@NotNull m mVar, @NotNull CoroutineContext coroutineContext) {
        this.f5851a = mVar;
        this.f5852b = coroutineContext;
        if (a().b() == m.b.DESTROYED) {
            e2.d(W(), (CancellationException) null, 1, (Object) null);
        }
    }

    @NotNull
    public CoroutineContext W() {
        return this.f5852b;
    }

    @NotNull
    public m a() {
        return this.f5851a;
    }

    public final void e() {
        y1 unused = k.d(this, c1.c().b1(), (o0) null, new a(this, (d<? super a>) null), 2, (Object) null);
    }

    public void k(@NotNull v vVar, @NotNull m.a aVar) {
        if (a().b().compareTo(m.b.DESTROYED) <= 0) {
            a().d(this);
            e2.d(W(), (CancellationException) null, 1, (Object) null);
        }
    }
}
