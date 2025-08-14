package kj;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bj.g;
import bj.q;
import bj.s;
import fj.f;
import java.util.Arrays;
import java.util.Collection;
import ko.w;

public class j extends h {
    @NonNull
    public Collection<String> b() {
        return Arrays.asList(new String[]{"b", "strong"});
    }

    @Nullable
    public Object d(@NonNull g gVar, @NonNull q qVar, @NonNull f fVar) {
        s sVar = gVar.c().get(w.class);
        if (sVar == null) {
            return null;
        }
        return sVar.a(gVar, qVar);
    }
}
