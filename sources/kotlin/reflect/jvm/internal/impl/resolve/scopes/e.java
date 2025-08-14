package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import bn.i;
import bn.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.k;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.l;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.m;
import pl.u0;
import pl.y;
import pl.z0;
import pm.k;

public abstract class e extends i {

    /* renamed from: d  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f42901d = {n0.j(new e0(n0.b(e.class), "allDescriptors", "getAllDescriptors()Ljava/util/List;"))};
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final pl.e f42902b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final i f42903c;

    static final class a extends t implements Function0<List<? extends m>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ e f42904l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(e eVar) {
            super(0);
            this.f42904l = eVar;
        }

        @NotNull
        public final List<m> invoke() {
            List<y> i10 = this.f42904l.i();
            return z.C0(i10, this.f42904l.j(i10));
        }
    }

    public static final class b extends pm.i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList<m> f42905a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e f42906b;

        b(ArrayList<m> arrayList, e eVar) {
            this.f42905a = arrayList;
            this.f42906b = eVar;
        }

        public void a(@NotNull pl.b bVar) {
            k.K(bVar, (Function1<pl.b, Unit>) null);
            this.f42905a.add(bVar);
        }

        /* access modifiers changed from: protected */
        public void e(@NotNull pl.b bVar, @NotNull pl.b bVar2) {
            throw new IllegalStateException(("Conflict in scope of " + this.f42906b.l() + ": " + bVar + " vs " + bVar2).toString());
        }
    }

    public e(@NotNull n nVar, @NotNull pl.e eVar) {
        this.f42902b = eVar;
        this.f42903c = nVar.c(new a(this));
    }

    /* access modifiers changed from: private */
    public final List<m> j(List<? extends y> list) {
        Collection collection;
        ArrayList arrayList = new ArrayList(3);
        Collection<g0> i10 = this.f42902b.i().i();
        ArrayList arrayList2 = new ArrayList();
        for (g0 m10 : i10) {
            boolean unused = w.z(arrayList2, k.a.a(m10.m(), (d) null, (Function1) null, 3, (Object) null));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object next : arrayList2) {
            if (next instanceof pl.b) {
                arrayList3.add(next);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object next2 : arrayList3) {
            f name = ((pl.b) next2).getName();
            Object obj = linkedHashMap.get(name);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(name, obj);
            }
            ((List) obj).add(next2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            f fVar = (f) entry.getKey();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object next3 : (List) entry.getValue()) {
                Boolean valueOf = Boolean.valueOf(((pl.b) next3) instanceof y);
                Object obj2 = linkedHashMap2.get(valueOf);
                if (obj2 == null) {
                    obj2 = new ArrayList();
                    linkedHashMap2.put(valueOf, obj2);
                }
                ((List) obj2).add(next3);
            }
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                boolean booleanValue = ((Boolean) entry2.getKey()).booleanValue();
                List list2 = (List) entry2.getValue();
                pm.k kVar = pm.k.f45579f;
                if (booleanValue) {
                    collection = new ArrayList();
                    for (T next4 : list) {
                        if (Intrinsics.a(((y) next4).getName(), fVar)) {
                            collection.add(next4);
                        }
                    }
                } else {
                    collection = r.j();
                }
                kVar.v(fVar, list2, collection, this.f42902b, new b(arrayList, this));
            }
        }
        return jn.a.c(arrayList);
    }

    private final List<m> k() {
        return (List) bn.m.a(this.f42903c, this, f42901d[0]);
    }

    @NotNull
    public Collection<z0> b(@NotNull f fVar, @NotNull wl.b bVar) {
        List<m> k10 = k();
        jn.f fVar2 = new jn.f();
        for (T next : k10) {
            if ((next instanceof z0) && Intrinsics.a(((z0) next).getName(), fVar)) {
                fVar2.add(next);
            }
        }
        return fVar2;
    }

    @NotNull
    public Collection<u0> c(@NotNull f fVar, @NotNull wl.b bVar) {
        List<m> k10 = k();
        jn.f fVar2 = new jn.f();
        for (T next : k10) {
            if ((next instanceof u0) && Intrinsics.a(((u0) next).getName(), fVar)) {
                fVar2.add(next);
            }
        }
        return fVar2;
    }

    @NotNull
    public Collection<m> g(@NotNull d dVar, @NotNull Function1<? super f, Boolean> function1) {
        if (!dVar.a(d.f42886p.m())) {
            return r.j();
        }
        return k();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract List<y> i();

    /* access modifiers changed from: protected */
    @NotNull
    public final pl.e l() {
        return this.f42902b;
    }
}
