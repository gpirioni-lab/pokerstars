package kj;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bj.g;
import bj.q;
import bj.s;
import fj.b;
import fj.f;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import ko.m;
import lj.c;

public class d extends h {

    /* renamed from: a  reason: collision with root package name */
    private final a f39060a;

    interface a {
        @Nullable
        lj.d a(@NonNull Map<String, String> map);
    }

    d(@NonNull a aVar) {
        this.f39060a = aVar;
    }

    @NonNull
    public static d e() {
        return new d(new e(b.a()));
    }

    @NonNull
    public Collection<String> b() {
        return Collections.singleton("img");
    }

    @Nullable
    public Object d(@NonNull g gVar, @NonNull q qVar, @NonNull f fVar) {
        s sVar;
        String str = fVar.c().get("src");
        if (TextUtils.isEmpty(str) || (sVar = gVar.c().get(m.class)) == null) {
            return null;
        }
        String b10 = gVar.a().b(str);
        lj.d a10 = this.f39060a.a(fVar.c());
        c.f39281a.d(qVar, b10);
        c.f39283c.d(qVar, a10);
        c.f39282b.d(qVar, Boolean.FALSE);
        return sVar.a(gVar, qVar);
    }
}
