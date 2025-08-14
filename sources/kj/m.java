package kj;

import android.text.style.UnderlineSpan;
import androidx.annotation.NonNull;
import bj.l;
import bj.t;
import fj.f;
import fj.j;
import java.util.Arrays;
import java.util.Collection;

public class m extends fj.m {
    public void a(@NonNull l lVar, @NonNull j jVar, @NonNull f fVar) {
        if (fVar.b()) {
            fj.m.c(lVar, jVar, fVar.a());
        }
        t.j(lVar.builder(), new UnderlineSpan(), fVar.start(), fVar.end());
    }

    @NonNull
    public Collection<String> b() {
        return Arrays.asList(new String[]{"u", "ins"});
    }
}
