package ul;

import em.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nm.f;
import org.jetbrains.annotations.NotNull;

public final class j extends f implements e {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Object[] f46607c;

    public j(f fVar, @NotNull Object[] objArr) {
        super(fVar, (DefaultConstructorMarker) null);
        this.f46607c = objArr;
    }

    @NotNull
    public List<f> getElements() {
        Object[] objArr = this.f46607c;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object a10 : objArr) {
            arrayList.add(f.f46604b.a(a10, (f) null));
        }
        return arrayList;
    }
}
