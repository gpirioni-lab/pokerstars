package androidx.work;

import androidx.work.impl.utils.futures.c;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ln.y1;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001f\u0012\u0006\u0010\u0019\u001a\u00020\u0016\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010\t\u001a\u00020\b2\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\u0001J\u0011\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\nH\u0001J\u0018\u0010\f\u001a\n \u0004*\u0004\u0018\u00018\u00008\u0000H\u0001¢\u0006\u0004\b\f\u0010\rJ0\u0010\f\u001a\n \u0004*\u0004\u0018\u00018\u00008\u00002\u0006\u0010\u0005\u001a\u00020\u000e2\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\u000f0\u000fH\u0003¢\u0006\u0004\b\f\u0010\u0010J\t\u0010\u0011\u001a\u00020\nH\u0001J\t\u0010\u0012\u001a\u00020\nH\u0001J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001b¨\u0006\u001f"}, d2 = {"Landroidx/work/l;", "R", "Lcom/google/common/util/concurrent/ListenableFuture;", "Ljava/lang/Runnable;", "kotlin.jvm.PlatformType", "p0", "Ljava/util/concurrent/Executor;", "p1", "", "addListener", "", "cancel", "get", "()Ljava/lang/Object;", "", "Ljava/util/concurrent/TimeUnit;", "(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;", "isCancelled", "isDone", "result", "b", "(Ljava/lang/Object;)V", "Lln/y1;", "a", "Lln/y1;", "job", "Landroidx/work/impl/utils/futures/c;", "Landroidx/work/impl/utils/futures/c;", "underlying", "<init>", "(Lln/y1;Landroidx/work/impl/utils/futures/c;)V", "work-runtime-ktx_release"}, k = 1, mv = {1, 7, 1})
public final class l<R> implements ListenableFuture<R> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final y1 f7720a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final c<R> f7721b;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"R", "", "throwable", "", "b", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function1<Throwable, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ l<R> f7722l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(l<R> lVar) {
            super(1);
            this.f7722l = lVar;
        }

        public final void b(Throwable th2) {
            if (th2 == null) {
                if (!this.f7722l.f7721b.isDone()) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            } else if (th2 instanceof CancellationException) {
                this.f7722l.f7721b.cancel(true);
            } else {
                c a10 = this.f7722l.f7721b;
                Throwable cause = th2.getCause();
                if (cause != null) {
                    th2 = cause;
                }
                a10.p(th2);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Throwable) obj);
            return Unit.f39065a;
        }
    }

    public l(@NotNull y1 y1Var, @NotNull c<R> cVar) {
        this.f7720a = y1Var;
        this.f7721b = cVar;
        y1Var.V(new a(this));
    }

    public void addListener(Runnable runnable, Executor executor) {
        this.f7721b.addListener(runnable, executor);
    }

    public final void b(R r10) {
        this.f7721b.o(r10);
    }

    public boolean cancel(boolean z10) {
        return this.f7721b.cancel(z10);
    }

    public R get() {
        return this.f7721b.get();
    }

    public R get(long j10, TimeUnit timeUnit) {
        return this.f7721b.get(j10, timeUnit);
    }

    public boolean isCancelled() {
        return this.f7721b.isCancelled();
    }

    public boolean isDone() {
        return this.f7721b.isDone();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(y1 y1Var, c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(y1Var, (i10 & 2) != 0 ? c.s() : cVar);
    }
}
