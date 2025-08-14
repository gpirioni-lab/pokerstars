package qo;

import org.joda.time.a;
import org.joda.time.e;
import org.joda.time.s;

class k extends a implements g {

    /* renamed from: a  reason: collision with root package name */
    static final k f45926a = new k();

    protected k() {
    }

    public a a(Object obj, a aVar) {
        if (aVar == null) {
            return e.c(((s) obj).getChronology());
        }
        return aVar;
    }

    public long b(Object obj, a aVar) {
        return ((s) obj).getMillis();
    }

    public Class<?> c() {
        return s.class;
    }
}
