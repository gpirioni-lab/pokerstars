package qo;

import java.util.Calendar;
import java.util.GregorianCalendar;
import org.joda.time.a;
import org.joda.time.f;
import po.l;
import po.n;
import po.t;
import po.u;
import po.w;

final class b extends a implements g {

    /* renamed from: a  reason: collision with root package name */
    static final b f45911a = new b();

    protected b() {
    }

    public a a(Object obj, a aVar) {
        f fVar;
        if (aVar != null) {
            return aVar;
        }
        Calendar calendar = (Calendar) obj;
        try {
            fVar = f.h(calendar.getTimeZone());
        } catch (IllegalArgumentException unused) {
            fVar = f.k();
        }
        return d(calendar, fVar);
    }

    public long b(Object obj, a aVar) {
        return ((Calendar) obj).getTime().getTime();
    }

    public Class<?> c() {
        return Calendar.class;
    }

    public a d(Object obj, f fVar) {
        if (obj.getClass().getName().endsWith(".BuddhistCalendar")) {
            return l.V(fVar);
        }
        if (!(obj instanceof GregorianCalendar)) {
            return u.W(fVar);
        }
        long time = ((GregorianCalendar) obj).getGregorianChange().getTime();
        if (time == Long.MIN_VALUE) {
            return t.N0(fVar);
        }
        if (time == Long.MAX_VALUE) {
            return w.O0(fVar);
        }
        return n.Z(fVar, time, 4);
    }
}
