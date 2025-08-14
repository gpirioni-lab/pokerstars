package u5;

import java.util.HashMap;
import java.util.Map;
import r5.f;

final class s {

    /* renamed from: a  reason: collision with root package name */
    private final Map<f, l<?>> f15569a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map<f, l<?>> f15570b = new HashMap();

    s() {
    }

    private Map<f, l<?>> b(boolean z10) {
        return z10 ? this.f15570b : this.f15569a;
    }

    /* access modifiers changed from: package-private */
    public l<?> a(f fVar, boolean z10) {
        return b(z10).get(fVar);
    }

    /* access modifiers changed from: package-private */
    public void c(f fVar, l<?> lVar) {
        b(lVar.p()).put(fVar, lVar);
    }

    /* access modifiers changed from: package-private */
    public void d(f fVar, l<?> lVar) {
        Map<f, l<?>> b10 = b(lVar.p());
        if (lVar.equals(b10.get(fVar))) {
            b10.remove(fVar);
        }
    }
}
