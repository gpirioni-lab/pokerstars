package cd;

import com.nimbusds.jose.shaded.gson.e;
import com.nimbusds.jose.shaded.gson.u;
import com.nimbusds.jose.shaded.gson.v;
import ed.b;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

final class a extends u<Date> {

    /* renamed from: b  reason: collision with root package name */
    static final v f20715b = new C0284a();

    /* renamed from: a  reason: collision with root package name */
    private final DateFormat f20716a;

    /* renamed from: cd.a$a  reason: collision with other inner class name */
    class C0284a implements v {
        C0284a() {
        }

        public <T> u<T> a(e eVar, dd.a<T> aVar) {
            if (aVar.c() == Date.class) {
                return new a((C0284a) null);
            }
            return null;
        }
    }

    /* synthetic */ a(C0284a aVar) {
        this();
    }

    /* renamed from: d */
    public void c(b bVar, Date date) throws IOException {
        String format;
        if (date == null) {
            bVar.X();
            return;
        }
        synchronized (this) {
            format = this.f20716a.format(date);
        }
        bVar.Y0(format);
    }

    private a() {
        this.f20716a = new SimpleDateFormat("MMM d, yyyy");
    }
}
