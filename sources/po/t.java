package po;

import java.util.concurrent.ConcurrentHashMap;
import org.joda.time.a;
import org.joda.time.f;
import po.a;

public final class t extends f {
    private static final long serialVersionUID = -861407383323710522L;

    /* renamed from: u0  reason: collision with root package name */
    private static final t f45803u0 = N0(f.f45274b);

    /* renamed from: v0  reason: collision with root package name */
    private static final ConcurrentHashMap<f, t[]> f45804v0 = new ConcurrentHashMap<>();

    private t(a aVar, Object obj, int i10) {
        super(aVar, obj, i10);
    }

    public static t N0(f fVar) {
        return O0(fVar, 4);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0010, code lost:
        r1 = new po.t[7];
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static po.t O0(org.joda.time.f r5, int r6) {
        /*
            if (r5 != 0) goto L_0x0006
            org.joda.time.f r5 = org.joda.time.f.k()
        L_0x0006:
            java.util.concurrent.ConcurrentHashMap<org.joda.time.f, po.t[]> r0 = f45804v0
            java.lang.Object r1 = r0.get(r5)
            po.t[] r1 = (po.t[]) r1
            if (r1 != 0) goto L_0x001c
            r1 = 7
            po.t[] r1 = new po.t[r1]
            java.lang.Object r0 = r0.putIfAbsent(r5, r1)
            po.t[] r0 = (po.t[]) r0
            if (r0 == 0) goto L_0x001c
            r1 = r0
        L_0x001c:
            int r0 = r6 + -1
            r2 = r1[r0]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0049 }
            if (r2 != 0) goto L_0x0048
            monitor-enter(r1)
            r2 = r1[r0]     // Catch:{ all -> 0x0045 }
            if (r2 != 0) goto L_0x0043
            org.joda.time.f r2 = org.joda.time.f.f45274b     // Catch:{ all -> 0x0045 }
            r3 = 0
            if (r5 != r2) goto L_0x0032
            po.t r5 = new po.t     // Catch:{ all -> 0x0045 }
            r5.<init>(r3, r3, r6)     // Catch:{ all -> 0x0045 }
            goto L_0x0040
        L_0x0032:
            po.t r2 = O0(r2, r6)     // Catch:{ all -> 0x0045 }
            po.t r4 = new po.t     // Catch:{ all -> 0x0045 }
            po.y r5 = po.y.X(r2, r5)     // Catch:{ all -> 0x0045 }
            r4.<init>(r5, r3, r6)     // Catch:{ all -> 0x0045 }
            r5 = r4
        L_0x0040:
            r1[r0] = r5     // Catch:{ all -> 0x0045 }
            r2 = r5
        L_0x0043:
            monitor-exit(r1)     // Catch:{ all -> 0x0045 }
            goto L_0x0048
        L_0x0045:
            r5 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0045 }
            throw r5
        L_0x0048:
            return r2
        L_0x0049:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Invalid min days in first week: "
            r0.append(r1)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: po.t.O0(org.joda.time.f, int):po.t");
    }

    public static t P0() {
        return f45803u0;
    }

    private Object readResolve() {
        a S = S();
        int w02 = w0();
        if (w02 == 0) {
            w02 = 4;
        }
        if (S == null) {
            return O0(f.f45274b, w02);
        }
        return O0(S.o(), w02);
    }

    public a L() {
        return f45803u0;
    }

    /* access modifiers changed from: package-private */
    public boolean L0(int i10) {
        return (i10 & 3) == 0 && (i10 % 100 != 0 || i10 % 400 == 0);
    }

    public a M(f fVar) {
        if (fVar == null) {
            fVar = f.k();
        }
        if (fVar == o()) {
            return this;
        }
        return N0(fVar);
    }

    /* access modifiers changed from: protected */
    public void R(a.C0849a aVar) {
        if (S() == null) {
            super.R(aVar);
        }
    }

    /* access modifiers changed from: package-private */
    public long X(int i10) {
        int i11;
        int i12 = i10 / 100;
        if (i10 < 0) {
            i11 = ((((i10 + 3) >> 2) - i12) + ((i12 + 3) >> 2)) - 1;
        } else {
            i11 = ((i10 >> 2) - i12) + (i12 >> 2);
            if (L0(i10)) {
                i11--;
            }
        }
        return ((((long) i10) * 365) + ((long) (i11 - 719527))) * 86400000;
    }

    /* access modifiers changed from: package-private */
    public long Y() {
        return 31083597720000L;
    }

    /* access modifiers changed from: package-private */
    public long Z() {
        return 2629746000L;
    }

    /* access modifiers changed from: package-private */
    public long a0() {
        return 31556952000L;
    }

    /* access modifiers changed from: package-private */
    public long b0() {
        return 15778476000L;
    }

    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public /* bridge */ /* synthetic */ long m(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        return super.m(i10, i11, i12, i13);
    }

    public /* bridge */ /* synthetic */ long n(int i10, int i11, int i12, int i13, int i14, int i15, int i16) throws IllegalArgumentException {
        return super.n(i10, i11, i12, i13, i14, i15, i16);
    }

    public /* bridge */ /* synthetic */ f o() {
        return super.o();
    }

    /* access modifiers changed from: package-private */
    public int t0() {
        return 292278993;
    }

    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    /* access modifiers changed from: package-private */
    public int v0() {
        return -292275054;
    }

    public /* bridge */ /* synthetic */ int w0() {
        return super.w0();
    }
}
