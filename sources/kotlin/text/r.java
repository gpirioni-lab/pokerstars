package kotlin.text;

import java.util.Comparator;
import kotlin.collections.c;
import kotlin.collections.h0;
import kotlin.jvm.internal.s0;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

class r extends q {
    public static /* synthetic */ boolean A(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return z(str, str2, z10);
    }

    public static boolean B(String str, String str2, boolean z10) {
        if (str == null) {
            if (str2 == null) {
                return true;
            }
            return false;
        } else if (!z10) {
            return str.equals(str2);
        } else {
            return str.equalsIgnoreCase(str2);
        }
    }

    public static /* synthetic */ boolean C(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return B(str, str2, z10);
    }

    @NotNull
    public static Comparator<String> D(@NotNull s0 s0Var) {
        return String.CASE_INSENSITIVE_ORDER;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean E(@org.jetbrains.annotations.NotNull java.lang.CharSequence r4) {
        /*
            int r0 = r4.length()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0039
            kotlin.ranges.IntRange r0 = kotlin.text.s.e0(r4)
            boolean r3 = r0 instanceof java.util.Collection
            if (r3 == 0) goto L_0x001b
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x001b
        L_0x0019:
            r4 = 1
            goto L_0x0037
        L_0x001b:
            java.util.Iterator r0 = r0.iterator()
        L_0x001f:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0019
            r3 = r0
            kotlin.collections.h0 r3 = (kotlin.collections.h0) r3
            int r3 = r3.nextInt()
            char r3 = r4.charAt(r3)
            boolean r3 = kotlin.text.CharsKt__CharJVMKt.b(r3)
            if (r3 != 0) goto L_0x001f
            r4 = 0
        L_0x0037:
            if (r4 == 0) goto L_0x003a
        L_0x0039:
            r1 = 1
        L_0x003a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.r.E(java.lang.CharSequence):boolean");
    }

    public static boolean F(@NotNull String str, int i10, @NotNull String str2, int i11, int i12, boolean z10) {
        if (!z10) {
            return str.regionMatches(i10, str2, i11, i12);
        }
        return str.regionMatches(z10, i10, str2, i11, i12);
    }

    public static /* synthetic */ boolean G(String str, int i10, String str2, int i11, int i12, boolean z10, int i13, Object obj) {
        return F(str, i10, str2, i11, i12, (i13 & 16) != 0 ? false : z10);
    }

    @NotNull
    public static String H(@NotNull CharSequence charSequence, int i10) {
        boolean z10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i10 + '.').toString());
        } else if (i10 == 0) {
            return "";
        } else {
            if (i10 == 1) {
                return charSequence.toString();
            }
            int length = charSequence.length();
            if (length == 0) {
                return "";
            }
            if (length != 1) {
                StringBuilder sb2 = new StringBuilder(charSequence.length() * i10);
                h0 g10 = new IntRange(1, i10).iterator();
                while (g10.hasNext()) {
                    g10.nextInt();
                    sb2.append(charSequence);
                }
                return sb2.toString();
            }
            char charAt = charSequence.charAt(0);
            char[] cArr = new char[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                cArr[i11] = charAt;
            }
            return new String(cArr);
        }
    }

    @NotNull
    public static final String I(@NotNull String str, char c10, char c11, boolean z10) {
        if (!z10) {
            return str.replace(c10, c11);
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (a.f(charAt, c10, z10)) {
                charAt = c11;
            }
            sb2.append(charAt);
        }
        return sb2.toString();
    }

    @NotNull
    public static String J(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z10) {
        int i10 = 0;
        int h02 = s.h0(str, str2, 0, z10);
        if (h02 < 0) {
            return str;
        }
        int length = str2.length();
        int d10 = m.d(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 >= 0) {
            StringBuilder sb2 = new StringBuilder(length2);
            do {
                sb2.append(str, i10, h02);
                sb2.append(str3);
                i10 = h02 + length;
                if (h02 >= str.length() || (h02 = s.h0(str, str2, h02 + d10, z10)) <= 0) {
                    sb2.append(str, i10, str.length());
                }
                sb2.append(str, i10, h02);
                sb2.append(str3);
                i10 = h02 + length;
                break;
            } while ((h02 = s.h0(str, str2, h02 + d10, z10)) <= 0);
            sb2.append(str, i10, str.length());
            return sb2.toString();
        }
        throw new OutOfMemoryError();
    }

    public static /* synthetic */ String K(String str, char c10, char c11, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return I(str, c10, c11, z10);
    }

    public static /* synthetic */ String L(String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return J(str, str2, str3, z10);
    }

    @NotNull
    public static final String M(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z10) {
        int l02 = s.l0(str, str2, 0, z10, 2, (Object) null);
        if (l02 < 0) {
            return str;
        }
        return s.H0(str, l02, str2.length() + l02, str3).toString();
    }

    public static /* synthetic */ String N(String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return M(str, str2, str3, z10);
    }

    public static boolean O(@NotNull String str, @NotNull String str2, int i10, boolean z10) {
        if (!z10) {
            return str.startsWith(str2, i10);
        }
        return F(str, i10, str2, 0, str2.length(), z10);
    }

    public static boolean P(@NotNull String str, @NotNull String str2, boolean z10) {
        if (!z10) {
            return str.startsWith(str2);
        }
        return F(str, 0, str2, 0, str2.length(), z10);
    }

    public static /* synthetic */ boolean Q(String str, String str2, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return O(str, str2, i10, z10);
    }

    public static /* synthetic */ boolean R(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return P(str, str2, z10);
    }

    @NotNull
    public static String u(@NotNull char[] cArr) {
        return new String(cArr);
    }

    @NotNull
    public static String v(@NotNull char[] cArr, int i10, int i11) {
        c.f39074a.a(i10, i11, cArr.length);
        return new String(cArr, i10, i11 - i10);
    }

    public static final boolean w(CharSequence charSequence, CharSequence charSequence2) {
        if (!(charSequence instanceof String) || charSequence2 == null) {
            return s.Y(charSequence, charSequence2);
        }
        return ((String) charSequence).contentEquals(charSequence2);
    }

    public static boolean x(CharSequence charSequence, CharSequence charSequence2, boolean z10) {
        if (z10) {
            return s.X(charSequence, charSequence2);
        }
        return w(charSequence, charSequence2);
    }

    @NotNull
    public static byte[] y(@NotNull String str) {
        return str.getBytes(b.f43366b);
    }

    public static final boolean z(@NotNull String str, @NotNull String str2, boolean z10) {
        if (!z10) {
            return str.endsWith(str2);
        }
        return F(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }
}
