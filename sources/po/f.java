package po;

import org.joda.time.a;

abstract class f extends c {

    /* renamed from: q0  reason: collision with root package name */
    private static final int[] f45761q0 = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    /* renamed from: r0  reason: collision with root package name */
    private static final int[] f45762r0 = {31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    /* renamed from: s0  reason: collision with root package name */
    private static final long[] f45763s0 = new long[12];
    private static final long serialVersionUID = 538276888268L;

    /* renamed from: t0  reason: collision with root package name */
    private static final long[] f45764t0 = new long[12];

    static {
        long j10 = 0;
        long j11 = 0;
        int i10 = 0;
        while (i10 < 11) {
            j10 += ((long) f45761q0[i10]) * 86400000;
            int i11 = i10 + 1;
            f45763s0[i11] = j10;
            j11 += ((long) f45762r0[i10]) * 86400000;
            f45764t0[i11] = j11;
            i10 = i11;
        }
    }

    f(a aVar, Object obj, int i10) {
        super(aVar, obj, i10);
    }

    /* access modifiers changed from: package-private */
    public long F0(long j10, long j11) {
        int E0 = E0(j10);
        int E02 = E0(j11);
        long H0 = j10 - H0(E0);
        long H02 = j11 - H0(E02);
        if (H02 >= 5097600000L) {
            if (L0(E02)) {
                if (!L0(E0)) {
                    H02 -= 86400000;
                }
            } else if (H0 >= 5097600000L && L0(E0)) {
                H0 -= 86400000;
            }
        }
        int i10 = E0 - E02;
        if (H0 < H02) {
            i10--;
        }
        return (long) i10;
    }

    /* access modifiers changed from: package-private */
    public boolean K0(long j10) {
        return f().c(j10) == 29 && A().t(j10);
    }

    /* access modifiers changed from: package-private */
    public long M0(long j10, int i10) {
        int E0 = E0(j10);
        int j02 = j0(j10, E0);
        int u02 = u0(j10);
        if (j02 > 59) {
            if (L0(E0)) {
                if (!L0(i10)) {
                    j02--;
                }
            } else if (L0(i10)) {
                j02++;
            }
        }
        return I0(i10, 1, j02) + ((long) u02);
    }

    /* access modifiers changed from: package-private */
    public int m0(long j10, int i10) {
        if (i10 > 28 || i10 < 1) {
            return l0(j10);
        }
        return 28;
    }

    /* access modifiers changed from: package-private */
    public int p0(int i10, int i11) {
        if (L0(i10)) {
            return f45762r0[i11 - 1];
        }
        return f45761q0[i11 - 1];
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0070 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0072 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0080 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0082 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0095 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0098 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00a6 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00a9 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int y0(long r13, int r15) {
        /*
            r12 = this;
            long r0 = r12.H0(r15)
            long r13 = r13 - r0
            r0 = 10
            long r13 = r13 >> r0
            int r14 = (int) r13
            boolean r13 = r12.L0(r15)
            r15 = 2
            r1 = 3
            r2 = 5
            r3 = 6
            r4 = 8
            r5 = 9
            r6 = 11
            r7 = 12
            r8 = 1
            r9 = 4
            r10 = 7
            r11 = 2615625(0x27e949, float:3.665271E-39)
            if (r13 == 0) goto L_0x005d
            r13 = 15356250(0xea515a, float:2.151869E-38)
            if (r14 >= r13) goto L_0x0040
            r13 = 7678125(0x7528ad, float:1.0759345E-38)
            if (r14 >= r13) goto L_0x0034
            if (r14 >= r11) goto L_0x002e
            goto L_0x0069
        L_0x002e:
            r13 = 5062500(0x4d3f64, float:7.094073E-39)
            if (r14 >= r13) goto L_0x0072
            goto L_0x0070
        L_0x0034:
            r13 = 10209375(0x9bc85f, float:1.4306382E-38)
            if (r14 >= r13) goto L_0x003a
            goto L_0x0079
        L_0x003a:
            r13 = 12825000(0xc3b1a8, float:1.7971653E-38)
            if (r14 >= r13) goto L_0x0082
            goto L_0x0080
        L_0x0040:
            r13 = 23118750(0x160c39e, float:4.128265E-38)
            if (r14 >= r13) goto L_0x0051
            r13 = 17971875(0x1123aa3, float:2.6858035E-38)
            if (r14 >= r13) goto L_0x004b
            goto L_0x008e
        L_0x004b:
            r13 = 20587500(0x13a23ec, float:3.4188577E-38)
            if (r14 >= r13) goto L_0x0098
            goto L_0x0095
        L_0x0051:
            r13 = 25734375(0x188ace7, float:5.020661E-38)
            if (r14 >= r13) goto L_0x0057
            goto L_0x00ab
        L_0x0057:
            r13 = 28265625(0x1af4c99, float:6.439476E-38)
            if (r14 >= r13) goto L_0x00a9
            goto L_0x00a6
        L_0x005d:
            r13 = 15271875(0xe907c3, float:2.1400455E-38)
            if (r14 >= r13) goto L_0x0084
            r13 = 7593750(0x73df16, float:1.064111E-38)
            if (r14 >= r13) goto L_0x0074
            if (r14 >= r11) goto L_0x006b
        L_0x0069:
            r0 = 1
            goto L_0x00ab
        L_0x006b:
            r13 = 4978125(0x4bf5cd, float:6.975839E-39)
            if (r14 >= r13) goto L_0x0072
        L_0x0070:
            r0 = 2
            goto L_0x00ab
        L_0x0072:
            r0 = 3
            goto L_0x00ab
        L_0x0074:
            r13 = 10125000(0x9a7ec8, float:1.4188147E-38)
            if (r14 >= r13) goto L_0x007b
        L_0x0079:
            r0 = 4
            goto L_0x00ab
        L_0x007b:
            r13 = 12740625(0xc26811, float:1.7853418E-38)
            if (r14 >= r13) goto L_0x0082
        L_0x0080:
            r0 = 5
            goto L_0x00ab
        L_0x0082:
            r0 = 6
            goto L_0x00ab
        L_0x0084:
            r13 = 23034375(0x15f7a07, float:4.1046182E-38)
            if (r14 >= r13) goto L_0x009b
            r13 = 17887500(0x110f10c, float:2.6621566E-38)
            if (r14 >= r13) goto L_0x0090
        L_0x008e:
            r0 = 7
            goto L_0x00ab
        L_0x0090:
            r13 = 20503125(0x138da55, float:3.3952108E-38)
            if (r14 >= r13) goto L_0x0098
        L_0x0095:
            r0 = 8
            goto L_0x00ab
        L_0x0098:
            r0 = 9
            goto L_0x00ab
        L_0x009b:
            r13 = 25650000(0x1876350, float:4.9733674E-38)
            if (r14 >= r13) goto L_0x00a1
            goto L_0x00ab
        L_0x00a1:
            r13 = 28181250(0x1ae0302, float:6.392182E-38)
            if (r14 >= r13) goto L_0x00a9
        L_0x00a6:
            r0 = 11
            goto L_0x00ab
        L_0x00a9:
            r0 = 12
        L_0x00ab:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: po.f.y0(long, int):int");
    }

    /* access modifiers changed from: package-private */
    public long z0(int i10, int i11) {
        if (L0(i10)) {
            return f45764t0[i11 - 1];
        }
        return f45763s0[i11 - 1];
    }
}
