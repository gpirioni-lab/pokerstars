package u2;

import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import ln.t0;
import org.jetbrains.annotations.NotNull;

public final class b {

    static final class a extends t implements Function1<Throwable, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ c.a<T> f15383l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ t0<T> f15384m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(c.a<T> aVar, t0<? extends T> t0Var) {
            super(1);
            this.f15383l = aVar;
            this.f15384m = t0Var;
        }

        public final void b(Throwable th2) {
            if (th2 == null) {
                this.f15383l.c(this.f15384m.m());
            } else if (th2 instanceof CancellationException) {
                this.f15383l.d();
            } else {
                this.f15383l.f(th2);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Throwable) obj);
            return Unit.f39065a;
        }
    }

    @NotNull
    public static final <T> ListenableFuture<T> b(@NotNull t0<? extends T> t0Var, Object obj) {
        return c.a(new a(t0Var, obj));
    }

    public static /* synthetic */ ListenableFuture c(t0 t0Var, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = "Deferred.asListenableFuture";
        }
        return b(t0Var, obj);
    }

    /* access modifiers changed from: private */
    public static final Object d(t0 t0Var, Object obj, c.a aVar) {
        t0Var.V(new a(aVar, t0Var));
        return obj;
    }
}
