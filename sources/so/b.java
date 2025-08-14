package so;

import java.io.DataInput;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import org.joda.time.f;
import po.u;

public class b {

    private static final class a extends f {
        private static final long serialVersionUID = 6941492635554961361L;

        /* renamed from: f  reason: collision with root package name */
        final int f46481f;

        /* renamed from: g  reason: collision with root package name */
        final d f46482g;

        /* renamed from: h  reason: collision with root package name */
        final d f46483h;

        a(String str, int i10, d dVar, d dVar2) {
            super(str);
            this.f46481f = i10;
            this.f46482g = dVar;
            this.f46483h = dVar2;
        }

        private d F(long j10) {
            long j11;
            int i10 = this.f46481f;
            d dVar = this.f46482g;
            d dVar2 = this.f46483h;
            try {
                j11 = dVar.c(j10, i10, dVar2.b());
            } catch (ArithmeticException | IllegalArgumentException unused) {
                j11 = j10;
            }
            try {
                j10 = dVar2.c(j10, i10, dVar.b());
            } catch (ArithmeticException | IllegalArgumentException unused2) {
            }
            if (j11 > j10) {
                return dVar;
            }
            return dVar2;
        }

        static a G(DataInput dataInput, String str) throws IOException {
            return new a(str, (int) b.c(dataInput), d.e(dataInput), d.e(dataInput));
        }

