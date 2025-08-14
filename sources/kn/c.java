package kn;

import com.google.android.exoplayer2.PlaybackException;
import hl.j;
import java.util.Collection;
import java.util.Iterator;
import kn.a;
import kotlin.collections.h0;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

public final class c {
    /* access modifiers changed from: private */
    public static final long i(long j10, int i10) {
        return a.o((j10 << 1) + ((long) i10));
    }

    /* access modifiers changed from: private */
    public static final long j(long j10) {
        return a.o((j10 << 1) + 1);
    }

    /* access modifiers changed from: private */
    public static final long k(long j10) {
        if (new j(-4611686018426L, 4611686018426L).g(j10)) {
            return l(n(j10));
        }
        return j(m.l(j10, -4611686018427387903L, 4611686018427387903L));
    }

    /* access modifiers changed from: private */
    public static final long l(long j10) {
        return a.o(j10 << 1);
    }

    /* access modifiers changed from: private */
    public static final long m(long j10) {
        if (new j(-4611686018426999999L, 4611686018426999999L).g(j10)) {
            return l(j10);
        }
        return j(o(j10));
    }

    /* access modifiers changed from: private */
    public static final long n(long j10) {
        return j10 * ((long) PlaybackException.CUSTOM_ERROR_CODE_BASE);
    }

    /* access modifiers changed from: private */
    public static final long o(long j10) {
        return j10 / ((long) PlaybackException.CUSTOM_ERROR_CODE_BASE);
    }

