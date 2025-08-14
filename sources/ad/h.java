package ad;

import com.nimbusds.jose.shaded.gson.e;
import com.nimbusds.jose.shaded.gson.s;
import com.nimbusds.jose.shaded.gson.t;
import com.nimbusds.jose.shaded.gson.u;
import com.nimbusds.jose.shaded.gson.v;
import ed.b;
import java.io.IOException;

public final class h extends u<Number> {

    /* renamed from: b  reason: collision with root package name */
    private static final v f19075b = e(s.LAZILY_PARSED_NUMBER);

    /* renamed from: a  reason: collision with root package name */
    private final t f19076a;

    class a implements v {
        a() {
        }

        public <T> u<T> a(e eVar, dd.a<T> aVar) {
            if (aVar.c() == Number.class) {
                return h.this;
            }
            return null;
        }
    }

    private h(t tVar) {
        this.f19076a = tVar;
    }

    public static v d(t tVar) {
        if (tVar == s.LAZILY_PARSED_NUMBER) {
            return f19075b;
        }
        return e(tVar);
    }

    private static v e(t tVar) {
        return new a();
    }

    /* renamed from: f */
    public void c(b bVar, Number number) throws IOException {
        bVar.X0(number);
    }
}
