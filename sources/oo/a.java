package oo;

import org.joda.convert.ToString;
import org.joda.time.q;

public abstract class a extends c implements q {
    protected a() {
    }

    public int s() {
        return getChronology().I().c(getMillis());
    }

    public int t() {
        return getChronology().N().c(getMillis());
    }

    @ToString
    public String toString() {
        return super.toString();
    }

    public String u(String str) {
        if (str == null) {
            return toString();
        }
        return org.joda.time.format.a.d(str).f(this);
    }
}
