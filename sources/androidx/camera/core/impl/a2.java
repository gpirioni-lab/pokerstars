package androidx.camera.core.impl;

import android.util.ArrayMap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.u0;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

@RequiresApi
public final class a2 extends f2 implements z1 {
    @NonNull
    private static final u0.c D = u0.c.OPTIONAL;

    private a2(TreeMap<u0.a<?>, Map<u0.c, Object>> treeMap) {
        super(treeMap);
    }

    @NonNull
    public static a2 L() {
        return new a2(new TreeMap(f2.B));
    }

    @NonNull
    public static a2 M(@NonNull u0 u0Var) {
        TreeMap treeMap = new TreeMap(f2.B);
        for (u0.a next : u0Var.c()) {
            Set<u0.c> t10 = u0Var.t(next);
            ArrayMap arrayMap = new ArrayMap();
            for (u0.c next2 : t10) {
                arrayMap.put(next2, u0Var.m(next, next2));
            }
            treeMap.put(next, arrayMap);
        }
        return new a2(treeMap);
    }

    @Nullable
    public <ValueT> ValueT N(@NonNull u0.a<ValueT> aVar) {
        return this.A.remove(aVar);
    }

    public <ValueT> void k(@NonNull u0.a<ValueT> aVar, @NonNull u0.c cVar, @Nullable ValueT valuet) {
        Map map = this.A.get(aVar);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            this.A.put(aVar, arrayMap);
            arrayMap.put(cVar, valuet);
            return;
        }
        u0.c cVar2 = (u0.c) Collections.min(map.keySet());
        if (Objects.equals(map.get(cVar2), valuet) || !t0.a(cVar2, cVar)) {
            map.put(cVar, valuet);
            return;
        }
        throw new IllegalArgumentException("Option values conflicts: " + aVar.c() + ", existing value (" + cVar2 + ")=" + map.get(cVar2) + ", conflicting (" + cVar + ")=" + valuet);
    }

    public <ValueT> void o(@NonNull u0.a<ValueT> aVar, @Nullable ValueT valuet) {
        k(aVar, D, valuet);
    }
}
