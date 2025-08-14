package qo;

import org.joda.time.e;

public abstract class a implements c {
    protected a() {
    }

    public org.joda.time.a a(Object obj, org.joda.time.a aVar) {
        return e.c(aVar);
    }

    public long b(Object obj, org.joda.time.a aVar) {
        return e.b();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Converter[");
        sb2.append(c() == null ? "null" : c().getName());
        sb2.append("]");
        return sb2.toString();
    }
}
