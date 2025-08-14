package org.joda.time;

import androidx.camera.view.h;
import com.google.common.net.HttpHeaders;
import com.pokerstars.mpsrv.impl.SrvAppDelegateImpl;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.convert.FromString;
import org.joda.convert.ToString;
import org.joda.time.format.c;
import org.joda.time.format.i;
import so.d;
import so.e;

public abstract class f implements Serializable {

    /* renamed from: b  reason: collision with root package name */
    public static final f f45274b = x.f45487f;

    /* renamed from: c  reason: collision with root package name */
    private static final AtomicReference<so.f> f45275c = new AtomicReference<>();

    /* renamed from: d  reason: collision with root package name */
    private static final AtomicReference<e> f45276d = new AtomicReference<>();

    /* renamed from: e  reason: collision with root package name */
    private static final AtomicReference<f> f45277e = new AtomicReference<>();
    private static final long serialVersionUID = 5546345482340108586L;

    /* renamed from: a  reason: collision with root package name */
    private final String f45278a;

    static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final Map<String, String> f45279a = b();

        /* renamed from: b  reason: collision with root package name */
        static final org.joda.time.format.b f45280b = a();

        /* renamed from: org.joda.time.f$a$a  reason: collision with other inner class name */
        static class C0838a extends po.b {
            private static final long serialVersionUID = -3128740902654445468L;

            C0838a() {
            }

            public a L() {
                return this;
            }

            public a M(f fVar) {
                return this;
            }

            public f o() {
                return null;
            }

            public String toString() {
                return C0838a.class.getName();
            }
        }

        private static org.joda.time.format.b a() {
            return new c().L((String) null, true, 2, 4).b0().p(new C0838a());
        }

