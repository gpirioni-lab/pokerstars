package bm;

import em.g;
import em.n;
import em.p;
import em.q;
import em.r;
import em.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.sequences.Sequence;
import nm.f;
import org.jetbrains.annotations.NotNull;

public class a implements b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final g f41265a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Function1<q, Boolean> f41266b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Function1<r, Boolean> f41267c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Map<f, List<r>> f41268d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Map<f, n> f41269e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Map<f, w> f41270f;

    /* renamed from: bm.a$a  reason: collision with other inner class name */
    static final class C0735a extends t implements Function1<r, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ a f41271l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0735a(a aVar) {
            super(1);
            this.f41271l = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull r rVar) {
            return Boolean.valueOf(((Boolean) this.f41271l.f41266b.invoke(rVar)).booleanValue() && !p.c(rVar));
        }
    }

    public a(@NotNull g gVar, @NotNull Function1<? super q, Boolean> function1) {
        this.f41265a = gVar;
        this.f41266b = function1;
        C0735a aVar = new C0735a(this);
        this.f41267c = aVar;
        Sequence r10 = q.r(z.V(gVar.A()), aVar);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object next : r10) {
            f name = ((r) next).getName();
            Object obj = linkedHashMap.get(name);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(name, obj);
            }
            ((List) obj).add(next);
        }
        this.f41268d = linkedHashMap;
        Sequence r11 = q.r(z.V(this.f41265a.getFields()), this.f41266b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object next2 : r11) {
            linkedHashMap2.put(((n) next2).getName(), next2);
        }
        this.f41269e = linkedHashMap2;
        Collection<w> m10 = this.f41265a.m();
        Function1<q, Boolean> function12 = this.f41266b;
        ArrayList arrayList = new ArrayList();
        for (T next3 : m10) {
            if (function12.invoke(next3).booleanValue()) {
                arrayList.add(next3);
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(m.d(m0.e(s.u(arrayList, 10)), 16));
        for (Object next4 : arrayList) {
            linkedHashMap3.put(((w) next4).getName(), next4);
        }
        this.f41270f = linkedHashMap3;
    }

    @NotNull
    public Set<f> a() {
        Sequence<r> r10 = q.r(z.V(this.f41265a.A()), this.f41267c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (r name : r10) {
            linkedHashSet.add(name.getName());
        }
        return linkedHashSet;
    }

    @NotNull
    public Collection<r> b(@NotNull f fVar) {
        List list = this.f41268d.get(fVar);
        return list != null ? list : r.j();
    }

    public n c(@NotNull f fVar) {
        return this.f41269e.get(fVar);
    }

    @NotNull
    public Set<f> d() {
        return this.f41270f.keySet();
    }

    @NotNull
    public Set<f> e() {
        Sequence<n> r10 = q.r(z.V(this.f41265a.getFields()), this.f41266b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (n name : r10) {
            linkedHashSet.add(name.getName());
        }
        return linkedHashSet;
    }

    public w f(@NotNull f fVar) {
        return this.f41270f.get(fVar);
    }
}
