package ad;

import com.nimbusds.jose.shaded.gson.e;
import com.nimbusds.jose.shaded.gson.u;
import com.nimbusds.jose.shaded.gson.v;
import ed.b;
import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import zc.i;

public final class c extends u<Date> {

    /* renamed from: b  reason: collision with root package name */
    public static final v f19059b = new a();

    /* renamed from: a  reason: collision with root package name */
    private final List<DateFormat> f19060a;

    class a implements v {
        a() {
        }

        public <T> u<T> a(e eVar, dd.a<T> aVar) {
            if (aVar.c() == Date.class) {
                return new c();
            }
            return null;
        }
    }

    public c() {
        ArrayList arrayList = new ArrayList();
        this.f19060a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (zc.e.d()) {
            arrayList.add(i.c(2, 2));
        }
    }

    /* renamed from: d */
    public void c(b bVar, Date date) throws IOException {
        String format;
        if (date == null) {
            bVar.X();
            return;
        }
        DateFormat dateFormat = this.f19060a.get(0);
        synchronized (this.f19060a) {
            format = dateFormat.format(date);
        }
        bVar.Y0(format);
    }
}
