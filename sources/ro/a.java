package ro;

import java.io.Serializable;
import java.util.Locale;
import org.joda.time.c;
import org.joda.time.d;

public abstract class a implements Serializable {
    private static final long serialVersionUID = 1971226328211649661L;

    public int a() {
        return e().c(i());
    }

    public String b(Locale locale) {
        return e().e(i(), locale);
    }

    public String c(Locale locale) {
        return e().h(i(), locale);
    }

    /* access modifiers changed from: protected */
    public org.joda.time.a d() {
        throw new UnsupportedOperationException("The method getChronology() was added in v1.4 and needs to be implemented by subclasses of AbstractReadableInstantFieldProperty");
    }

    public abstract c e();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (a() != aVar.a() || !f().equals(aVar.f()) || !h.a(d(), aVar.d())) {
            return false;
        }
        return true;
    }

    public d f() {
        return e().s();
    }

    public int g(Locale locale) {
        return e().n(locale);
    }

    public int h() {
        return e().o();
    }

    public int hashCode() {
        return (a() * 17) + f().hashCode() + d().hashCode();
    }

    /* access modifiers changed from: protected */
    public abstract long i();

    public int j() {
        return e().p();
    }

    public String k() {
        return e().q();
    }

    public String toString() {
        return "Property[" + k() + "]";
    }
}
