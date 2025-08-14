package ml;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import ml.k;
import nm.b;
import org.jetbrains.annotations.NotNull;

public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c f43864a = new c();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Set<b> f43865b;

    static {
        Set<i> set = i.NUMBER_TYPES;
        ArrayList arrayList = new ArrayList(s.u(set, 10));
        for (i c10 : set) {
            arrayList.add(k.c(c10));
        }
        List<nm.c> D0 = z.D0(z.D0(z.D0(arrayList, k.a.f43939h.l()), k.a.f43943j.l()), k.a.f43961s.l());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (nm.c m10 : D0) {
            linkedHashSet.add(b.m(m10));
        }
        f43865b = linkedHashSet;
    }

    private c() {
    }

    @NotNull
    public final Set<b> a() {
        return f43865b;
    }

    @NotNull
    public final Set<b> b() {
        return f43865b;
    }
}
