package po;

import java.util.concurrent.ConcurrentHashMap;
import org.joda.time.a;
import org.joda.time.d;
import org.joda.time.f;
import org.joda.time.j;
import po.a;
import ro.q;

public final class w extends f {
    private static final long serialVersionUID = -8731039522547897247L;

    /* renamed from: u0  reason: collision with root package name */
    private static final w f45807u0 = O0(f.f45274b);

    /* renamed from: v0  reason: collision with root package name */
    private static final ConcurrentHashMap<f, w[]> f45808v0 = new ConcurrentHashMap<>();

    w(a aVar, Object obj, int i10) {
        super(aVar, obj, i10);
    }

    static int N0(int i10) {
        if (i10 > 0) {
            return i10;
        }
        if (i10 != 0) {
            return i10 + 1;
        }
        throw new j(d.U(), Integer.valueOf(i10), (Number) null, (Number) null);
    }

    public static w O0(f fVar) {
        return P0(fVar, 4);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0010, code lost:
        r1 = new po.w[7];
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static po.w P0(org.joda.time.f r5, int r6) {
        /*
            if (r5 != 0) goto L_0x0006
            org.joda.time.f r5 = org.joda.time.f.k()
        L_0x0006:
            java.util.concurrent.ConcurrentHashMap<org.joda.time.f, po.w[]> r0 = f45808v0
            java.lang.Object r1 = r0.get(r5)
            po.w[] r1 = (po.w[]) r1
            if (r1 != 0) goto L_0x001c
            r1 = 7
            po.w[] r1 = new po.w[r1]
            java.lang.Object r0 = r0.putIfAbsent(r5, r1)
            po.w[] r0 = (po.w[]) r0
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
            po.w r5 = new po.w     // Catch:{ all -> 0x0045 }
            r5.<init>(r3, r3, r6)     // Catch:{ all -> 0x0045 }
            goto L_0x0040
        L_0x0032:
            po.w r2 = P0(r2, r6)     // Catch:{ all -> 0x0045 }
            po.w r4 = new po.w     // Catch:{ all -> 0x0045 }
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
        throw new UnsupportedOperationException("Method not decompiled: po.w.P0(org.joda.time.f, int):po.w");
    }

    private Object readResolve() {
        a S = S();
        int w02 = w0();
        if (w02 == 0) {
            w02 = 4;
        }
        if (S == null) {
            return P0(f.f45274b, w02);
        }
        return P0(S.o(), w02);
    }

    public a L() {
        return f45807u0;
    }

    /* access modifiers changed from: package-private */
    public boolean L0(int i10) {
        return (i10 & 3) == 0;
    }

    public a M(f fVar) {
        if (fVar == null) {
            fVar = f.k();
        }
        if (fVar == o()) {
            return this;
        }
        return O0(fVar);
    }

    /* access modifiers changed from: protected */
    public void R(a.C0849a aVar) {
        if (S() == null) {
            super.R(aVar);
            aVar.E = new q(this, aVar.E);
            aVar.B = new q(this, aVar.B);
        }
    }

    /* access modifiers changed from: package-private */
    public long X(int i10) {
        int i11;
        int i12 = i10 - 1968;
        if (i12 <= 0) {
            i11 = (i12 + 3) >> 2;
        } else {
            int i13 = i12 >> 2;
            i11 = !L0(i10) ? i13 + 1 : i13;
        }
        return (((((long) i12) * 365) + ((long) i11)) * 86400000) - 62035200000L;
    }

    /* access modifiers changed from: package-private */
    public long Y() {
        return 31083663600000L;
    }

    /* access modifiers changed from: package-private */
    public long Z() {
        return 2629800000L;
    }

    /* access modifiers changed from: package-private */
    public long a0() {
        return 31557600000L;
    }

    /* access modifiers changed from: package-private */
    public long b0() {
        return 15778800000L;
    }

    /* access modifiers changed from: package-private */
    public long c0(int i10, int i11, int i12) throws IllegalArgumentException {
        return super.c0(N0(i10), i11, i12);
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
        return 292272992;
    }

    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    /* access modifiers changed from: package-private */
    public int v0() {
        return -292269054;
    }

    public /* bridge */ /* synthetic */ int w0() {
        return super.w0();
    }
}