        /* JADX WARNING: Code restructure failed: missing block: B:6:0x0016, code lost:
            if (r5 < 0) goto L_0x0018;
         */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0031  */
        /* JADX WARNING: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public long A(long r9) {
            /*
                r8 = this;
                int r0 = r8.f46481f
                so.b$d r1 = r8.f46482g
                so.b$d r2 = r8.f46483h
                r3 = 0
                int r5 = r2.b()     // Catch:{ ArithmeticException | IllegalArgumentException -> 0x0018 }
                long r5 = r1.c(r9, r0, r5)     // Catch:{ ArithmeticException | IllegalArgumentException -> 0x0018 }
                int r7 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
                if (r7 <= 0) goto L_0x0019
                int r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r7 >= 0) goto L_0x0019
            L_0x0018:
                r5 = r9
            L_0x0019:
                int r1 = r1.b()     // Catch:{ ArithmeticException | IllegalArgumentException -> 0x002c }
                long r0 = r2.c(r9, r0, r1)     // Catch:{ ArithmeticException | IllegalArgumentException -> 0x002c }
                int r2 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
                if (r2 <= 0) goto L_0x002a
                int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                if (r2 >= 0) goto L_0x002a
                goto L_0x002d
            L_0x002a:
                r9 = r0
                goto L_0x002d
            L_0x002c:
            L_0x002d:
                int r0 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
                if (r0 <= 0) goto L_0x0032
                r5 = r9
            L_0x0032:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: so.b.a.A(long):long");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:6:0x0019, code lost:
            if (r7 > 0) goto L_0x001b;
         */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0035  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public long C(long r11) {
            /*
                r10 = this;
                r0 = 1
                long r11 = r11 + r0
                int r2 = r10.f46481f
                so.b$d r3 = r10.f46482g
                so.b$d r4 = r10.f46483h
                r5 = 0
                int r7 = r4.b()     // Catch:{ ArithmeticException | IllegalArgumentException -> 0x001b }
                long r7 = r3.d(r11, r2, r7)     // Catch:{ ArithmeticException | IllegalArgumentException -> 0x001b }
                int r9 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
                if (r9 >= 0) goto L_0x001c
                int r9 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
                if (r9 <= 0) goto L_0x001c
            L_0x001b:
                r7 = r11
            L_0x001c:
                int r3 = r3.b()     // Catch:{ ArithmeticException | IllegalArgumentException -> 0x002f }
                long r2 = r4.d(r11, r2, r3)     // Catch:{ ArithmeticException | IllegalArgumentException -> 0x002f }
                int r4 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
                if (r4 >= 0) goto L_0x002d
                int r4 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
                if (r4 <= 0) goto L_0x002d
                goto L_0x0030
            L_0x002d:
                r11 = r2
                goto L_0x0030
            L_0x002f:
            L_0x0030:
                int r2 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
                if (r2 <= 0) goto L_0x0035
                goto L_0x0036
            L_0x0035:
                r7 = r11
            L_0x0036:
                long r7 = r7 - r0
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: so.b.a.C(long):long");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!n().equals(aVar.n()) || this.f46481f != aVar.f46481f || !this.f46482g.equals(aVar.f46482g) || !this.f46483h.equals(aVar.f46483h)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{Integer.valueOf(this.f46481f), this.f46482g, this.f46483h});
        }

        public String q(long j10) {
            return F(j10).a();
        }

        public int s(long j10) {
            return this.f46481f + F(j10).b();
        }

        public int x(long j10) {
            return this.f46481f;
        }

        public boolean y() {
            return false;
        }
    }

    /* renamed from: so.b$b  reason: collision with other inner class name */
    private static final class C0862b {

        /* renamed from: a  reason: collision with root package name */
        final char f46484a;

        /* renamed from: b  reason: collision with root package name */
        final int f46485b;

        /* renamed from: c  reason: collision with root package name */
        final int f46486c;

        /* renamed from: d  reason: collision with root package name */
        final int f46487d;

        /* renamed from: e  reason: collision with root package name */
        final boolean f46488e;

        /* renamed from: f  reason: collision with root package name */
        final int f46489f;

        C0862b(char c10, int i10, int i11, int i12, boolean z10, int i13) {
            if (c10 == 'u' || c10 == 'w' || c10 == 's') {
                this.f46484a = c10;
                this.f46485b = i10;
                this.f46486c = i11;
                this.f46487d = i12;
                this.f46488e = z10;
                this.f46489f = i13;
                return;
            }
            throw new IllegalArgumentException("Unknown mode: " + c10);
        }

        static C0862b c(DataInput dataInput) throws IOException {
            return new C0862b((char) dataInput.readUnsignedByte(), dataInput.readUnsignedByte(), dataInput.readByte(), dataInput.readUnsignedByte(), dataInput.readBoolean(), (int) b.c(dataInput));
        }

        private long d(org.joda.time.a aVar, long j10) {
            if (this.f46486c >= 0) {
                return aVar.f().C(j10, this.f46486c);
            }
            return aVar.f().a(aVar.A().a(aVar.f().C(j10, 1), 1), this.f46486c);
        }

        private long e(org.joda.time.a aVar, long j10) {
            try {
                return d(aVar, j10);
            } catch (IllegalArgumentException e10) {
                if (this.f46485b == 2 && this.f46486c == 29) {
                    while (!aVar.N().t(j10)) {
                        j10 = aVar.N().a(j10, 1);
                    }
                    return d(aVar, j10);
                }
                throw e10;
            }
        }

        private long f(org.joda.time.a aVar, long j10) {
            try {
                return d(aVar, j10);
            } catch (IllegalArgumentException e10) {
                if (this.f46485b == 2 && this.f46486c == 29) {
                    while (!aVar.N().t(j10)) {
                        j10 = aVar.N().a(j10, -1);
                    }
                    return d(aVar, j10);
                }
                throw e10;
            }
        }

        private long g(org.joda.time.a aVar, long j10) {
            int c10 = this.f46487d - aVar.g().c(j10);
            if (c10 == 0) {
                return j10;
            }
            if (this.f46488e) {
                if (c10 < 0) {
                    c10 += 7;
                }
            } else if (c10 > 0) {
                c10 -= 7;
            }
            return aVar.g().a(j10, c10);
        }

        public long a(long j10, int i10, int i11) {
            char c10 = this.f46484a;
            if (c10 == 'w') {
                i10 += i11;
            } else if (c10 != 's') {
                i10 = 0;
            }
            long j11 = (long) i10;
            long j12 = j10 + j11;
            u X = u.X();
            long e10 = e(X, X.v().a(X.v().C(X.A().C(j12, this.f46485b), 0), Math.min(this.f46489f, 86399999)));
            if (this.f46487d != 0) {
                e10 = g(X, e10);
                if (e10 <= j12) {
                    e10 = g(X, e(X, X.A().C(X.N().a(e10, 1), this.f46485b)));
                }
            } else if (e10 <= j12) {
                e10 = e(X, X.N().a(e10, 1));
            }
            return X.v().a(X.v().C(e10, 0), this.f46489f) - j11;
        }

        public long b(long j10, int i10, int i11) {
            char c10 = this.f46484a;
            if (c10 == 'w') {
                i10 += i11;
            } else if (c10 != 's') {
                i10 = 0;
            }
            long j11 = (long) i10;
            long j12 = j10 + j11;
            u X = u.X();
            long f10 = f(X, X.v().a(X.v().C(X.A().C(j12, this.f46485b), 0), this.f46489f));
            if (this.f46487d != 0) {
                f10 = g(X, f10);
                if (f10 >= j12) {
                    f10 = g(X, f(X, X.A().C(X.N().a(f10, -1), this.f46485b)));
                }
            } else if (f10 >= j12) {
                f10 = f(X, X.N().a(f10, -1));
            }
            return X.v().a(X.v().C(f10, 0), this.f46489f) - j11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0862b)) {
                return false;
            }
            C0862b bVar = (C0862b) obj;
            if (this.f46484a == bVar.f46484a && this.f46485b == bVar.f46485b && this.f46486c == bVar.f46486c && this.f46487d == bVar.f46487d && this.f46488e == bVar.f46488e && this.f46489f == bVar.f46489f) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{Character.valueOf(this.f46484a), Integer.valueOf(this.f46485b), Integer.valueOf(this.f46486c), Integer.valueOf(this.f46487d), Boolean.valueOf(this.f46488e), Integer.valueOf(this.f46489f)});
        }

