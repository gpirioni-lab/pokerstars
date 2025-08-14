package kotlin.text;

import org.jetbrains.annotations.NotNull;

class a extends CharsKt__CharJVMKt {
    public static int e(char c10) {
        int a10 = CharsKt__CharJVMKt.a(c10, 10);
        if (a10 >= 0) {
            return a10;
        }
        throw new IllegalArgumentException("Char " + c10 + " is not a decimal digit");
    }

    public static boolean f(char c10, char c11, boolean z10) {
        if (c10 == c11) {
            return true;
        }
        if (!z10) {
            return false;
        }
        char upperCase = Character.toUpperCase(c10);
        char upperCase2 = Character.toUpperCase(c11);
        if (upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2)) {
            return true;
        }
        return false;
    }

    @NotNull
    public static String g(char c10) {
        return z.a(c10);
    }
}
