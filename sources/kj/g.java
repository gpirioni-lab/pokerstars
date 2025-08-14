package kj;

import androidx.annotation.NonNull;
import bj.l;
import bj.q;
import bj.s;
import bj.t;
import cj.b;
import fj.f;
import fj.j;
import fj.m;
import java.util.Arrays;
import java.util.Collection;
import ko.r;

public class g extends m {
    private static int d(@NonNull f.a aVar) {
        int i10 = 0;
        while (true) {
            aVar = aVar.d();
            if (aVar == null) {
                return i10;
            }
            if ("ul".equals(aVar.name()) || "ol".equals(aVar.name())) {
                i10++;
            }
        }
    }

    public void a(@NonNull l lVar, @NonNull j jVar, @NonNull f fVar) {
        if (fVar.b()) {
            f.a a10 = fVar.a();
            boolean equals = "ol".equals(a10.name());
            boolean equals2 = "ul".equals(a10.name());
            if (equals || equals2) {
                bj.g v10 = lVar.v();
                q n10 = lVar.n();
                s sVar = v10.c().get(r.class);
                int d10 = d(a10);
                int i10 = 1;
                for (f.a next : a10.e()) {
                    m.c(lVar, jVar, next);
                    if (sVar != null && "li".equals(next.name())) {
                        if (equals) {
                            b.f30376a.d(n10, b.a.ORDERED);
                            b.f30378c.d(n10, Integer.valueOf(i10));
                            i10++;
                        } else {
                            b.f30376a.d(n10, b.a.BULLET);
                            b.f30377b.d(n10, Integer.valueOf(d10));
                        }
                        t.j(lVar.builder(), sVar.a(v10, n10), next.start(), next.end());
                    }
                }
            }
        }
    }

    @NonNull
    public Collection<String> b() {
        return Arrays.asList(new String[]{"ol", "ul"});
    }
}
