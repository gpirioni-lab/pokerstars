package androidx.room;

import androidx.room.m0;
import c3.k;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\b\u001a\u00020\u0001\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Landroidx/room/g0;", "Lc3/k$c;", "Lc3/k$b;", "configuration", "Lc3/k;", "create", "a", "Lc3/k$c;", "delegate", "Ljava/util/concurrent/Executor;", "b", "Ljava/util/concurrent/Executor;", "queryCallbackExecutor", "Landroidx/room/m0$g;", "c", "Landroidx/room/m0$g;", "queryCallback", "<init>", "(Lc3/k$c;Ljava/util/concurrent/Executor;Landroidx/room/m0$g;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class g0 implements k.c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final k.c f6617a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Executor f6618b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final m0.g f6619c;

    public g0(@NotNull k.c cVar, @NotNull Executor executor, @NotNull m0.g gVar) {
        this.f6617a = cVar;
        this.f6618b = executor;
        this.f6619c = gVar;
    }

    @NotNull
    public k create(@NotNull k.b bVar) {
        return new f0(this.f6617a.create(bVar), this.f6618b, this.f6619c);
    }
}
