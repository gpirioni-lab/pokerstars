package org.joda.time;

import org.joda.time.format.a;

public class k extends IllegalArgumentException {
    private static final long serialVersionUID = 2858712538216L;

    public k(String str) {
        super(str);
    }

    private static String a(long j10, String str) {
        String str2;
        String f10 = a.d("yyyy-MM-dd'T'HH:mm:ss.SSS").f(new l(j10));
        if (str != null) {
            str2 = " (" + str + ")";
        } else {
            str2 = "";
        }
        return "Illegal instant due to time zone offset transition (daylight savings time 'gap'): " + f10 + str2;
    }

    public k(long j10, String str) {
        super(a(j10, str));
    }
}
