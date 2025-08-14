package b5;

import f5.f;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003B\u0015\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\f\u0010\rJ!\u0010\b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n¨\u0006\u000e"}, d2 = {"Lb5/q;", "", "T", "Lb5/b;", "Lf5/f;", "reader", "Lb5/i;", "customScalarAdapters", "a", "(Lf5/f;Lb5/i;)Ljava/lang/Object;", "Lb5/b;", "wrappedAdapter", "<init>", "(Lb5/b;)V", "apollo-api"}, k = 1, mv = {1, 5, 1})
public final class q<T> implements b<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final b<T> f8120a;

    public q(@NotNull b<T> bVar) {
        this.f8120a = bVar;
        if (!(!(bVar instanceof q))) {
            throw new IllegalStateException("The adapter is already nullable".toString());
        }
    }

    public T a(@NotNull f fVar, @NotNull i iVar) {
        if (fVar.peek() != f.a.NULL) {
            return this.f8120a.a(fVar, iVar);
        }
        fVar.skipValue();
        return null;
    }
}