        private static Map<String, String> b() {
            HashMap hashMap = new HashMap();
            hashMap.put("GMT", "UTC");
            hashMap.put("WET", "WET");
            hashMap.put("CET", "CET");
            hashMap.put("MET", "CET");
            hashMap.put(HttpHeaders.ECT, "CET");
            hashMap.put("EET", "EET");
            hashMap.put("MIT", "Pacific/Apia");
            hashMap.put("HST", "Pacific/Honolulu");
            hashMap.put("AST", "America/Anchorage");
            hashMap.put("PST", "America/Los_Angeles");
            hashMap.put("MST", "America/Denver");
            hashMap.put("PNT", "America/Phoenix");
            hashMap.put("CST", "America/Chicago");
            hashMap.put("EST", "America/New_York");
            hashMap.put("IET", "America/Indiana/Indianapolis");
            hashMap.put("PRT", "America/Puerto_Rico");
            hashMap.put("CNT", "America/St_Johns");
            hashMap.put("AGT", "America/Argentina/Buenos_Aires");
            hashMap.put("BET", "America/Sao_Paulo");
            hashMap.put("ART", "Africa/Cairo");
            hashMap.put("CAT", "Africa/Harare");
            hashMap.put("EAT", "Africa/Addis_Ababa");
            hashMap.put("NET", "Asia/Yerevan");
            hashMap.put("PLT", "Asia/Karachi");
            hashMap.put("IST", "Asia/Kolkata");
            hashMap.put("BST", "Asia/Dhaka");
            hashMap.put("VST", "Asia/Ho_Chi_Minh");
            hashMap.put("CTT", "Asia/Shanghai");
            hashMap.put("JST", "Asia/Tokyo");
            hashMap.put("ACT", "Australia/Darwin");
            hashMap.put("AET", "Australia/Sydney");
            hashMap.put("SST", "Pacific/Guadalcanal");
            hashMap.put("NST", "Pacific/Auckland");
            return Collections.unmodifiableMap(hashMap);
        }
    }

    private static final class b implements Serializable {
        private static final long serialVersionUID = -6471952376487863581L;

        /* renamed from: a  reason: collision with root package name */
        private transient String f45281a;

        b(String str) {
            this.f45281a = str;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            this.f45281a = objectInputStream.readUTF();
        }

        private Object readResolve() throws ObjectStreamException {
            return f.g(this.f45281a);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeUTF(this.f45281a);
        }
    }

    protected f(String str) {
        if (str != null) {
            this.f45278a = str;
            return;
        }
        throw new IllegalArgumentException("Id must not be null");
    }

    private static int B(String str) {
        return -((int) a.f45280b.e(str));
    }

    private static String D(int i10) {
        StringBuffer stringBuffer = new StringBuffer();
        if (i10 >= 0) {
            stringBuffer.append('+');
        } else {
            stringBuffer.append('-');
            i10 = -i10;
        }
        int i11 = i10 / 3600000;
        i.b(stringBuffer, i11, 2);
        int i12 = i10 - (i11 * 3600000);
        int i13 = i12 / SrvAppDelegateImpl.MILLIS_IN_MINUTE;
        stringBuffer.append(':');
        i.b(stringBuffer, i13, 2);
        int i14 = i12 - (i13 * SrvAppDelegateImpl.MILLIS_IN_MINUTE);
        if (i14 == 0) {
            return stringBuffer.toString();
        }
        int i15 = i14 / 1000;
        stringBuffer.append(':');
        i.b(stringBuffer, i15, 2);
        int i16 = i14 - (i15 * 1000);
        if (i16 == 0) {
            return stringBuffer.toString();
        }
        stringBuffer.append('.');
        i.b(stringBuffer, i16, 3);
        return stringBuffer.toString();
    }

    private static so.f E(so.f fVar) {
        Set<String> b10 = fVar.b();
        if (b10 == null || b10.size() == 0) {
            throw new IllegalArgumentException("The provider doesn't have any available ids");
        } else if (!b10.contains("UTC")) {
            throw new IllegalArgumentException("The provider doesn't support UTC");
        } else if (f45274b.equals(fVar.a("UTC"))) {
            return fVar;
        } else {
            throw new IllegalArgumentException("Invalid UTC zone provided");
        }
    }

    private static String d(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        for (int i10 = 0; i10 < sb2.length(); i10++) {
            int digit = Character.digit(sb2.charAt(i10), 10);
            if (digit >= 0) {
                sb2.setCharAt(i10, (char) (digit + 48));
            }
        }
        return sb2.toString();
    }

    private static f f(String str, int i10) {
        if (i10 == 0) {
            return f45274b;
        }
        return new d(str, (String) null, i10, i10);
    }

    @FromString
    public static f g(String str) {
        if (str == null) {
            return k();
        }
        if (str.equals("UTC")) {
            return f45274b;
        }
        f a10 = v().a(str);
        if (a10 != null) {
            return a10;
        }
        if (str.startsWith("+") || str.startsWith("-")) {
            int B = B(str);
            if (((long) B) == 0) {
                return f45274b;
            }
            return f(D(B), B);
        }
        throw new IllegalArgumentException("The datetime zone id '" + str + "' is not recognised");
    }

    public static f h(TimeZone timeZone) {
        char charAt;
        if (timeZone == null) {
            return k();
        }
        String id2 = timeZone.getID();
        if (id2 == null) {
            throw new IllegalArgumentException("The TimeZone id must not be null");
        } else if (id2.equals("UTC")) {
            return f45274b;
        } else {
            f fVar = null;
            String j10 = j(id2);
            so.f v10 = v();
            if (j10 != null) {
                fVar = v10.a(j10);
            }
            if (fVar == null) {
                fVar = v10.a(id2);
            }
            if (fVar != null) {
                return fVar;
            }
            if (j10 != null || (!id2.startsWith("GMT+") && !id2.startsWith("GMT-"))) {
                throw new IllegalArgumentException("The datetime zone id '" + id2 + "' is not recognised");
            }
            String substring = id2.substring(3);
            if (substring.length() > 2 && (charAt = substring.charAt(1)) > '9' && Character.isDigit(charAt)) {
                substring = d(substring);
            }
            int B = B(substring);
            if (((long) B) == 0) {
                return f45274b;
            }
            return f(D(B), B);
        }
    }

    public static Set<String> i() {
        return v().b();
    }

    private static String j(String str) {
        return a.f45279a.get(str);
    }

    public static f k() {
        f fVar = f45277e.get();
        if (fVar != null) {
            return fVar;
        }
        try {
            String property = System.getProperty("org.joda.time.DateTimeZone.Timezone");
            if (property != null) {
                fVar = g(property);
            }
        } catch (RuntimeException unused) {
        }
        if (fVar == null) {
            try {
                fVar = h(TimeZone.getDefault());
            } catch (IllegalArgumentException unused2) {
            }
        }
        if (fVar == null) {
            fVar = f45274b;
        }
        AtomicReference<f> atomicReference = f45277e;
        if (!h.a(atomicReference, (Object) null, fVar)) {
            return atomicReference.get();
        }
        return fVar;
    }

    private static e l() {
        Class<e> cls = e.class;
        e eVar = null;
        try {
            String property = System.getProperty("org.joda.time.DateTimeZone.NameProvider");
            if (property != null) {
                Class<?> cls2 = Class.forName(property, false, f.class.getClassLoader());
                if (cls.isAssignableFrom(cls2)) {
                    eVar = (e) cls2.asSubclass(cls).getConstructor(new Class[0]).newInstance(new Object[0]);
                } else {
                    throw new IllegalArgumentException("System property referred to class that does not implement " + cls);
                }
            }
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        } catch (SecurityException unused) {
        }
        if (eVar == null) {
            return new so.c();
        }
        return eVar;
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:28:0x006e */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static so.f m() {
        /*
            java.lang.Class<so.f> r0 = so.f.class
            java.lang.String r1 = "org.joda.time.DateTimeZone.Provider"
            java.lang.String r1 = java.lang.System.getProperty(r1)     // Catch:{ SecurityException -> 0x0050 }
            if (r1 == 0) goto L_0x0050
            java.lang.Class<org.joda.time.f> r2 = org.joda.time.f.class
            java.lang.ClassLoader r2 = r2.getClassLoader()     // Catch:{ Exception -> 0x0049 }
            r3 = 0
            java.lang.Class r1 = java.lang.Class.forName(r1, r3, r2)     // Catch:{ Exception -> 0x0049 }
            boolean r2 = r0.isAssignableFrom(r1)     // Catch:{ Exception -> 0x0049 }
            if (r2 == 0) goto L_0x0032
            java.lang.Class r0 = r1.asSubclass(r0)     // Catch:{ Exception -> 0x0049 }
            java.lang.Class[] r1 = new java.lang.Class[r3]     // Catch:{ Exception -> 0x0049 }
            java.lang.reflect.Constructor r0 = r0.getConstructor(r1)     // Catch:{ Exception -> 0x0049 }
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x0049 }
            java.lang.Object r0 = r0.newInstance(r1)     // Catch:{ Exception -> 0x0049 }
            so.f r0 = (so.f) r0     // Catch:{ Exception -> 0x0049 }
            so.f r0 = E(r0)     // Catch:{ Exception -> 0x0049 }
            return r0
        L_0x0032:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch:{ Exception -> 0x0049 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0049 }
            r2.<init>()     // Catch:{ Exception -> 0x0049 }
            java.lang.String r3 = "System property referred to class that does not implement "
            r2.append(r3)     // Catch:{ Exception -> 0x0049 }
            r2.append(r0)     // Catch:{ Exception -> 0x0049 }
            java.lang.String r0 = r2.toString()     // Catch:{ Exception -> 0x0049 }
            r1.<init>(r0)     // Catch:{ Exception -> 0x0049 }
            throw r1     // Catch:{ Exception -> 0x0049 }
        L_0x0049:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch:{ SecurityException -> 0x0050 }
            r1.<init>(r0)     // Catch:{ SecurityException -> 0x0050 }
            throw r1     // Catch:{ SecurityException -> 0x0050 }
        L_0x0050:
            java.lang.String r0 = "org.joda.time.DateTimeZone.Folder"
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch:{ SecurityException -> 0x006e }
            if (r0 == 0) goto L_0x006e
            so.h r1 = new so.h     // Catch:{ Exception -> 0x0067 }
            java.io.File r2 = new java.io.File     // Catch:{ Exception -> 0x0067 }
            r2.<init>(r0)     // Catch:{ Exception -> 0x0067 }
            r1.<init>((java.io.File) r2)     // Catch:{ Exception -> 0x0067 }
            so.f r0 = E(r1)     // Catch:{ Exception -> 0x0067 }
            return r0
        L_0x0067:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch:{ SecurityException -> 0x006e }
            r1.<init>(r0)     // Catch:{ SecurityException -> 0x006e }
            throw r1     // Catch:{ SecurityException -> 0x006e }
        L_0x006e:
            so.h r0 = new so.h     // Catch:{ Exception -> 0x007a }
            java.lang.String r1 = "org/joda/time/tz/data"
            r0.<init>((java.lang.String) r1)     // Catch:{ Exception -> 0x007a }
            so.f r0 = E(r0)     // Catch:{ Exception -> 0x007a }
            return r0
        L_0x007a:
            r0 = move-exception
            r0.printStackTrace()
            so.g r0 = new so.g
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.f.m():so.f");
    }

    public static e r() {
        AtomicReference<e> atomicReference = f45276d;
        e eVar = atomicReference.get();
        if (eVar != null) {
            return eVar;
        }
        e l10 = l();
        if (!h.a(atomicReference, (Object) null, l10)) {
            return atomicReference.get();
        }
        return l10;
    }

    public static so.f v() {
        AtomicReference<so.f> atomicReference = f45275c;
        so.f fVar = atomicReference.get();
        if (fVar != null) {
            return fVar;
        }
        so.f m10 = m();
        if (!h.a(atomicReference, (Object) null, m10)) {
            return atomicReference.get();
        }
        return m10;
    }

    public abstract long A(long j10);

    public abstract long C(long j10);

    public long a(long j10, boolean z10) {
        long j11 = j10 - 10800000;
        long s10 = (long) s(j11);
        long s11 = (long) s(10800000 + j10);
        if (s10 <= s11) {
            return j10;
        }
        long j12 = s10 - s11;
        long A = A(j11);
        long j13 = A - j12;
        long j14 = A + j12;
        if (j10 < j13 || j10 >= j14) {
            return j10;
        }
        if (j10 - j13 >= j12) {
            if (z10) {
                return j10;
            }
            return j10 - j12;
        } else if (z10) {
            return j10 + j12;
        } else {
            return j10;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0057 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long b(long r12, boolean r14) {
        /*
            r11 = this;
            int r0 = r11.s(r12)
            long r1 = (long) r0
            long r1 = r12 - r1
            int r3 = r11.s(r1)
            if (r0 == r3) goto L_0x003d
            if (r14 != 0) goto L_0x0011
            if (r0 >= 0) goto L_0x003d
        L_0x0011:
            long r4 = r11.A(r1)
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r8 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r8 != 0) goto L_0x001f
            r4 = r6
        L_0x001f:
            long r1 = (long) r3
            long r1 = r12 - r1
            long r8 = r11.A(r1)
            int r10 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r10 != 0) goto L_0x002b
            goto L_0x002c
        L_0x002b:
            r6 = r8
        L_0x002c:
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 == 0) goto L_0x003d
            if (r14 != 0) goto L_0x0033
            goto L_0x003e
        L_0x0033:
            org.joda.time.k r14 = new org.joda.time.k
            java.lang.String r0 = r11.n()
            r14.<init>(r12, r0)
            throw r14
        L_0x003d:
            r0 = r3
        L_0x003e:
            long r0 = (long) r0
            long r2 = r12 - r0
            long r4 = r12 ^ r2
            r6 = 0
            int r14 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r14 >= 0) goto L_0x0057
            long r12 = r12 ^ r0
            int r14 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r14 < 0) goto L_0x004f
            goto L_0x0057
        L_0x004f:
            java.lang.ArithmeticException r12 = new java.lang.ArithmeticException
            java.lang.String r13 = "Subtracting time zone offset caused overflow"
            r12.<init>(r13)
            throw r12
        L_0x0057:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.f.b(long, boolean):long");
    }

    public long c(long j10, boolean z10, long j11) {
        int s10 = s(j11);
        long j12 = j10 - ((long) s10);
        if (s(j12) == s10) {
            return j12;
        }
        return b(j10, z10);
    }

    public long e(long j10) {
        long s10 = (long) s(j10);
        long j11 = j10 + s10;
        if ((j10 ^ j11) >= 0 || (j10 ^ s10) < 0) {
            return j11;
        }
        throw new ArithmeticException("Adding time zone offset caused overflow");
    }

    public abstract boolean equals(Object obj);

    public int hashCode() {
        return n().hashCode() + 57;
    }

    @ToString
    public final String n() {
        return this.f45278a;
    }

    public long o(f fVar, long j10) {
        if (fVar == null) {
            fVar = k();
        }
        f fVar2 = fVar;
        if (fVar2 == this) {
            return j10;
        }
        return fVar2.c(e(j10), false, j10);
    }

    public String p(long j10, Locale locale) {
        String str;
        if (locale == null) {
            locale = Locale.getDefault();
        }
        String q10 = q(j10);
        if (q10 == null) {
            return this.f45278a;
        }
        e r10 = r();
        if (r10 instanceof so.c) {
            str = ((so.c) r10).d(locale, this.f45278a, q10, z(j10));
        } else {
            str = r10.a(locale, this.f45278a, q10);
        }
        if (str != null) {
            return str;
        }
        return D(s(j10));
    }

    public abstract String q(long j10);

    public abstract int s(long j10);

    public final int t(s sVar) {
        if (sVar == null) {
            return s(e.b());
        }
        return s(sVar.getMillis());
    }

    public String toString() {
        return n();
    }

    public int u(long j10) {
        int s10 = s(j10);
        long j11 = j10 - ((long) s10);
        int s11 = s(j11);
        if (s10 != s11) {
            if (s10 - s11 < 0) {
                long A = A(j11);
                long j12 = Long.MAX_VALUE;
                if (A == j11) {
                    A = Long.MAX_VALUE;
                }
                long j13 = j10 - ((long) s11);
                long A2 = A(j13);
                if (A2 != j13) {
                    j12 = A2;
                }
                if (A != j12) {
                    return s10;
                }
            }
        } else if (s10 >= 0) {
            long C = C(j11);
            if (C < j11) {
                int s12 = s(C);
                if (j11 - C <= ((long) (s12 - s10))) {
                    return s12;
                }
            }
        }
        return s11;
    }

    public String w(long j10, Locale locale) {
        String str;
        if (locale == null) {
            locale = Locale.getDefault();
        }
        String q10 = q(j10);
        if (q10 == null) {
            return this.f45278a;
        }
        e r10 = r();
        if (r10 instanceof so.c) {
            str = ((so.c) r10).g(locale, this.f45278a, q10, z(j10));
        } else {
            str = r10.b(locale, this.f45278a, q10);
        }
        if (str != null) {
            return str;
        }
        return D(s(j10));
    }

    /* access modifiers changed from: protected */
    public Object writeReplace() throws ObjectStreamException {
        return new b(this.f45278a);
    }

    public abstract int x(long j10);

    public abstract boolean y();

    public boolean z(long j10) {
        return s(j10) == x(j10);
    }
}
