package b5;

import f5.f;
import f5.h;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lb5/r;", "T", "Lb5/b;", "Lf5/f;", "reader", "Lb5/i;", "customScalarAdapters", "a", "(Lf5/f;Lb5/i;)Ljava/lang/Object;", "Lb5/b;", "wrappedAdapter", "", "b", "Z", "buffered", "<init>", "(Lb5/b;Z)V", "apollo-api"}, k = 1, mv = {1, 5, 1})
public final class r<T> implements b<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final b<T> f8121a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f8122b;

    public r(@NotNull b<T> bVar, boolean z10) {
        this.f8121a = bVar;
        this.f8122b = z10;
    }

    public T a(@NotNull f fVar, @NotNull i iVar) {
        if (this.f8122b) {
            fVar = h.f11286j.a(fVar);
        }
        fVar.f();
        T a10 = this.f8121a.a(fVar, iVar);
        fVar.j();
        return a10;
    }
}
