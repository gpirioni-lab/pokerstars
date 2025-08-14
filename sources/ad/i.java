package ad;

import com.nimbusds.jose.shaded.gson.e;
import com.nimbusds.jose.shaded.gson.s;
import com.nimbusds.jose.shaded.gson.t;
import com.nimbusds.jose.shaded.gson.u;
import com.nimbusds.jose.shaded.gson.v;
import ed.b;
import java.io.IOException;

public final class i extends u<Object> {

    /* renamed from: c  reason: collision with root package name */
    private static final v f19078c = e(s.DOUBLE);

    /* renamed from: a  reason: collision with root package name */
    private final e f19079a;

    /* renamed from: b  reason: collision with root package name */
    private final t f19080b;

    class a implements v {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ t f19081a;

        a(t tVar) {
            this.f19081a = tVar;
        }

        public <T> u<T> a(e eVar, dd.a<T> aVar) {
            if (aVar.c() == Object.class) {
                return new i(eVar, this.f19081a, (a) null);
            }
            return null;
        }
    }

    /* synthetic */ i(e eVar, t tVar, a aVar) {
        this(eVar, tVar);
    }

    public static v d(t tVar) {
        if (tVar == s.DOUBLE) {
            return f19078c;
        }
        return e(tVar);
    }

    private static v e(t tVar) {
        return new a(tVar);
    }

    public void c(b bVar, Object obj) throws IOException {
        if (obj == null) {
            bVar.X();
            return;
        }
        u<?> g10 = this.f19079a.g(obj.getClass());
        if (g10 instanceof i) {
            bVar.g();
            bVar.u();
            return;
        }
        g10.c(bVar, obj);
    }

    private i(e eVar, t tVar) {
        this.f19079a = eVar;
        this.f19080b = tVar;
    }
}
