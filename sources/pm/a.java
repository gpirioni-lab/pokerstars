package pm;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.d;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.k;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.e0;
import pl.e1;
import pl.l0;
import pl.m;
import tm.c;

public final class a extends p {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f45565a = new a();

    /* renamed from: pm.a$a  reason: collision with other inner class name */
    public static final class C0842a<T> implements Comparator {
        public final int compare(T t10, T t11) {
            return b.a(c.l((e) t10).b(), c.l((e) t11).b());
        }
    }

    private a() {
    }

    private static final void b(e eVar, LinkedHashSet<e> linkedHashSet, h hVar, boolean z10) {
        for (m mVar : k.a.a(hVar, d.f42890t, (Function1) null, 2, (Object) null)) {
            if (mVar instanceof e) {
                e eVar2 = (e) mVar;
                if (eVar2.k0()) {
                    pl.h e10 = hVar.e(eVar2.getName(), wl.d.WHEN_GET_ALL_DESCRIPTORS);
                    if (e10 instanceof e) {
                        eVar2 = (e) e10;
                    } else if (e10 instanceof e1) {
                        eVar2 = ((e1) e10).r();
                    } else {
                        eVar2 = null;
                    }
                }
                if (eVar2 != null) {
                    if (e.z(eVar2, eVar)) {
                        linkedHashSet.add(eVar2);
                    }
                    if (z10) {
                        b(eVar, linkedHashSet, eVar2.R(), z10);
                    }
                }
            }
        }
    }

    @NotNull
    public Collection<e> a(@NotNull e eVar, boolean z10) {
        m mVar;
        m mVar2;
        if (eVar.q() != e0.SEALED) {
            return r.j();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (!z10) {
            mVar = eVar.b();
        } else {
            Iterator<m> it = c.q(eVar).iterator();
            while (true) {
                if (!it.hasNext()) {
                    mVar2 = null;
                    break;
                }
                mVar2 = it.next();
                if (mVar2 instanceof l0) {
                    break;
                }
            }
            mVar = mVar2;
        }
        if (mVar instanceof l0) {
            b(eVar, linkedHashSet, ((l0) mVar).m(), z10);
        }
        b(eVar, linkedHashSet, eVar.R(), true);
        return z.L0(linkedHashSet, new C0842a());
    }
}
