package kj;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bj.g;
import bj.l;
import bj.q;
import bj.t;
import fj.f;
import fj.j;
import fj.m;

public abstract class h extends m {
    public void a(@NonNull l lVar, @NonNull j jVar, @NonNull f fVar) {
        if (fVar.b()) {
            m.c(lVar, jVar, fVar.a());
        }
        Object d10 = d(lVar.v(), lVar.n(), fVar);
        if (d10 != null) {
            t.j(lVar.builder(), d10, fVar.start(), fVar.end());
        }
    }

    @Nullable
    public abstract Object d(@NonNull g gVar, @NonNull q qVar, @NonNull f fVar);
}
