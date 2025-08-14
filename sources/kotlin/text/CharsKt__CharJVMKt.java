package kotlin.text;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

class CharsKt__CharJVMKt {
    public static final int a(char c10, int i10) {
        return Character.digit(c10, i10);
    }

    public static boolean b(char c10) {
        return Character.isWhitespace(c10) || Character.isSpaceChar(c10);
    }

    @NotNull
    public static String c(char c10, @NotNull Locale locale) {
        String d10 = d(c10, locale);
        if (d10.length() > 1) {
            if (c10 == 329) {
                return d10;
            }
            char charAt = d10.charAt(0);
            String lowerCase = d10.substring(1).toLowerCase(Locale.ROOT);
            return charAt + lowerCase;
        } else if (!Intrinsics.a(d10, String.valueOf(c10).toUpperCase(Locale.ROOT))) {
            return d10;
        } else {
            return String.valueOf(Character.toTitleCase(c10));
        }
    }

    public static int checkRadix(int i10) {
        if (new IntRange(2, 36).i(i10)) {
            return i10;
        }
        throw new IllegalArgumentException("radix " + i10 + " was not in valid range " + new IntRange(2, 36));
    }

    @NotNull
    public static final String d(char c10, @NotNull Locale locale) {
        return String.valueOf(c10).toUpperCase(locale);
    }
}
