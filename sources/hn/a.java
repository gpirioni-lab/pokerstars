package hn;

import java.util.Iterator;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;

public final class a {
    @NotNull
    public static final String a(@NotNull String str) {
        boolean z10;
        boolean z11 = false;
        if (str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return str;
        }
        char charAt = str.charAt(0);
        if ('a' <= charAt && charAt < '{') {
            z11 = true;
        }
        if (!z11) {
            return str;
        }
        char upperCase = Character.toUpperCase(charAt);
        String substring = str.substring(1);
        return upperCase + substring;
    }

    @NotNull
    public static final String b(@NotNull String str) {
        boolean z10;
        boolean z11 = false;
        if (str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return str;
        }
        char charAt = str.charAt(0);
        if ('A' <= charAt && charAt < '[') {
            z11 = true;
        }
        if (!z11) {
            return str;
        }
        char lowerCase = Character.toLowerCase(charAt);
        String substring = str.substring(1);
        return lowerCase + substring;
    }

    @NotNull
    public static final String c(@NotNull String str, boolean z10) {
        boolean z11;
        boolean z12;
        Object obj;
        if (str.length() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 || !d(str, 0, z10)) {
            return str;
        }
        if (str.length() != 1 && d(str, 1, z10)) {
            Iterator it = s.e0(str).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (!d(str, ((Number) obj).intValue(), z10)) {
                    break;
                }
            }
            Integer num = (Integer) obj;
            if (num == null) {
                return e(str, z10);
            }
            int intValue = num.intValue() - 1;
            return e(str.substring(0, intValue), z10) + str.substring(intValue);
        } else if (z10) {
            return b(str);
        } else {
            if (str.length() > 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (!z12) {
                return str;
            }
            char lowerCase = Character.toLowerCase(str.charAt(0));
            String substring = str.substring(1);
            return lowerCase + substring;
        }
    }

    private static final boolean d(String str, int i10, boolean z10) {
        char charAt = str.charAt(i10);
        if (!z10) {
            return Character.isUpperCase(charAt);
        }
        if ('A' > charAt || charAt >= '[') {
            return false;
        }
        return true;
    }

    private static final String e(String str, boolean z10) {
        return z10 ? f(str) : str.toLowerCase(Locale.ROOT);
    }

    @NotNull
    public static final String f(@NotNull String str) {
        boolean z10;
        StringBuilder sb2 = new StringBuilder(str.length());
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if ('A' > charAt || charAt >= '[') {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                charAt = Character.toLowerCase(charAt);
            }
            sb2.append(charAt);
        }
        return sb2.toString();
    }
}
