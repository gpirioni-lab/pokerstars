package oo;

import org.joda.convert.ToString;
import org.joda.time.format.i;
import org.joda.time.o;
import org.joda.time.r;

public abstract class b implements r {
    protected b() {
    }

    /* renamed from: a */
    public int compareTo(r rVar) {
        int i10 = (getMillis() > rVar.getMillis() ? 1 : (getMillis() == rVar.getMillis() ? 0 : -1));
        if (i10 < 0) {
            return -1;
        }
        if (i10 > 0) {
            return 1;
        }
        return 0;
    }

    public o c() {
        return new o(getMillis());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof r) && getMillis() == ((r) obj).getMillis()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long millis = getMillis();
        return (int) (millis ^ (millis >>> 32));
    }

    @ToString
    public String toString() {
        boolean z10;
        int i10;
        long millis = getMillis();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("PT");
        if (millis < 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.f(stringBuffer, millis);
        while (true) {
            int length = stringBuffer.length();
            if (z10) {
                i10 = 7;
            } else {
                i10 = 6;
            }
            int i11 = 3;
            if (length >= i10) {
                break;
            }
            if (!z10) {
                i11 = 2;
            }
            stringBuffer.insert(i11, SessionDescription.SUPPORTED_SDP_VERSION);
        }
        if ((millis / 1000) * 1000 == millis) {
            stringBuffer.setLength(stringBuffer.length() - 3);
        } else {
            stringBuffer.insert(stringBuffer.length() - 3, ".");
        }
        stringBuffer.append('S');
        return stringBuffer.toString();
    }
}
