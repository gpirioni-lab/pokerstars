package un;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import qn.e0;

final class f extends e0<f> {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final AtomicReferenceArray f46673e = new AtomicReferenceArray(e.f46672f);

    public f(long j10, f fVar, int i10) {
        super(j10, fVar, i10);
    }

    public int n() {
        return e.f46672f;
    }

    public void o(int i10, Throwable th2, @NotNull CoroutineContext coroutineContext) {
        r().set(i10, e.f46671e);
        p();
    }

    @NotNull
    public final AtomicReferenceArray r() {
        return this.f46673e;
    }

    @NotNull
    public String toString() {
        return "SemaphoreSegment[id=" + this.f45847c + ", hashCode=" + hashCode() + ']';
    }
}
