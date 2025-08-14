package tl;

import gm.i;
import gm.r;
import gm.s;
import hm.a;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.b;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import nm.b;
import nm.c;
import org.jetbrains.annotations.NotNull;
import rl.m;
import um.d;

public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final i f46511a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final g f46512b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ConcurrentHashMap<b, h> f46513c = new ConcurrentHashMap<>();

    public a(@NotNull i iVar, @NotNull g gVar) {
        this.f46511a = iVar;
        this.f46512b = gVar;
    }

    @NotNull
    public final h a(@NotNull f fVar) {
        List<s> list;
        ConcurrentHashMap<b, h> concurrentHashMap = this.f46513c;
        b g10 = fVar.g();
        h hVar = concurrentHashMap.get(g10);
        if (hVar == null) {
            c h10 = fVar.g().h();
            if (fVar.c().c() == a.C0757a.MULTIFILE_CLASS) {
                List<String> f10 = fVar.c().f();
                list = new ArrayList<>();
                for (String d10 : f10) {
                    s b10 = r.b(this.f46512b, b.m(d.d(d10).e()), jn.c.a(this.f46511a.d().g()));
                    if (b10 != null) {
                        list.add(b10);
                    }
                }
            } else {
                list = q.e(fVar);
            }
            m mVar = new m(this.f46511a.d().p(), h10);
            ArrayList arrayList = new ArrayList();
            for (s b11 : list) {
                h b12 = this.f46511a.b(mVar, b11);
                if (b12 != null) {
                    arrayList.add(b12);
                }
            }
            List T0 = z.T0(arrayList);
            b.a aVar = kotlin.reflect.jvm.internal.impl.resolve.scopes.b.f42867d;
            h a10 = aVar.a("package " + h10 + " (" + fVar + ')', T0);
            h putIfAbsent = concurrentHashMap.putIfAbsent(g10, a10);
            if (putIfAbsent == null) {
                hVar = a10;
            } else {
                hVar = putIfAbsent;
            }
        }
        return hVar;
    }
}
