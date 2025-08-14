package com.pokerstars.mf;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.NotNull;
import sk.y;
import we.h;

public final class c4 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c4 f31038a = new c4();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Map<String, String> f31039b = m0.f(y.a("TEMP_TXTMOB_MIGRATION_MESSAGE", "This application is under maintenance getting an update. Please check back in soon!"));

    private c4() {
    }

    private final String b(String str, List<String> list) {
        ArrayList<Pair> arrayList = new ArrayList<>(s.u(list, 10));
        int i10 = 0;
        for (T next : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                r.t();
            }
            arrayList.add(y.a("%" + i10, (String) next));
            i10 = i11;
        }
        String str2 = str;
        for (Pair pair : arrayList) {
            str2 = r.L(str2, (String) pair.a(), (String) pair.b(), false, 4, (Object) null);
        }
        return str2;
    }

    public final void a() {
    }

    public final String c(@NotNull String str, @NotNull String... strArr) {
        Map<String, String> map = f31039b;
        if (map.containsKey(str)) {
            String str2 = map.get(str);
            if (str2 != null) {
                return b(str2, m.r0(strArr));
            }
            return null;
        }
        String n10 = n0.b(c4.class).n();
        h.w("А temporary translation tag is missing from the list of pending translations", n10, "The missing tag is: " + str);
        return null;
    }
}