    /* access modifiers changed from: private */
    public static final long p(String str, boolean z10) {
        int i10;
        boolean z11;
        boolean z12;
        boolean z13;
        long J;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        String str2 = str;
        int length = str.length();
        if (length != 0) {
            a.C0778a aVar = a.f42521b;
            long b10 = aVar.b();
            char charAt = str2.charAt(0);
            if (charAt == '+' || charAt == '-') {
                i10 = 1;
            } else {
                i10 = 0;
            }
            if (i10 > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            int i11 = 2;
            if (!z11 || !s.T0(str2, '-', false, 2, (Object) null)) {
                z12 = false;
            } else {
                z12 = true;
            }
            if (length > i10) {
                String str3 = "No components";
                if (str2.charAt(i10) == 'P') {
                    int i12 = i10 + 1;
                    if (i12 != length) {
                        d dVar = null;
                        boolean z19 = false;
                        while (i12 < length) {
                            if (str2.charAt(i12) != 'T') {
                                int i13 = i12;
                                while (i13 < str.length()) {
                                    char charAt2 = str2.charAt(i13);
                                    if (new hl.c('0', '9').g(charAt2) || s.V("+-.", charAt2, false, i11, (Object) null)) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    if (!z18) {
                                        break;
                                    }
                                    i13++;
                                }
                                String substring = str2.substring(i12, i13);
                                if (substring.length() == 0) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                if (!z16) {
                                    int length2 = i12 + substring.length();
                                    if (length2 < 0 || length2 > s.f0(str)) {
                                        throw new IllegalArgumentException("Missing unit for value " + substring);
                                    }
                                    char charAt3 = str2.charAt(length2);
                                    i12 = length2 + 1;
                                    d d10 = f.d(charAt3, z19);
                                    if (dVar == null || dVar.compareTo(d10) > 0) {
                                        int k02 = s.k0(substring, '.', 0, false, 6, (Object) null);
                                        if (d10 != d.SECONDS || k02 <= 0) {
                                            z17 = z19;
                                            b10 = a.J(b10, t(q(substring), d10));
                                        } else {
                                            z17 = z19;
                                            b10 = a.J(a.J(b10, t(q(substring.substring(0, k02)), d10)), r(Double.parseDouble(substring.substring(k02)), d10));
                                        }
                                        z19 = z17;
                                        dVar = d10;
                                        i11 = 2;
                                    } else {
                                        throw new IllegalArgumentException("Unexpected order of duration components");
                                    }
                                } else {
                                    throw new IllegalArgumentException();
                                }
                            } else if (z19 || (i12 = i12 + 1) == length) {
                                throw new IllegalArgumentException();
                            } else {
                                z19 = true;
                            }
                        }
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else if (!z10) {
                    String str4 = "Unexpected order of duration components";
                    String str5 = str3;
                    if (r.F(str, i10, "Infinity", 0, Math.max(length - i10, 8), true)) {
                        b10 = aVar.a();
                    } else {
                        boolean z20 = !z11;
                        if (z11 && str2.charAt(i10) == '(' && u.x1(str) == ')') {
                            i10++;
                            length--;
                            if (i10 != length) {
                                z20 = true;
                            } else {
                                throw new IllegalArgumentException(str5);
                            }
                        }
                        d dVar2 = null;
                        boolean z21 = false;
                        while (i10 < length) {
                            if (z21 && z20) {
                                while (i10 < str.length()) {
                                    if (str2.charAt(i10) == ' ') {
                                        z15 = true;
                                    } else {
                                        z15 = false;
                                    }
                                    if (!z15) {
                                        break;
                                    }
                                    i10++;
                                }
                            }
                            int i14 = i10;
                            while (true) {
                                if (i14 >= str.length()) {
                                    break;
                                }
                                char charAt4 = str2.charAt(i14);
                                if (new hl.c('0', '9').g(charAt4) || charAt4 == '.') {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                if (!z14) {
                                    break;
                                }
                                i14++;
                            }
                            String substring2 = str2.substring(i10, i14);
                            if (substring2.length() == 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (!z13) {
                                int length3 = i10 + substring2.length();
                                int i15 = length3;
                                while (i15 < str.length()) {
                                    if (!new hl.c('a', 'z').g(str2.charAt(i15))) {
                                        break;
                                    }
                                    i15++;
                                }
                                String substring3 = str2.substring(length3, i15);
                                i10 = length3 + substring3.length();
                                d e10 = f.e(substring3);
                                if (dVar2 == null || dVar2.compareTo(e10) > 0) {
                                    int k03 = s.k0(substring2, '.', 0, false, 6, (Object) null);
                                    if (k03 > 0) {
                                        J = a.J(a.J(b10, t(Long.parseLong(substring2.substring(0, k03)), e10)), r(Double.parseDouble(substring2.substring(k03)), e10));
                                        if (i10 < length) {
                                            throw new IllegalArgumentException("Fractional component must be last");
                                        }
                                    } else {
                                        J = a.J(b10, t(Long.parseLong(substring2), e10));
                                    }
                                    dVar2 = e10;
                                    z21 = true;
                                } else {
                                    throw new IllegalArgumentException(str4);
                                }
                            } else {
                                throw new IllegalArgumentException();
                            }
                        }
                    }
                } else {
                    throw new IllegalArgumentException();
                }
                if (z12) {
                    return a.N(b10);
                }
                return b10;
            }
            throw new IllegalArgumentException("No components");
        }
        throw new IllegalArgumentException("The string is empty");
    }

    private static final long q(String str) {
        int i10;
        boolean z10;
        int length = str.length();
        if (length <= 0 || !s.V("+-", str.charAt(0), false, 2, (Object) null)) {
            i10 = 0;
        } else {
            i10 = 1;
        }
        if (length - i10 > 16) {
            IntRange intRange = new IntRange(i10, s.f0(str));
            if (!(intRange instanceof Collection) || !((Collection) intRange).isEmpty()) {
                Iterator it = intRange.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (!new hl.c('0', '9').g(str.charAt(((h0) it).nextInt()))) {
                        z10 = false;
                        break;
                    }
                }
            }
            z10 = true;
            if (z10) {
                if (str.charAt(0) == '-') {
                    return Long.MIN_VALUE;
                }
                return Long.MAX_VALUE;
            }
        }
        if (r.R(str, "+", false, 2, (Object) null)) {
            str = u.s1(str, 1);
        }
        return Long.parseLong(str);
    }

    public static final long r(double d10, @NotNull d dVar) {
        double a10 = e.a(d10, dVar, d.NANOSECONDS);
        if (!Double.isNaN(a10)) {
            long c10 = c.c(a10);
            if (new j(-4611686018426999999L, 4611686018426999999L).g(c10)) {
                return l(c10);
            }
            return k(c.c(e.a(d10, dVar, d.MILLISECONDS)));
        }
        throw new IllegalArgumentException("Duration value cannot be NaN.".toString());
    }

    public static final long s(int i10, @NotNull d dVar) {
        if (dVar.compareTo(d.SECONDS) <= 0) {
            return l(e.c((long) i10, dVar, d.NANOSECONDS));
        }
        return t((long) i10, dVar);
    }

    public static final long t(long j10, @NotNull d dVar) {
        d dVar2 = d.NANOSECONDS;
        long c10 = e.c(4611686018426999999L, dVar2, dVar);
        if (new j(-c10, c10).g(j10)) {
            return l(e.c(j10, dVar, dVar2));
        }
        return j(m.l(e.b(j10, dVar, d.MILLISECONDS), -4611686018427387903L, 4611686018427387903L));
    }
}
