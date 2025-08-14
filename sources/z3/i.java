package z3;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import ln.o;
import okio.c0;
import okio.e;
import okio.k;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005B\u001b\u0012\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002J\u0018\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0006\u0010\u0012\u001a\u00020\u0004J\u0013\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0002R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u001c\u0010\u001b\u001a\n \u0019*\u0004\u0018\u00010\u00180\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001a¨\u0006\""}, d2 = {"Lz3/i;", "Lokio/k;", "Lkotlin/Function1;", "", "", "Lkotlinx/coroutines/CompletionHandler;", "", "interruptible", "D", "", "state", "", "b", "Lokio/e;", "sink", "", "byteCount", "read", "a", "cause", "A", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "_state", "Ljava/lang/Thread;", "kotlin.jvm.PlatformType", "Ljava/lang/Thread;", "targetThread", "Lln/o;", "continuation", "Lokio/c0;", "delegate", "<init>", "(Lln/o;Lokio/c0;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class i extends k implements Function1<Throwable, Unit> {

    /* renamed from: a  reason: collision with root package name */
    private final AtomicInteger f16381a;

    /* renamed from: b  reason: collision with root package name */
    private final Thread f16382b = Thread.currentThread();

    public i(@NotNull o<?> oVar, @NotNull c0 c0Var) {
        super(c0Var);
        int i10;
        AtomicInteger atomicInteger = new AtomicInteger(1);
        this.f16381a = atomicInteger;
        oVar.e(this);
        do {
            i10 = atomicInteger.get();
            if (i10 != 1) {
                if (i10 != 3 && i10 != 4 && i10 != 5) {
                    b(i10);
                    throw new sk.i();
                }
                return;
            }
        } while (!this.f16381a.compareAndSet(i10, 1));
    }

    private final void D(boolean z10) {
        AtomicInteger atomicInteger = this.f16381a;
        while (true) {
            int i10 = atomicInteger.get();
            if (i10 == 0 || i10 == 1) {
                if (this.f16381a.compareAndSet(i10, true ^ z10 ? 1 : 0)) {
                    return;
                }
            } else if (i10 != 3) {
                if (i10 != 4) {
                    if (i10 == 5) {
                        Thread.interrupted();
                        return;
                    } else {
                        b(i10);
                        throw new sk.i();
                    }
                }
            } else if (this.f16381a.compareAndSet(i10, 4)) {
                this.f16382b.interrupt();
                this.f16381a.set(5);
                return;
            }
        }
    }

    private final Void b(int i10) {
        throw new IllegalStateException(("Illegal state: " + i10).toString());
    }

    public void A(Throwable th2) {
        AtomicInteger atomicInteger = this.f16381a;
        while (true) {
            int i10 = atomicInteger.get();
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5) {
                        b(i10);
                        throw new sk.i();
                    }
                    return;
                } else if (this.f16381a.compareAndSet(i10, 3)) {
                    return;
                }
            } else if (this.f16381a.compareAndSet(i10, 4)) {
                this.f16382b.interrupt();
                this.f16381a.set(5);
                return;
            }
        }
    }

    public final void a() {
        AtomicInteger atomicInteger = this.f16381a;
        while (true) {
            int i10 = atomicInteger.get();
            if (i10 == 0 || i10 == 3) {
                if (this.f16381a.compareAndSet(i10, 2)) {
                    return;
                }
            } else if (i10 != 4) {
                if (i10 == 5) {
                    Thread.interrupted();
                    return;
                } else {
                    b(i10);
                    throw new sk.i();
                }
            }
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        A((Throwable) obj);
        return Unit.f39065a;
    }

    /* JADX INFO: finally extract failed */
    public long read(@NotNull e eVar, long j10) {
        try {
            D(false);
            long read = super.read(eVar, j10);
            D(true);
            return read;
        } catch (Throwable th2) {
            D(true);
            throw th2;
        }
    }
}
