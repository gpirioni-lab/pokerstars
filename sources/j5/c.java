package j5;

import java.io.Closeable;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import ln.j0;
import ln.o1;
import ln.q1;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0004\u001a\u00020\u0003H\u0016R\u0016\u0010\b\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0011\u0010\u000f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0012"}, d2 = {"Lj5/c;", "Ljava/io/Closeable;", "Lokio/Closeable;", "", "close", "", "a", "Z", "closed", "Lln/o1;", "b", "Lln/o1;", "_dispatcher", "Lln/j0;", "()Lln/j0;", "coroutineDispatcher", "<init>", "()V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
public final class c implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    private boolean f11760a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final o1 f11761b = q1.b(Executors.newSingleThreadExecutor());

    @NotNull
    public final j0 a() {
        return this.f11761b;
    }

    public void close() {
        if (!this.f11760a) {
            this.f11761b.close();
            this.f11760a = true;
        }
    }
}
