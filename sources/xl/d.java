package xl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.c;
import nm.f;
import org.jetbrains.annotations.NotNull;
import rm.b;
import rm.g;
import rm.j;

public final class d extends a<c> {
    public d(@NotNull x xVar) {
        super(xVar);
    }

    private final List<String> y(g<?> gVar) {
        if (gVar instanceof b) {
            ArrayList arrayList = new ArrayList();
            for (g y10 : (Iterable) ((b) gVar).b()) {
                boolean unused = w.z(arrayList, y(y10));
            }
            return arrayList;
        } else if (gVar instanceof j) {
            return q.e(((j) gVar).c().g());
        } else {
            return r.j();
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: u */
    public Iterable<String> b(@NotNull c cVar, boolean z10) {
        List<String> list;
        Map<f, g<?>> a10 = cVar.a();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry next : a10.entrySet()) {
            f fVar = (f) next.getKey();
            g gVar = (g) next.getValue();
            if (!z10 || Intrinsics.a(fVar, b0.f46759c)) {
                list = y(gVar);
            } else {
                list = r.j();
            }
            boolean unused = w.z(arrayList, list);
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    /* renamed from: v */
    public nm.c i(@NotNull c cVar) {
        return cVar.f();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: w */
    public Object j(@NotNull c cVar) {
        return tm.c.i(cVar);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r1 = r1.getAnnotations();
     */
    @org.jetbrains.annotations.NotNull
    /* renamed from: x */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Iterable<kotlin.reflect.jvm.internal.impl.descriptors.annotations.c> k(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.c r1) {
        /*
            r0 = this;
            pl.e r1 = tm.c.i(r1)
            if (r1 == 0) goto L_0x000d
            kotlin.reflect.jvm.internal.impl.descriptors.annotations.g r1 = r1.getAnnotations()
            if (r1 == 0) goto L_0x000d
            goto L_0x0011
        L_0x000d:
            java.util.List r1 = kotlin.collections.r.j()
        L_0x0011:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: xl.d.k(kotlin.reflect.jvm.internal.impl.descriptors.annotations.c):java.lang.Iterable");
    }
}
