package org.joda.time.format;

import com.urbanairship.remotedata.RemoteData;
import java.io.IOException;

public class i {

    /* renamed from: a  reason: collision with root package name */
    private static final double f45352a = Math.log(10.0d);

    public static void a(Appendable appendable, int i10, int i11) throws IOException {
        int i12;
        if (i10 < 0) {
            appendable.append('-');
            if (i10 != Integer.MIN_VALUE) {
                i10 = -i10;
            } else {
                while (i11 > 10) {
                    appendable.append('0');
                    i11--;
                }
                appendable.append("2147483648");
                return;
            }
        }
        if (i10 < 10) {
            while (i11 > 1) {
                appendable.append('0');
                i11--;
            }
            appendable.append((char) (i10 + 48));
        } else if (i10 < 100) {
            while (i11 > 2) {
                appendable.append('0');
                i11--;
            }
            int i13 = ((i10 + 1) * 13421772) >> 27;
            appendable.append((char) (i13 + 48));
            appendable.append((char) (((i10 - (i13 << 3)) - (i13 << 1)) + 48));
        } else {
            if (i10 < 1000) {
                i12 = 3;
            } else if (i10 < 10000) {
                i12 = 4;
            } else {
                i12 = ((int) (Math.log((double) i10) / f45352a)) + 1;
            }
            while (i11 > i12) {
                appendable.append('0');
                i11--;
            }
            appendable.append(Integer.toString(i10));
        }
    }

    public static void b(StringBuffer stringBuffer, int i10, int i11) {
        try {
            a(stringBuffer, i10, i11);
        } catch (IOException unused) {
        }
    }

    public static void c(Appendable appendable, int i10) throws IOException {
        if (i10 < 0) {
            appendable.append('-');
            if (i10 != Integer.MIN_VALUE) {
                i10 = -i10;
            } else {
                appendable.append("2147483648");
                return;
            }
        }
        if (i10 < 10) {
            appendable.append((char) (i10 + 48));
        } else if (i10 < 100) {
            int i11 = ((i10 + 1) * 13421772) >> 27;
            appendable.append((char) (i11 + 48));
            appendable.append((char) (((i10 - (i11 << 3)) - (i11 << 1)) + 48));
        } else {
            appendable.append(Integer.toString(i10));
        }
    }

    public static void d(Appendable appendable, long j10) throws IOException {
        int i10 = (int) j10;
        if (((long) i10) == j10) {
            c(appendable, i10);
        } else {
            appendable.append(Long.toString(j10));
        }
    }

    public static void e(StringBuffer stringBuffer, int i10) {
        try {
            c(stringBuffer, i10);
        } catch (IOException unused) {
        }
    }

    public static void f(StringBuffer stringBuffer, long j10) {
        try {
            d(stringBuffer, j10);
        } catch (IOException unused) {
        }
    }

    public static int g(long j10) {
        if (j10 < 0) {
            if (j10 != Long.MIN_VALUE) {
                return g(-j10) + 1;
            }
            return 20;
        } else if (j10 < 10) {
            return 1;
        } else {
            if (j10 < 100) {
                return 2;
            }
            if (j10 < 1000) {
                return 3;
            }
            if (j10 < RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS) {
                return 4;
            }
            return 1 + ((int) (Math.log((double) j10) / f45352a));
        }
    }

    static String h(String str, int i10) {
        String str2;
        int i11 = i10 + 32;
        if (str.length() <= i11 + 3) {
            str2 = str;
        } else {
            str2 = str.substring(0, i11).concat("...");
        }
        if (i10 <= 0) {
            return "Invalid format: \"" + str2 + '\"';
        } else if (i10 >= str.length()) {
            return "Invalid format: \"" + str2 + "\" is too short";
        } else {
            return "Invalid format: \"" + str2 + "\" is malformed at \"" + str2.substring(i10) + '\"';
        }
    }

    static int i(CharSequence charSequence, int i10) {
        int charAt = charSequence.charAt(i10) - '0';
        return (((charAt << 3) + (charAt << 1)) + charSequence.charAt(i10 + 1)) - 48;
    }
}
