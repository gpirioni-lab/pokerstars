package zf;

import com.google.gson.JsonArray;
import com.pokerstars.mf.k3;
import com.pokerstars.mf.s1;
import com.pokerstars.mf.t1;
import java.util.List;
import vf.k;

public final class e {
    /* access modifiers changed from: private */
    public static final int d(String str) {
        boolean z10;
        if (k3.f31309b.a(str)) {
            k.a aVar = k.c().get(s.n1(str.substring(6)).toString());
            if (aVar == null || !aVar.c()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                return 1;
            }
        } else if (t1.n()) {
            return s1.m(str);
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public static final String e(String str) {
        return str.substring(s.l0(str, ":", 0, false, 6, (Object) null) + 1);
    }

    /* access modifiers changed from: private */
    public static final JsonArray f(List<String> list) {
        JsonArray jsonArray = new JsonArray();
        for (String add : list) {
            jsonArray.add(add);
        }
        return jsonArray;
    }
}
