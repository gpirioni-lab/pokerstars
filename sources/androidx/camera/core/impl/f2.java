package androidx.camera.core.impl;

import android.util.ArrayMap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.u0;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

@RequiresApi
public class f2 implements u0 {
    protected static final Comparator<u0.a<?>> B;
    private static final f2 C;
    protected final TreeMap<u0.a<?>, Map<u0.c, Object>> A;

    static {
        e2 e2Var = new e2();
        B = e2Var;
        C = new f2(new TreeMap(e2Var));
    }

    f2(TreeMap<u0.a<?>, Map<u0.c, Object>> treeMap) {
        this.A = treeMap;
    }

    @NonNull
    public static f2 I() {
        return C;
    }

    @NonNull
    public static f2 J(@NonNull u0 u0Var) {
        if (f2.class.equals(u0Var.getClass())) {
            return (f2) u0Var;
        }
        TreeMap treeMap = new TreeMap(B);
        for (u0.a next : u0Var.c()) {
            Set<u0.c> t10 = u0Var.t(next);
            ArrayMap arrayMap = new ArrayMap();
            for (u0.c next2 : t10) {
                arrayMap.put(next2, u0Var.m(next, next2));
            }
            treeMap.put(next, arrayMap);
        }
        return new f2(treeMap);
    }

    @Nullable
    public <ValueT> ValueT a(@NonNull u0.a<ValueT> aVar) {
        Map map = this.A.get(aVar);
        if (map != null) {
            return map.get((u0.c) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }

    public boolean b(@NonNull u0.a<?> aVar) {
        return this.A.containsKey(aVar);
    }

    @NonNull
    public Set<u0.a<?>> c() {
        return Collections.unmodifiableSet(this.A.keySet());
    }

    @Nullable
    public <ValueT> ValueT d(@NonNull u0.a<ValueT> aVar, @Nullable ValueT valuet) {
        try {
            return a(aVar);
        } catch (IllegalArgumentException unused) {
            return valuet;
        }
    }

    @NonNull
    public u0.c e(@NonNull u0.a<?> aVar) {
        Map map = this.A.get(aVar);
        if (map != null) {
            return (u0.c) Collections.min(map.keySet());
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x001a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void l(@androidx.annotation.NonNull java.lang.String r4, @androidx.annotation.NonNull androidx.camera.core.impl.u0.b r5) {
        /*
            r3 = this;
            java.lang.Class<java.lang.Void> r0 = java.lang.Void.class
            androidx.camera.core.impl.u0$a r0 = androidx.camera.core.impl.u0.a.a(r4, r0)
            java.util.TreeMap<androidx.camera.core.impl.u0$a<?>, java.util.Map<androidx.camera.core.impl.u0$c, java.lang.Object>> r1 = r3.A
            java.util.SortedMap r0 = r1.tailMap(r0)
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0014:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x003d
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            androidx.camera.core.impl.u0$a r2 = (androidx.camera.core.impl.u0.a) r2
            java.lang.String r2 = r2.c()
            boolean r2 = r2.startsWith(r4)
            if (r2 != 0) goto L_0x0031
            goto L_0x003d
        L_0x0031:
            java.lang.Object r1 = r1.getKey()
            androidx.camera.core.impl.u0$a r1 = (androidx.camera.core.impl.u0.a) r1
            boolean r1 = r5.a(r1)
            if (r1 != 0) goto L_0x0014
        L_0x003d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.f2.l(java.lang.String, androidx.camera.core.impl.u0$b):void");
    }

    @Nullable
    public <ValueT> ValueT m(@NonNull u0.a<ValueT> aVar, @NonNull u0.c cVar) {
        Map map = this.A.get(aVar);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + aVar);
        } else if (map.containsKey(cVar)) {
            return map.get(cVar);
        } else {
            throw new IllegalArgumentException("Option does not exist: " + aVar + " with priority=" + cVar);
        }
    }

    @NonNull
    public Set<u0.c> t(@NonNull u0.a<?> aVar) {
        Map map = this.A.get(aVar);
        if (map == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(map.keySet());
    }
}
