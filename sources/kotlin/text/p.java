package kotlin.text;

import java.math.BigDecimal;
import java.math.BigInteger;
import org.jetbrains.annotations.NotNull;

class p extends o {
    public static BigDecimal k(@NotNull String str) {
        try {
            if (h.f43392b.g(str)) {
                return new BigDecimal(str);
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static BigInteger l(@NotNull String str) {
        return m(str, 10);
    }

    public static final BigInteger m(@NotNull String str, int i10) {
        int unused = CharsKt__CharJVMKt.checkRadix(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        if (length != 1) {
            if (str.charAt(0) == '-') {
                i11 = 1;
            }
            while (i11 < length) {
                if (CharsKt__CharJVMKt.a(str.charAt(i11), i10) < 0) {
                    return null;
                }
                i11++;
            }
        } else if (CharsKt__CharJVMKt.a(str.charAt(0), i10) < 0) {
            return null;
        }
        return new BigInteger(str, CharsKt__CharJVMKt.checkRadix(i10));
    }

    public static Double n(@NotNull String str) {
        try {
            if (h.f43392b.g(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Float o(@NotNull String str) {
        try {
            if (h.f43392b.g(str)) {
                return Float.valueOf(Float.parseFloat(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
