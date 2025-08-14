package b5;

import f5.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B\u0015\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lb5/p;", "T", "Lb5/b;", "", "Lf5/f;", "reader", "Lb5/i;", "customScalarAdapters", "b", "a", "Lb5/b;", "wrappedAdapter", "<init>", "(Lb5/b;)V", "apollo-api"}, k = 1, mv = {1, 5, 1})
public final class p<T> implements b<List<T>> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final b<T> f8119a;

    public p(@NotNull b<T> bVar) {
        this.f8119a = bVar;
    }

    @NotNull
    /* renamed from: b */
    public List<T> a(@NotNull f fVar, @NotNull i iVar) {
        fVar.i();
        ArrayList arrayList = new ArrayList();
        while (fVar.hasNext()) {
            arrayList.add(this.f8119a.a(fVar, iVar));
        }
        fVar.h();
        return arrayList;
    }
}
