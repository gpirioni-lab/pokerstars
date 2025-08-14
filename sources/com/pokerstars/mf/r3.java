package com.pokerstars.mf;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import we.j;
import we.p1;

public class r3 extends p3 {
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    private final List<String> f31617h;

    private r3(@NonNull String str, @NonNull JsonElement jsonElement, @NonNull List<String> list) {
        super(str, jsonElement);
        this.f31617h = list;
    }

    @Nullable
    static r3 m(@NonNull String str, @NonNull JsonElement jsonElement) {
        if (jsonElement.isJsonObject()) {
            JsonElement jsonElement2 = w1.L(jsonElement).get("^");
            if (jsonElement2 == null || !jsonElement2.isJsonArray()) {
                return null;
            }
            return n(str, jsonElement, w1.H(jsonElement2));
        } else if (jsonElement.isJsonArray()) {
            return n(str, jsonElement, w1.H(jsonElement));
        } else {
            return null;
        }
    }

    @NonNull
    private static r3 n(@NonNull String str, @NonNull JsonElement jsonElement, @NonNull JsonArray jsonArray) {
        ArrayList arrayList = new ArrayList();
        Iterator<JsonElement> it = jsonArray.iterator();
        while (it.hasNext()) {
            String N = w1.N(it.next());
            if (p1.u(N)) {
                arrayList.add(N);
            }
        }
        return new r3(str, jsonElement, arrayList);
    }

    public boolean d(@NonNull String str, @NonNull Set<String> set) {
        boolean contains = this.f31617h.contains(str);
        if (!contains) {
            return contains;
        }
        return set.containsAll(this.f31617h.subList(0, this.f31617h.indexOf(str)));
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<String> e(@NonNull String str) {
        int indexOf = this.f31617h.indexOf(str);
        if (indexOf < 0) {
            return Collections.emptyList();
        }
        List<String> list = this.f31617h;
        return list.subList(indexOf + 1, list.size());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        return this.f31617h.equals(((r3) obj).f31617h);
    }

    @NonNull
    public List<String> f() {
        Set<o3> set;
        Map<j3, Set<o3>> w10 = s1.w();
        ArrayList arrayList = new ArrayList();
        if (j.e(w10) && (set = w10.get(this)) != null) {
            for (o3 E : set) {
                arrayList.add(E.E());
            }
        }
        return arrayList;
    }

    public int hashCode() {
        return (super.hashCode() * 31) + this.f31617h.hashCode();
    }

    public void i(@Nullable LinkedHashSet<String> linkedHashSet) {
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<String> l() {
        return this.f31617h;
    }
}
