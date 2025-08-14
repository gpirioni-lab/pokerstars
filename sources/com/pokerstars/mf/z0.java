package com.pokerstars.mf;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class z0 {
    private final LinkedHashSet<String> b(t3 t3Var, Map<j3, ? extends LinkedHashSet<String>> map) {
        LinkedHashSet<String> c10;
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        JsonObject u10 = w1.u(t3Var.f31534g, "data");
        String N = w1.N(u10.get("catId"));
        JsonObject L = w1.L(u10.get(SessionDescription.ATTR_RANGE));
        if (!(N == null || (c10 = c(map, N)) == null || c10.size() <= 0)) {
            ArrayList arrayList = new ArrayList(c10);
            int size = c10.size();
            int max = Math.max(0, w1.K(L.get("pos"), 0));
            int min = Math.min(size, w1.K(L.get("len"), size)) + max;
            for (int i10 = 0; i10 < size; i10++) {
                boolean z10 = true;
                if (max > i10 || i10 > min - 1) {
                    z10 = false;
                }
                if (z10) {
                    linkedHashSet.add(arrayList.get(i10));
                }
            }
        }
        return linkedHashSet;
    }

    private final LinkedHashSet<String> c(Map<j3, ? extends LinkedHashSet<String>> map, String str) {
        for (Map.Entry next : map.entrySet()) {
            LinkedHashSet<String> linkedHashSet = (LinkedHashSet) next.getValue();
            if (Intrinsics.a(((j3) next.getKey()).a(), str)) {
                return linkedHashSet;
            }
        }
        return null;
    }

    public final void a(@NotNull Map<j3, LinkedHashSet<String>> map) {
        for (j3 next : map.keySet()) {
            if (next.g().size() > 0) {
                List<String> g10 = next.g();
                LinkedHashSet linkedHashSet = map.get(next);
                if (linkedHashSet != null) {
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet(linkedHashSet.size());
                    for (String next2 : g10) {
                        for (String str : z.T0(linkedHashSet)) {
                            if (r.B(str, next2, true)) {
                                linkedHashSet2.add(str);
                                linkedHashSet.remove(str);
                            }
                        }
                    }
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        linkedHashSet2.add(it.next());
                        it.remove();
                    }
                    LinkedHashSet linkedHashSet3 = map.get(next);
                    if (linkedHashSet3 != null) {
                        linkedHashSet3.addAll(linkedHashSet2);
                    }
                }
            }
        }
    }

    @NotNull
    public final Map<j3, LinkedHashSet<String>> d(@NotNull List<? extends j3> list, @NotNull Map<j3, ? extends LinkedHashSet<String>> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (j3 j3Var : list) {
            if (j3Var instanceof t3) {
                t3 t3Var = (t3) j3Var;
                if (t3Var.f31533f) {
                    linkedHashMap.put(j3Var, b(t3Var, map));
                }
            }
        }
        return linkedHashMap;
    }

    public final boolean e(@NotNull JsonObject jsonObject) {
        JsonObject L = w1.L(jsonObject.get("data"));
        if (!L.has("catId") || !L.has(SessionDescription.ATTR_RANGE)) {
            return false;
        }
        return true;
    }
}
