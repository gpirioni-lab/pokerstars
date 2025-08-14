package cd;

import com.nimbusds.jose.shaded.gson.e;
import com.nimbusds.jose.shaded.gson.u;
import com.nimbusds.jose.shaded.gson.v;
import ed.b;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.Date;

class c extends u<Timestamp> {

    /* renamed from: b  reason: collision with root package name */
    static final v f20719b = new a();

    /* renamed from: a  reason: collision with root package name */
    private final u<Date> f20720a;

    class a implements v {
        a() {
        }

        public <T> u<T> a(e eVar, dd.a<T> aVar) {
            if (aVar.c() == Timestamp.class) {
                return new c(eVar.g(Date.class), (a) null);
            }
            return null;
        }
    }

    /* synthetic */ c(u uVar, a aVar) {
        this(uVar);
    }

    /* renamed from: d */
    public void c(b bVar, Timestamp timestamp) throws IOException {
        this.f20720a.c(bVar, timestamp);
    }

    private c(u<Date> uVar) {
        this.f20720a = uVar;
    }
}
