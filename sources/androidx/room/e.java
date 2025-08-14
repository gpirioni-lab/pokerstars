package androidx.room;

import c3.k;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0001\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0007\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Landroidx/room/e;", "Lc3/k$c;", "Lc3/k$b;", "configuration", "Landroidx/room/d;", "a", "Lc3/k$c;", "delegate", "Landroidx/room/c;", "b", "Landroidx/room/c;", "autoCloser", "<init>", "(Lc3/k$c;Landroidx/room/c;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class e implements k.c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final k.c f6601a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final c f6602b;

    public e(@NotNull k.c cVar, @NotNull c cVar2) {
        this.f6601a = cVar;
        this.f6602b = cVar2;
    }

    @NotNull
    /* renamed from: a */
    public d create(@NotNull k.b bVar) {
        return new d(this.f6601a.create(bVar), this.f6602b);
    }
}
