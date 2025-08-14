package j5;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import on.g;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003R\u001b\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lj5/a;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "Lon/g;", "owner", "", "a", "Lon/g;", "getOwner", "()Lon/g;", "<init>", "(Lon/g;)V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
final class a extends CancellationException {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final g<?> f11756a;

    public a(@NotNull g<?> gVar) {
        super("Flow was aborted, no more elements needed");
        this.f11756a = gVar;
    }

    public final void a(@NotNull g<?> gVar) {
        if (this.f11756a != gVar) {
            throw this;
        }
    }
}
