package yl;

import em.b;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.m;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.n;
import kotlin.reflect.jvm.internal.impl.types.error.j;
import kotlin.reflect.jvm.internal.impl.types.g0;
import ml.k;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.h0;
import pl.j1;
import rm.g;
import sk.y;

public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final d f46920a = new d();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Map<String, EnumSet<n>> f46921b = n0.l(y.a("PACKAGE", EnumSet.noneOf(n.class)), y.a("TYPE", EnumSet.of(n.CLASS, n.FILE)), y.a("ANNOTATION_TYPE", EnumSet.of(n.ANNOTATION_CLASS)), y.a("TYPE_PARAMETER", EnumSet.of(n.TYPE_PARAMETER)), y.a("FIELD", EnumSet.of(n.FIELD)), y.a("LOCAL_VARIABLE", EnumSet.of(n.LOCAL_VARIABLE)), y.a("PARAMETER", EnumSet.of(n.VALUE_PARAMETER)), y.a("CONSTRUCTOR", EnumSet.of(n.CONSTRUCTOR)), y.a("METHOD", EnumSet.of(n.FUNCTION, n.PROPERTY_GETTER, n.PROPERTY_SETTER)), y.a("TYPE_USE", EnumSet.of(n.TYPE)));
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final Map<String, m> f46922c = n0.l(y.a("RUNTIME", m.RUNTIME), y.a("CLASS", m.BINARY), y.a("SOURCE", m.SOURCE));

    static final class a extends t implements Function1<h0, g0> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f46923l = new a();

        a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final g0 invoke(@NotNull h0 h0Var) {
            g0 g0Var;
            j1 b10 = a.b(c.f46915a.d(), h0Var.l().o(k.a.H));
            if (b10 != null) {
                g0Var = b10.getType();
            } else {
                g0Var = null;
            }
            if (g0Var == null) {
                return kotlin.reflect.jvm.internal.impl.types.error.k.d(j.UNMAPPED_ANNOTATION_TARGET_TYPE, new String[0]);
            }
            return g0Var;
        }
    }

    private d() {
    }

    public final g<?> a(b bVar) {
        em.m mVar;
        String str;
        if (bVar instanceof em.m) {
            mVar = (em.m) bVar;
        } else {
            mVar = null;
        }
        if (mVar == null) {
            return null;
        }
        Map<String, m> map = f46922c;
        f d10 = mVar.d();
        if (d10 != null) {
            str = d10.c();
        } else {
            str = null;
        }
        m mVar2 = map.get(str);
        if (mVar2 != null) {
            return new rm.j(nm.b.m(k.a.K), f.m(mVar2.name()));
        }
        return null;
    }

    @NotNull
    public final Set<n> b(String str) {
        EnumSet enumSet = f46921b.get(str);
        return enumSet != null ? enumSet : t0.e();
    }

    @NotNull
    public final g<?> c(@NotNull List<? extends b> list) {
        String str;
        ArrayList<em.m> arrayList = new ArrayList<>();
        for (T next : list) {
            if (next instanceof em.m) {
                arrayList.add(next);
            }
        }
        ArrayList<n> arrayList2 = new ArrayList<>();
        for (em.m d10 : arrayList) {
            d dVar = f46920a;
            f d11 = d10.d();
            if (d11 != null) {
                str = d11.c();
            } else {
                str = null;
            }
            boolean unused = w.z(arrayList2, dVar.b(str));
        }
        ArrayList arrayList3 = new ArrayList(s.u(arrayList2, 10));
        for (n name : arrayList2) {
            arrayList3.add(new rm.j(nm.b.m(k.a.J), f.m(name.name())));
        }
        return new rm.b(arrayList3, a.f46923l);
    }
}
