package l3;

import android.webkit.WebSettings;
import androidx.annotation.NonNull;
import m3.a;
import m3.g;
import m3.s;
import m3.t;
import m3.u;

public class b {
    private static s a(WebSettings webSettings) {
        return u.c().a(webSettings);
    }

    public static boolean b(@NonNull WebSettings webSettings) {
        a.e eVar = t.f12333c;
        if (eVar.b()) {
            return g.b(webSettings);
        }
        if (eVar.c()) {
            return a(webSettings).a();
        }
        throw t.a();
    }
}
