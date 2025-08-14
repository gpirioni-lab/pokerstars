package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.n;
import java.io.Closeable;
import java.io.IOException;
import java.util.regex.Pattern;

public class VersionUtil {

    /* renamed from: a  reason: collision with root package name */
    private static final Pattern f9344a = Pattern.compile("[-_./;:]");

    protected VersionUtil() {
    }

    private static final void _close(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    public static n a(String str, String str2, String str3) {
        int i10;
        int i11;
        String str4;
        if (str != null) {
            String trim = str.trim();
            if (trim.length() > 0) {
                String[] split = f9344a.split(trim);
                int b10 = b(split[0]);
                if (split.length > 1) {
                    i10 = b(split[1]);
                } else {
                    i10 = 0;
                }
                if (split.length > 2) {
                    i11 = b(split[2]);
                } else {
                    i11 = 0;
                }
                if (split.length > 3) {
                    str4 = split[3];
                } else {
                    str4 = null;
                }
                return new n(b10, i10, i11, str4, str2, str3);
            }
        }
        return n.d();
    }

    protected static int b(String str) {
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char charAt = str.charAt(i11);
            if (charAt > '9' || charAt < '0') {
                break;
            }
            i10 = (i10 * 10) + (charAt - '0');
        }
        return i10;
    }

    public static final void c() {
        throw new RuntimeException("Internal error: this code path should never get executed");
    }
}
