package kotlin.text;

import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.jetbrains.annotations.NotNull;
import sk.a0;
import sk.c0;
import sk.e0;
import sk.h0;
import sk.i;

public final class y {
    public static final byte a(@NotNull String str) {
        a0 b10 = b(str);
        if (b10 != null) {
            return b10.m();
        }
        q.p(str);
        throw new i();
    }

    public static final a0 b(@NotNull String str) {
        return c(str, 10);
    }

    public static final a0 c(@NotNull String str, int i10) {
        c0 f10 = f(str, i10);
        if (f10 == null) {
            return null;
        }
        int m10 = f10.m();
        if (Integer.compare(m10 ^ Integer.MIN_VALUE, c0.c(255) ^ Integer.MIN_VALUE) > 0) {
            return null;
        }
        return a0.a(a0.c((byte) m10));
    }

    public static final int d(@NotNull String str) {
        c0 e10 = e(str);
        if (e10 != null) {
            return e10.m();
        }
        q.p(str);
        throw new i();
    }

    public static final c0 e(@NotNull String str) {
        return f(str, 10);
    }

    public static final c0 f(@NotNull String str, int i10) {
        int unused = CharsKt__CharJVMKt.checkRadix(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char charAt = str.charAt(0);
        int i12 = 1;
        if (Intrinsics.b(charAt, 48) >= 0) {
            i12 = 0;
        } else if (length == 1 || charAt != '+') {
            return null;
        }
        int c10 = c0.c(i10);
        int i13 = 119304647;
        while (i12 < length) {
            int a10 = CharsKt__CharJVMKt.a(str.charAt(i12), i10);
            if (a10 < 0) {
                return null;
            }
            if (Integer.compare(i11 ^ Integer.MIN_VALUE, i13 ^ Integer.MIN_VALUE) > 0) {
                if (i13 == 119304647) {
                    i13 = x.a(-1, c10);
                    if (Integer.compare(i11 ^ Integer.MIN_VALUE, i13 ^ Integer.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            int c11 = c0.c(i11 * c10);
            int c12 = c0.c(c0.c(a10) + c11);
            if (Integer.compare(c12 ^ Integer.MIN_VALUE, c11 ^ Integer.MIN_VALUE) < 0) {
                return null;
            }
            i12++;
            i11 = c12;
        }
        return c0.a(i11);
    }

    public static final long g(@NotNull String str) {
        e0 h10 = h(str);
        if (h10 != null) {
            return h10.m();
        }
        q.p(str);
        throw new i();
    }

    public static final e0 h(@NotNull String str) {
        return i(str, 10);
    }

    public static final e0 i(@NotNull String str, int i10) {
        String str2 = str;
        int i11 = i10;
        int unused = CharsKt__CharJVMKt.checkRadix(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        long j10 = -1;
        int i12 = 0;
        char charAt = str2.charAt(0);
        if (Intrinsics.b(charAt, 48) < 0) {
            if (length == 1 || charAt != '+') {
                return null;
            }
            i12 = 1;
        }
        long c10 = e0.c((long) i11);
        long j11 = 0;
        long j12 = 512409557603043100L;
        while (i12 < length) {
            int a10 = CharsKt__CharJVMKt.a(str2.charAt(i12), i11);
            if (a10 < 0) {
                return null;
            }
            if (Long.compare(j11 ^ Long.MIN_VALUE, j12 ^ Long.MIN_VALUE) > 0) {
                if (j12 == 512409557603043100L) {
                    j12 = w.a(j10, c10);
                    if (Long.compare(j11 ^ Long.MIN_VALUE, j12 ^ Long.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            long c11 = e0.c(j11 * c10);
            long c12 = e0.c(e0.c(((long) c0.c(a10)) & BodyPartID.bodyIdMax) + c11);
            if (Long.compare(c12 ^ Long.MIN_VALUE, c11 ^ Long.MIN_VALUE) < 0) {
                return null;
            }
            i12++;
            j11 = c12;
            j10 = -1;
        }
        return e0.a(j11);
    }

    public static final short j(@NotNull String str) {
        h0 k10 = k(str);
        if (k10 != null) {
            return k10.m();
        }
        q.p(str);
        throw new i();
    }

    public static final h0 k(@NotNull String str) {
        return l(str, 10);
    }

    public static final h0 l(@NotNull String str, int i10) {
        c0 f10 = f(str, i10);
        if (f10 == null) {
            return null;
        }
        int m10 = f10.m();
        if (Integer.compare(m10 ^ Integer.MIN_VALUE, c0.c(65535) ^ Integer.MIN_VALUE) > 0) {
            return null;
        }
        return h0.a(h0.c((short) m10));
    }
}
