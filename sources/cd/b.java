package cd;

import com.nimbusds.jose.shaded.gson.e;
import com.nimbusds.jose.shaded.gson.u;
import com.nimbusds.jose.shaded.gson.v;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

final class b extends u<Time> {

    /* renamed from: b  reason: collision with root package name */
    static final v f20717b = new a();

    /* renamed from: a  reason: collision with root package name */
    private final DateFormat f20718a;

    class a implements v {
        a() {
        }

        public <T> u<T> a(e eVar, dd.a<T> aVar) {
            if (aVar.c() == Time.class) {
                return new b((a) null);
            }
            return null;
        }
    }

    /* synthetic */ b(a aVar) {
        this();
    }

    /* renamed from: d */
    public void c(ed.b bVar, Time time) throws IOException {
        String format;
        if (time == null) {
            bVar.X();
            return;
        }
        synchronized (this) {
            format = this.f20718a.format(time);
        }
        bVar.Y0(format);
    }

    private b() {
        this.f20718a = new SimpleDateFormat("hh:mm:ss a");
    }
}
