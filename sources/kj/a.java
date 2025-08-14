package kj;

import androidx.annotation.NonNull;
import bj.g;
import bj.l;
import bj.s;
import bj.t;
import fj.f;
import fj.j;
import fj.m;
import java.util.Collection;
import java.util.Collections;
import ko.b;

public class a extends m {
    public void a(@NonNull l lVar, @NonNull j jVar, @NonNull f fVar) {
        if (fVar.b()) {
            m.c(lVar, jVar, fVar.a());
        }
        g v10 = lVar.v();
        s sVar = v10.c().get(b.class);
        if (sVar != null) {
            t.j(lVar.builder(), sVar.a(v10, lVar.n()), fVar.start(), fVar.end());
        }
    }

    @NonNull
    public Collection<String> b() {
        return Collections.singleton("blockquote");
    }
}
