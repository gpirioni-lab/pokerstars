package kj;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bj.g;
import bj.q;
import bj.s;
import cj.b;
import fj.f;
import java.util.Arrays;
import java.util.Collection;
import ko.j;

public class c extends h {
    @NonNull
    public Collection<String> b() {
        return Arrays.asList(new String[]{"h1", "h2", "h3", "h4", "h5", "h6"});
    }

    @Nullable
    public Object d(@NonNull g gVar, @NonNull q qVar, @NonNull f fVar) {
        int i10;
        s sVar = gVar.c().get(j.class);
        if (sVar == null) {
            return null;
        }
        try {
            i10 = Integer.parseInt(fVar.name().substring(1));
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
            i10 = 0;
        }
        if (i10 < 1 || i10 > 6) {
            return null;
        }
        b.f30379d.d(qVar, Integer.valueOf(i10));
        return sVar.a(gVar, qVar);
    }
}
