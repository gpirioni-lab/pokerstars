package com.pokerstars.mf;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.urbanairship.actions.FetchDeviceInfoAction;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import we.p1;

class t3 extends p3 {
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    private final List<String> f31711h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    private final Map<String, String> f31712i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    private final Set<String> f31713j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private final String f31714k;

    private t3(@NonNull String str, @NonNull JsonElement jsonElement, @NonNull List<String> list) {
        super(str, jsonElement);
        this.f31713j = new HashSet();
        this.f31714k = null;
        this.f31711h = list;
        this.f31712i = new HashMap();
    }

    private boolean l(o3 o3Var) {
        String n10 = o3Var.n();
        boolean contains = this.f31711h.contains(n10);
        if (contains && !this.f31712i.containsKey(n10)) {
            this.f31712i.put(n10, o3Var.E().toLowerCase(Locale.ROOT));
        }
        return contains;
    }

    @Nullable
    static t3 m(@NonNull String str, @NonNull JsonElement jsonElement) {
        JsonObject L = w1.L(jsonElement);
        if (!w1.I(L.get("virtual"), false)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (new z0().e(L)) {
            return new t3(str, jsonElement, (List<String>) arrayList, true);
        }
        if (w1.B(L.get("data"))) {
            Iterator<JsonElement> it = w1.H(L.get("data")).iterator();
            while (it.hasNext()) {
                String N = w1.N(it.next());
                if (p1.u(N)) {
                    arrayList.add(N.toLowerCase(Locale.ROOT));
                }
            }
            return new t3(str, jsonElement, arrayList);
        }
        JsonObject L2 = w1.L(L.get("data"));
        String N2 = w1.N(L2.get("catId"));
        String N3 = w1.N(L2.get(FetchDeviceInfoAction.TAGS_KEY));
        if (N2 == null || N3 == null) {
            return new t3(str, jsonElement, arrayList);
        }
        return new t3(str, jsonElement, N3, N2);
    }

    public boolean c(@NonNull o3 o3Var) {
        String str;
        String E = o3Var.E();
        if (!this.f31713j.isEmpty() && (str = this.f31714k) != null) {
            boolean A = s1.A(str, E);
            if (!o3Var.o().n(this.f31713j) || !A) {
                return false;
            }
            return true;
        } else if (E == null) {
            return false;
        } else {
            if (this.f31711h.contains(E.toLowerCase(Locale.ROOT)) || l(o3Var)) {
                return true;
            }
            return false;
        }
    }

    public boolean equals(Object obj) {
        boolean z10;
        String str;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        t3 t3Var = (t3) obj;
        boolean equals = this.f31713j.equals(t3Var.f31713j);
        String str2 = this.f31714k;
        if (str2 == null || (str = t3Var.f31714k) == null || !str2.equals(str)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!this.f31711h.equals(t3Var.f31711h) || !equals || !z10) {
            return false;
        }
        return true;
    }

    @NonNull
    public List<String> f() {
        return this.f31711h;
    }

    public int hashCode() {
        int i10;
        int hashCode = super.hashCode();
        int hashCode2 = this.f31713j.hashCode();
        String str = this.f31714k;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        return (hashCode * 31) + this.f31711h.hashCode() + hashCode2 + i10;
    }

    public void i(@Nullable LinkedHashSet<String> linkedHashSet) {
        if (linkedHashSet != null) {
            LinkedList linkedList = new LinkedList();
            Iterator<String> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                linkedList.add(it.next().toLowerCase(Locale.ROOT));
            }
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            for (String next : this.f31711h) {
                if (linkedList.contains(next.toLowerCase(Locale.ROOT))) {
                    linkedHashSet2.add(next);
                }
                if (this.f31712i.containsKey(next)) {
                    linkedHashSet2.add(this.f31712i.get(next));
                }
            }
            if (!this.f31711h.isEmpty()) {
                linkedHashSet.clear();
                linkedHashSet.addAll(linkedHashSet2);
            }
        }
    }

    private t3(@NonNull String str, @NonNull JsonElement jsonElement, @NonNull List<String> list, boolean z10) {
        super(str, jsonElement);
        this.f31713j = new HashSet();
        this.f31714k = null;
        this.f31711h = list;
        this.f31533f = z10;
        this.f31712i = new HashMap();
    }

    private t3(@NonNull String str, @NonNull JsonElement jsonElement, @NonNull String str2, @NonNull String str3) {
        super(str, jsonElement);
        this.f31713j = new HashSet();
        for (String str4 : str2.split("\\|")) {
            if (p1.u(str4)) {
                this.f31713j.add(str4.toLowerCase(Locale.ROOT));
            }
        }
        this.f31714k = str3;
        this.f31711h = new ArrayList();
        this.f31712i = new HashMap();
    }
}
