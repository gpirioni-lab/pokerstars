package org.joda.time.format;

import com.google.common.util.concurrent.r;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.joda.time.f;
import org.joda.time.u;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final ConcurrentHashMap<String, b> f45282a = new ConcurrentHashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicReferenceArray<b> f45283b = new AtomicReferenceArray<>(25);

    static class b {

        /* renamed from: a  reason: collision with root package name */
        private final int f45288a;

        /* renamed from: b  reason: collision with root package name */
        private final Locale f45289b;

        public b(int i10, int i11, int i12, Locale locale) {
            this.f45289b = locale;
            this.f45288a = i10 + (i11 << 4) + (i12 << 8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f45288a != bVar.f45288a) {
                return false;
            }
            Locale locale = this.f45289b;
            if (locale == null) {
                if (bVar.f45289b != null) {
                    return false;
                }
            } else if (!locale.equals(bVar.f45289b)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            int i10;
            int i11 = (this.f45288a + 31) * 31;
            Locale locale = this.f45289b;
            if (locale == null) {
                i10 = 0;
            } else {
                i10 = locale.hashCode();
            }
            return i11 + i10;
        }
    }

    private static b a(int i10, int i11) {
        int i12;
        if (i10 == 4) {
            i12 = 1;
        } else if (i11 == 4) {
            i12 = 0;
        } else {
            i12 = 2;
        }
        C0839a aVar = new C0839a(i10, i11, i12);
        return new b(aVar, aVar);
    }

    private static b b(String str) {
        b putIfAbsent;
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Invalid pattern specification");
        }
        ConcurrentHashMap<String, b> concurrentHashMap = f45282a;
        b bVar = concurrentHashMap.get(str);
        if (bVar != null) {
            return bVar;
        }
        c cVar = new c();
        g(cVar, str);
        b b02 = cVar.b0();
        if (concurrentHashMap.size() >= 500 || (putIfAbsent = concurrentHashMap.putIfAbsent(str, b02)) == null) {
            return b02;
        }
        return putIfAbsent;
    }

    private static b c(int i10, int i11) {
        int i12 = (i10 << 2) + i10 + i11;
        AtomicReferenceArray<b> atomicReferenceArray = f45283b;
        if (i12 >= atomicReferenceArray.length()) {
            return a(i10, i11);
        }
        b bVar = atomicReferenceArray.get(i12);
        if (bVar != null) {
            return bVar;
        }
        b a10 = a(i10, i11);
        if (!r.a(atomicReferenceArray, i12, (Object) null, a10)) {
            return atomicReferenceArray.get(i12);
        }
        return a10;
    }

    public static b d(String str) {
        return b(str);
    }

    private static boolean e(String str) {
        int length = str.length();
        if (length > 0) {
            switch (str.charAt(0)) {
                case 'C':
                case 'D':
                case 'F':
                case 'H':
                case 'K':
                case 'S':
                case 'W':
                case 'Y':
                case 'c':
                case 'd':
                case 'e':
                case 'h':
                case 'k':
                case 'm':
                case 's':
                case 'w':
                case 'x':
                case 'y':
                    break;
                case 'M':
                    if (length <= 2) {
                        return true;
                    }
                    break;
            }
        }
        return false;
    }

    public static b f() {
        return c(2, 4);
    }

    private static void g(c cVar, String str) {
        boolean z10;
        int length = str.length();
        int[] iArr = new int[1];
        int i10 = 0;
        while (i10 < length) {
            iArr[0] = i10;
            String h10 = h(str, iArr);
            int i11 = iArr[0];
            int length2 = h10.length();
            if (length2 != 0) {
                char charAt = h10.charAt(0);
                if (charAt == '\'') {
                    String substring = h10.substring(1);
                    if (substring.length() == 1) {
                        cVar.x(substring.charAt(0));
                    } else {
                        cVar.y(new String(substring));
                    }
                } else if (charAt == 'K') {
                    cVar.w(length2);
                } else if (charAt != 'M') {
                    if (charAt == 'S') {
                        cVar.t(length2, length2);
                    } else if (charAt == 'a') {
                        cVar.u();
                    } else if (charAt == 'h') {
                        cVar.h(length2);
                    } else if (charAt == 'k') {
                        cVar.g(length2);
                    } else if (charAt == 'm') {
                        cVar.z(length2);
                    } else if (charAt == 's') {
                        cVar.E(length2);
                    } else if (charAt == 'G') {
                        cVar.o();
                    } else if (charAt != 'H') {
                        if (charAt != 'Y') {
                            if (charAt != 'Z') {
                                if (charAt == 'd') {
                                    cVar.i(length2);
                                } else if (charAt != 'e') {
                                    switch (charAt) {
                                        case 'C':
                                            cVar.f(length2, length2);
                                            continue;
                                        case 'D':
                                            cVar.m(length2);
                                            continue;
                                        case 'E':
                                            if (length2 < 4) {
                                                cVar.k();
                                                break;
                                            } else {
                                                cVar.l();
                                                continue;
                                            }
                                        default:
                                            switch (charAt) {
                                                case 'w':
                                                    cVar.Q(length2);
                                                    continue;
                                                case 'x':
                                                case 'y':
                                                    break;
                                                case 'z':
                                                    if (length2 < 4) {
                                                        cVar.M((Map<String, f>) null);
                                                        break;
                                                    } else {
                                                        cVar.J();
                                                        continue;
                                                        continue;
                                                    }
                                                default:
                                                    throw new IllegalArgumentException("Illegal pattern component: " + h10);
                                            }
                                    }
                                } else {
                                    cVar.j(length2);
                                }
                            } else if (length2 == 1) {
                                cVar.K((String) null, "Z", false, 2, 2);
                            } else if (length2 == 2) {
                                cVar.K((String) null, "Z", true, 2, 2);
                            } else {
                                cVar.I();
                            }
                        }
                        if (length2 == 2) {
                            if (i11 + 1 < length) {
                                iArr[0] = iArr[0] + 1;
                                z10 = !e(h(str, iArr));
                                iArr[0] = iArr[0] - 1;
                            } else {
                                z10 = true;
                            }
                            if (charAt != 'x') {
                                cVar.O(new org.joda.time.b().t() - 30, z10);
                            } else {
                                cVar.N(new org.joda.time.b().s() - 30, z10);
                            }
                        } else {
                            int i12 = 9;
                            if (i11 + 1 < length) {
                                iArr[0] = iArr[0] + 1;
                                if (e(h(str, iArr))) {
                                    i12 = length2;
                                }
                                iArr[0] = iArr[0] - 1;
                            }
                            if (charAt == 'Y') {
                                cVar.T(length2, i12);
                            } else if (charAt == 'x') {
                                cVar.R(length2, i12);
                            } else if (charAt == 'y') {
                                cVar.S(length2, i12);
                            }
                        }
                    } else {
                        cVar.v(length2);
                    }
                } else if (length2 < 3) {
                    cVar.A(length2);
                } else if (length2 >= 4) {
                    cVar.C();
                } else {
                    cVar.B();
                }
                i10 = i11 + 1;
            } else {
                return;
            }
        }
    }

    private static String h(String str, int[] iArr) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = iArr[0];
        int length = str.length();
        char charAt = str.charAt(i10);
        if ((charAt >= 'A' && charAt <= 'Z') || (charAt >= 'a' && charAt <= 'z')) {
            sb2.append(charAt);
            while (true) {
                int i11 = i10 + 1;
                if (i11 >= length || str.charAt(i11) != charAt) {
                    break;
                }
                sb2.append(charAt);
                i10 = i11;
            }
        } else {
            sb2.append('\'');
            boolean z10 = false;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                char charAt2 = str.charAt(i10);
                if (charAt2 == '\'') {
                    int i12 = i10 + 1;
                    if (i12 >= length || str.charAt(i12) != '\'') {
                        z10 = !z10;
                    } else {
                        sb2.append(charAt2);
                        i10 = i12;
                    }
                } else if (z10 || ((charAt2 < 'A' || charAt2 > 'Z') && (charAt2 < 'a' || charAt2 > 'z'))) {
                    sb2.append(charAt2);
                }
                i10++;
            }
            i10--;
        }
        iArr[0] = i10;
        return sb2.toString();
    }

    /* renamed from: org.joda.time.format.a$a  reason: collision with other inner class name */
    static class C0839a implements n, l {

        /* renamed from: d  reason: collision with root package name */
        private static final ConcurrentHashMap<b, b> f45284d = new ConcurrentHashMap<>();

        /* renamed from: a  reason: collision with root package name */
        private final int f45285a;

        /* renamed from: b  reason: collision with root package name */
        private final int f45286b;

        /* renamed from: c  reason: collision with root package name */
        private final int f45287c;

        C0839a(int i10, int i11, int i12) {
            this.f45285a = i10;
            this.f45286b = i11;
            this.f45287c = i12;
        }

        private b a(Locale locale) {
            if (locale == null) {
                locale = Locale.getDefault();
            }
            b bVar = new b(this.f45287c, this.f45285a, this.f45286b, locale);
            ConcurrentHashMap<b, b> concurrentHashMap = f45284d;
            b bVar2 = concurrentHashMap.get(bVar);
            if (bVar2 != null) {
                return bVar2;
            }
            b d10 = a.d(b(locale));
            b putIfAbsent = concurrentHashMap.putIfAbsent(bVar, d10);
            if (putIfAbsent != null) {
                return putIfAbsent;
            }
            return d10;
        }

        /* access modifiers changed from: package-private */
        public String b(Locale locale) {
            DateFormat dateFormat;
            int i10 = this.f45287c;
            if (i10 == 0) {
                dateFormat = DateFormat.getDateInstance(this.f45285a, locale);
            } else if (i10 == 1) {
                dateFormat = DateFormat.getTimeInstance(this.f45286b, locale);
            } else if (i10 != 2) {
                dateFormat = null;
            } else {
                dateFormat = DateFormat.getDateTimeInstance(this.f45285a, this.f45286b, locale);
            }
            if (dateFormat instanceof SimpleDateFormat) {
                return ((SimpleDateFormat) dateFormat).toPattern();
            }
            throw new IllegalArgumentException("No datetime pattern for locale: " + locale);
        }

        public int estimateParsedLength() {
            return 40;
        }

        public int estimatePrintedLength() {
            return 40;
        }

        public int parseInto(e eVar, CharSequence charSequence, int i10) {
            return a(eVar.n()).c().parseInto(eVar, charSequence, i10);
        }

        public void printTo(Appendable appendable, long j10, org.joda.time.a aVar, int i10, f fVar, Locale locale) throws IOException {
            Locale locale2 = locale;
            a(locale2).d().printTo(appendable, j10, aVar, i10, fVar, locale2);
        }

        public void printTo(Appendable appendable, u uVar, Locale locale) throws IOException {
            a(locale).d().printTo(appendable, uVar, locale);
        }
    }
}