        public String toString() {
            return "[OfYear]\nMode: " + this.f46484a + 10 + "MonthOfYear: " + this.f46485b + 10 + "DayOfMonth: " + this.f46486c + 10 + "DayOfWeek: " + this.f46487d + 10 + "AdvanceDayOfWeek: " + this.f46488e + 10 + "MillisOfDay: " + this.f46489f + 10;
        }
    }

    private static final class c extends f {
        private static final long serialVersionUID = 7811976468055766265L;

        /* renamed from: f  reason: collision with root package name */
        private final long[] f46490f;

        /* renamed from: g  reason: collision with root package name */
        private final int[] f46491g;

        /* renamed from: h  reason: collision with root package name */
        private final int[] f46492h;

        /* renamed from: i  reason: collision with root package name */
        private final String[] f46493i;

        /* renamed from: j  reason: collision with root package name */
        private final a f46494j;

        private c(String str, long[] jArr, int[] iArr, int[] iArr2, String[] strArr, a aVar) {
            super(str);
            this.f46490f = jArr;
            this.f46491g = iArr;
            this.f46492h = iArr2;
            this.f46493i = strArr;
            this.f46494j = aVar;
        }

        static c F(DataInput dataInput, String str) throws IOException {
            a aVar;
            int i10;
            int readUnsignedShort = dataInput.readUnsignedShort();
            String[] strArr = new String[readUnsignedShort];
            for (int i11 = 0; i11 < readUnsignedShort; i11++) {
                strArr[i11] = dataInput.readUTF();
            }
            int readInt = dataInput.readInt();
            long[] jArr = new long[readInt];
            int[] iArr = new int[readInt];
            int[] iArr2 = new int[readInt];
            String[] strArr2 = new String[readInt];
            for (int i12 = 0; i12 < readInt; i12++) {
                jArr[i12] = b.c(dataInput);
                iArr[i12] = (int) b.c(dataInput);
                iArr2[i12] = (int) b.c(dataInput);
                if (readUnsignedShort < 256) {
                    try {
                        i10 = dataInput.readUnsignedByte();
                    } catch (ArrayIndexOutOfBoundsException unused) {
                        throw new IOException("Invalid encoding");
                    }
                } else {
                    i10 = dataInput.readUnsignedShort();
                }
                strArr2[i12] = strArr[i10];
            }
            if (dataInput.readBoolean()) {
                aVar = a.G(dataInput, str);
            } else {
                aVar = null;
            }
            return new c(str, jArr, iArr, iArr2, strArr2, aVar);
        }

        public long A(long j10) {
            int i10;
            long[] jArr = this.f46490f;
            int binarySearch = Arrays.binarySearch(jArr, j10);
            if (binarySearch >= 0) {
                i10 = binarySearch + 1;
            } else {
                i10 = ~binarySearch;
            }
            if (i10 < jArr.length) {
                return jArr[i10];
            }
            a aVar = this.f46494j;
            if (aVar == null) {
                return j10;
            }
            long j11 = jArr[jArr.length - 1];
            if (j10 < j11) {
                j10 = j11;
            }
            return aVar.A(j10);
        }

        public long C(long j10) {
            long[] jArr = this.f46490f;
            int binarySearch = Arrays.binarySearch(jArr, j10);
            if (binarySearch < 0) {
                int i10 = ~binarySearch;
                if (i10 < jArr.length) {
                    if (i10 > 0) {
                        long j11 = jArr[i10 - 1];
                        if (j11 > Long.MIN_VALUE) {
                            return j11 - 1;
                        }
                    }
                    return j10;
                }
                a aVar = this.f46494j;
                if (aVar != null) {
                    long C = aVar.C(j10);
                    if (C < j10) {
                        return C;
                    }
                }
                long j12 = jArr[i10 - 1];
                if (j12 > Long.MIN_VALUE) {
                    return j12 - 1;
                }
                return j10;
            } else if (j10 > Long.MIN_VALUE) {
                return j10 - 1;
            } else {
                return j10;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (n().equals(cVar.n()) && Arrays.equals(this.f46490f, cVar.f46490f) && Arrays.equals(this.f46493i, cVar.f46493i) && Arrays.equals(this.f46491g, cVar.f46491g) && Arrays.equals(this.f46492h, cVar.f46492h)) {
                a aVar = this.f46494j;
                a aVar2 = cVar.f46494j;
                if (aVar == null) {
                    if (aVar2 == null) {
                        return true;
                    }
                } else if (aVar.equals(aVar2)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return n().hashCode();
        }

        public String q(long j10) {
            long[] jArr = this.f46490f;
            int binarySearch = Arrays.binarySearch(jArr, j10);
            if (binarySearch >= 0) {
                return this.f46493i[binarySearch];
            }
            int i10 = ~binarySearch;
            if (i10 >= jArr.length) {
                a aVar = this.f46494j;
                if (aVar == null) {
                    return this.f46493i[i10 - 1];
                }
                return aVar.q(j10);
            } else if (i10 > 0) {
                return this.f46493i[i10 - 1];
            } else {
                return "UTC";
            }
        }

        public int s(long j10) {
            long[] jArr = this.f46490f;
            int binarySearch = Arrays.binarySearch(jArr, j10);
            if (binarySearch >= 0) {
                return this.f46491g[binarySearch];
            }
            int i10 = ~binarySearch;
            if (i10 >= jArr.length) {
                a aVar = this.f46494j;
                if (aVar == null) {
                    return this.f46491g[i10 - 1];
                }
                return aVar.s(j10);
            } else if (i10 > 0) {
                return this.f46491g[i10 - 1];
            } else {
                return 0;
            }
        }

        public int x(long j10) {
            long[] jArr = this.f46490f;
            int binarySearch = Arrays.binarySearch(jArr, j10);
            if (binarySearch >= 0) {
                return this.f46492h[binarySearch];
            }
            int i10 = ~binarySearch;
            if (i10 >= jArr.length) {
                a aVar = this.f46494j;
                if (aVar == null) {
                    return this.f46492h[i10 - 1];
                }
                return aVar.x(j10);
            } else if (i10 > 0) {
                return this.f46492h[i10 - 1];
            } else {
                return 0;
            }
        }

        public boolean y() {
            return false;
        }
    }

    private static final class d {

        /* renamed from: a  reason: collision with root package name */
        final C0862b f46495a;

        /* renamed from: b  reason: collision with root package name */
        final String f46496b;

        /* renamed from: c  reason: collision with root package name */
        final int f46497c;

        d(C0862b bVar, String str, int i10) {
            this.f46495a = bVar;
            this.f46496b = str;
            this.f46497c = i10;
        }

        static d e(DataInput dataInput) throws IOException {
            return new d(C0862b.c(dataInput), dataInput.readUTF(), (int) b.c(dataInput));
        }

        public String a() {
            return this.f46496b;
        }

        public int b() {
            return this.f46497c;
        }

        public long c(long j10, int i10, int i11) {
            return this.f46495a.a(j10, i10, i11);
        }

        public long d(long j10, int i10, int i11) {
            return this.f46495a.b(j10, i10, i11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f46497c != dVar.f46497c || !this.f46496b.equals(dVar.f46496b) || !this.f46495a.equals(dVar.f46495a)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{Integer.valueOf(this.f46497c), this.f46496b, this.f46495a});
        }

        public String toString() {
            return this.f46495a + " named " + this.f46496b + " at " + this.f46497c;
        }
    }

    public static f a(DataInput dataInput, String str) throws IOException {
        int readUnsignedByte = dataInput.readUnsignedByte();
        if (readUnsignedByte == 67) {
            return a.G(c.F(dataInput, str));
        }
        if (readUnsignedByte == 70) {
            d dVar = new d(str, dataInput.readUTF(), (int) c(dataInput), (int) c(dataInput));
            f fVar = f.f45274b;
            if (dVar.equals(fVar)) {
                return fVar;
            }
            return dVar;
        } else if (readUnsignedByte == 80) {
            return c.F(dataInput, str);
        } else {
            throw new IOException("Invalid encoding");
        }
    }

    public static f b(InputStream inputStream, String str) throws IOException {
        if (inputStream instanceof DataInput) {
            return a((DataInput) inputStream, str);
        }
        return a(new DataInputStream(inputStream), str);
    }

    static long c(DataInput dataInput) throws IOException {
        long readUnsignedByte;
        long j10;
        int readUnsignedByte2 = dataInput.readUnsignedByte();
        int i10 = readUnsignedByte2 >> 6;
        if (i10 == 1) {
            readUnsignedByte = (long) (dataInput.readUnsignedByte() | ((readUnsignedByte2 << 26) >> 2) | (dataInput.readUnsignedByte() << 16) | (dataInput.readUnsignedByte() << 8));
            j10 = 60000;
        } else if (i10 == 2) {
            readUnsignedByte = ((((long) readUnsignedByte2) << 58) >> 26) | ((long) (dataInput.readUnsignedByte() << 24)) | ((long) (dataInput.readUnsignedByte() << 16)) | ((long) (dataInput.readUnsignedByte() << 8)) | ((long) dataInput.readUnsignedByte());
            j10 = 1000;
        } else if (i10 == 3) {
            return dataInput.readLong();
        } else {
            readUnsignedByte = (long) ((readUnsignedByte2 << 26) >> 26);
            j10 = 1800000;
        }
        return readUnsignedByte * j10;
    }
}
