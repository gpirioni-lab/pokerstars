package fj;

import androidx.annotation.NonNull;
import bj.l;
import fj.f;
import java.util.Collection;

public abstract class m {
    protected static void c(@NonNull l lVar, @NonNull j jVar, @NonNull f.a aVar) {
        for (f.a next : aVar.e()) {
            if (next.isClosed()) {
                m b10 = jVar.b(next.name());
                if (b10 != null) {
                    b10.a(lVar, jVar, next);
                } else {
                    c(lVar, jVar, next);
                }
            }
        }
    }

    public abstract void a(@NonNull l lVar, @NonNull j jVar, @NonNull f fVar);

    @NonNull
    public abstract Collection<String> b();
}
