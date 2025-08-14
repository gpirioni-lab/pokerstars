package ml;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.r1;
import nm.b;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.h;
import pl.l0;
import pl.m;
import sk.y;

public final class o {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final o f43978a = new o();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Set<f> f43979b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final Set<f> f43980c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final HashMap<b, b> f43981d = new HashMap<>();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final HashMap<b, b> f43982e = new HashMap<>();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final HashMap<m, f> f43983f = n0.k(y.a(m.UBYTEARRAY, f.m("ubyteArrayOf")), y.a(m.USHORTARRAY, f.m("ushortArrayOf")), y.a(m.UINTARRAY, f.m("uintArrayOf")), y.a(m.ULONGARRAY, f.m("ulongArrayOf")));
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final Set<f> f43984g;

    static {
        n[] values = n.values();
        ArrayList arrayList = new ArrayList(values.length);
        for (n typeName : values) {
            arrayList.add(typeName.getTypeName());
        }
        f43979b = z.X0(arrayList);
        m[] values2 = m.values();
        ArrayList arrayList2 = new ArrayList(values2.length);
        for (m typeName2 : values2) {
            arrayList2.add(typeName2.getTypeName());
        }
        f43980c = z.X0(arrayList2);
        n[] values3 = n.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (n arrayClassId : values3) {
            linkedHashSet.add(arrayClassId.getArrayClassId().j());
        }
        f43984g = linkedHashSet;
        for (n nVar : n.values()) {
            f43981d.put(nVar.getArrayClassId(), nVar.getClassId());
            f43982e.put(nVar.getClassId(), nVar.getArrayClassId());
        }
    }

    private o() {
    }

    public static final boolean d(@NotNull g0 g0Var) {
        h n10;
        if (!r1.w(g0Var) && (n10 = g0Var.K0().n()) != null) {
            return f43978a.c(n10);
        }
        return false;
    }

    public final b a(@NotNull b bVar) {
        return f43981d.get(bVar);
    }

    public final boolean b(@NotNull f fVar) {
        return f43984g.contains(fVar);
    }

    public final boolean c(@NotNull m mVar) {
        m b10 = mVar.b();
        if (!(b10 instanceof l0) || !Intrinsics.a(((l0) b10).f(), k.f43920v) || !f43979b.contains(mVar.getName())) {
            return false;
        }
        return true;
    }
}
