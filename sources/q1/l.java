package q1;

import p1.d;
import p1.e;
import p1.i;
import q1.f;
import q1.p;

public class l extends p {

    /* renamed from: k  reason: collision with root package name */
    private static int[] f13819k = new int[2];

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f13820a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                q1.p$b[] r0 = q1.p.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f13820a = r0
                q1.p$b r1 = q1.p.b.START     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f13820a     // Catch:{ NoSuchFieldError -> 0x001d }
                q1.p$b r1 = q1.p.b.END     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f13820a     // Catch:{ NoSuchFieldError -> 0x0028 }
                q1.p$b r1 = q1.p.b.CENTER     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: q1.l.a.<clinit>():void");
        }
    }

    public l(e eVar) {
        super(eVar);
        this.f13854h.f13807e = f.a.LEFT;
        this.f13855i.f13807e = f.a.RIGHT;
        this.f13852f = 0;
    }

    private void q(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 == -1) {
            int i17 = (int) ((((float) i16) * f10) + 0.5f);
            int i18 = (int) ((((float) i15) / f10) + 0.5f);
            if (i17 <= i15) {
                iArr[0] = i17;
                iArr[1] = i16;
            } else if (i18 <= i16) {
                iArr[0] = i15;
                iArr[1] = i18;
            }
        } else if (i14 == 0) {
            iArr[0] = (int) ((((float) i16) * f10) + 0.5f);
            iArr[1] = i16;
        } else if (i14 == 1) {
            iArr[0] = i15;
            iArr[1] = (int) ((((float) i15) * f10) + 0.5f);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:104:0x02bc, code lost:
        if (r14 != 1) goto L_0x0324;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(q1.d r17) {
        /*
            r16 = this;
            r8 = r16
            int[] r0 = q1.l.a.f13820a
            q1.p$b r1 = r8.f13856j
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 2
            r2 = 3
            r9 = 1
            r10 = 0
            if (r0 == r9) goto L_0x0029
            if (r0 == r1) goto L_0x0023
            if (r0 == r2) goto L_0x0017
            goto L_0x002e
        L_0x0017:
            p1.e r0 = r8.f13848b
            p1.d r1 = r0.O
            p1.d r0 = r0.Q
            r3 = r17
            r8.n(r3, r1, r0, r10)
            return
        L_0x0023:
            r3 = r17
            r16.o(r17)
            goto L_0x002e
        L_0x0029:
            r3 = r17
            r16.p(r17)
        L_0x002e:
            q1.g r0 = r8.f13851e
            boolean r0 = r0.f13812j
            r11 = 1056964608(0x3f000000, float:0.5)
            if (r0 != 0) goto L_0x0324
            p1.e$b r0 = r8.f13850d
            p1.e$b r3 = p1.e.b.MATCH_CONSTRAINT
            if (r0 != r3) goto L_0x0324
            p1.e r0 = r8.f13848b
            int r3 = r0.f13438w
            if (r3 == r1) goto L_0x0306
            if (r3 == r2) goto L_0x0046
            goto L_0x0324
        L_0x0046:
            int r1 = r0.f13440x
            r3 = -1
            if (r1 == 0) goto L_0x008f
            if (r1 != r2) goto L_0x004e
            goto L_0x008f
        L_0x004e:
            int r0 = r0.w()
            if (r0 == r3) goto L_0x0077
            if (r0 == 0) goto L_0x0068
            if (r0 == r9) goto L_0x005a
            r0 = 0
            goto L_0x0088
        L_0x005a:
            p1.e r0 = r8.f13848b
            q1.n r1 = r0.f13404f
            q1.g r1 = r1.f13851e
            int r1 = r1.f13809g
            float r1 = (float) r1
            float r0 = r0.v()
            goto L_0x0084
        L_0x0068:
            p1.e r0 = r8.f13848b
            q1.n r1 = r0.f13404f
            q1.g r1 = r1.f13851e
            int r1 = r1.f13809g
            float r1 = (float) r1
            float r0 = r0.v()
            float r1 = r1 / r0
            goto L_0x0086
        L_0x0077:
            p1.e r0 = r8.f13848b
            q1.n r1 = r0.f13404f
            q1.g r1 = r1.f13851e
            int r1 = r1.f13809g
            float r1 = (float) r1
            float r0 = r0.v()
        L_0x0084:
            float r1 = r1 * r0
        L_0x0086:
            float r1 = r1 + r11
            int r0 = (int) r1
        L_0x0088:
            q1.g r1 = r8.f13851e
            r1.d(r0)
            goto L_0x0324
        L_0x008f:
            q1.n r1 = r0.f13404f
            q1.f r12 = r1.f13854h
            q1.f r13 = r1.f13855i
            p1.d r1 = r0.O
            p1.d r1 = r1.f13389f
            if (r1 == 0) goto L_0x009d
            r1 = 1
            goto L_0x009e
        L_0x009d:
            r1 = 0
        L_0x009e:
            p1.d r2 = r0.P
            p1.d r2 = r2.f13389f
            if (r2 == 0) goto L_0x00a6
            r2 = 1
            goto L_0x00a7
        L_0x00a6:
            r2 = 0
        L_0x00a7:
            p1.d r4 = r0.Q
            p1.d r4 = r4.f13389f
            if (r4 == 0) goto L_0x00af
            r4 = 1
            goto L_0x00b0
        L_0x00af:
            r4 = 0
        L_0x00b0:
            p1.d r5 = r0.R
            p1.d r5 = r5.f13389f
            if (r5 == 0) goto L_0x00b8
            r5 = 1
            goto L_0x00b9
        L_0x00b8:
            r5 = 0
        L_0x00b9:
            int r14 = r0.w()
            if (r1 == 0) goto L_0x0200
            if (r2 == 0) goto L_0x0200
            if (r4 == 0) goto L_0x0200
            if (r5 == 0) goto L_0x0200
            p1.e r0 = r8.f13848b
            float r15 = r0.v()
            boolean r0 = r12.f13812j
            if (r0 == 0) goto L_0x012e
            boolean r0 = r13.f13812j
            if (r0 == 0) goto L_0x012e
            q1.f r0 = r8.f13854h
            boolean r1 = r0.f13805c
            if (r1 == 0) goto L_0x012d
            q1.f r1 = r8.f13855i
            boolean r1 = r1.f13805c
            if (r1 != 0) goto L_0x00e0
            goto L_0x012d
        L_0x00e0:
            java.util.List<q1.f> r0 = r0.f13814l
            java.lang.Object r0 = r0.get(r10)
            q1.f r0 = (q1.f) r0
            int r0 = r0.f13809g
            q1.f r1 = r8.f13854h
            int r1 = r1.f13808f
            int r2 = r0 + r1
            q1.f r0 = r8.f13855i
            java.util.List<q1.f> r0 = r0.f13814l
            java.lang.Object r0 = r0.get(r10)
            q1.f r0 = (q1.f) r0
            int r0 = r0.f13809g
            q1.f r1 = r8.f13855i
            int r1 = r1.f13808f
            int r3 = r0 - r1
            int r0 = r12.f13809g
            int r1 = r12.f13808f
            int r4 = r0 + r1
            int r0 = r13.f13809g
            int r1 = r13.f13808f
            int r5 = r0 - r1
            int[] r1 = f13819k
            r0 = r16
            r6 = r15
            r7 = r14
            r0.q(r1, r2, r3, r4, r5, r6, r7)
            q1.g r0 = r8.f13851e
            int[] r1 = f13819k
            r1 = r1[r10]
            r0.d(r1)
            p1.e r0 = r8.f13848b
            q1.n r0 = r0.f13404f
            q1.g r0 = r0.f13851e
            int[] r1 = f13819k
            r1 = r1[r9]
            r0.d(r1)
        L_0x012d:
            return
        L_0x012e:
            q1.f r0 = r8.f13854h
            boolean r1 = r0.f13812j
            if (r1 == 0) goto L_0x018b
            q1.f r1 = r8.f13855i
            boolean r2 = r1.f13812j
            if (r2 == 0) goto L_0x018b
            boolean r2 = r12.f13805c
            if (r2 == 0) goto L_0x018a
            boolean r2 = r13.f13805c
            if (r2 != 0) goto L_0x0143
            goto L_0x018a
        L_0x0143:
            int r2 = r0.f13809g
            int r0 = r0.f13808f
            int r2 = r2 + r0
            int r0 = r1.f13809g
            int r1 = r1.f13808f
            int r3 = r0 - r1
            java.util.List<q1.f> r0 = r12.f13814l
            java.lang.Object r0 = r0.get(r10)
            q1.f r0 = (q1.f) r0
            int r0 = r0.f13809g
            int r1 = r12.f13808f
            int r4 = r0 + r1
            java.util.List<q1.f> r0 = r13.f13814l
            java.lang.Object r0 = r0.get(r10)
            q1.f r0 = (q1.f) r0
            int r0 = r0.f13809g
            int r1 = r13.f13808f
            int r5 = r0 - r1
            int[] r1 = f13819k
            r0 = r16
            r6 = r15
            r7 = r14
            r0.q(r1, r2, r3, r4, r5, r6, r7)
            q1.g r0 = r8.f13851e
            int[] r1 = f13819k
            r1 = r1[r10]
            r0.d(r1)
            p1.e r0 = r8.f13848b
            q1.n r0 = r0.f13404f
            q1.g r0 = r0.f13851e
            int[] r1 = f13819k
            r1 = r1[r9]
            r0.d(r1)
            goto L_0x018b
        L_0x018a:
            return
        L_0x018b:
            q1.f r0 = r8.f13854h
            boolean r1 = r0.f13805c
            if (r1 == 0) goto L_0x01ff
            q1.f r1 = r8.f13855i
            boolean r1 = r1.f13805c
            if (r1 == 0) goto L_0x01ff
            boolean r1 = r12.f13805c
            if (r1 == 0) goto L_0x01ff
            boolean r1 = r13.f13805c
            if (r1 != 0) goto L_0x01a0
            goto L_0x01ff
        L_0x01a0:
            java.util.List<q1.f> r0 = r0.f13814l
            java.lang.Object r0 = r0.get(r10)
            q1.f r0 = (q1.f) r0
            int r0 = r0.f13809g
            q1.f r1 = r8.f13854h
            int r1 = r1.f13808f
            int r2 = r0 + r1
            q1.f r0 = r8.f13855i
            java.util.List<q1.f> r0 = r0.f13814l
            java.lang.Object r0 = r0.get(r10)
            q1.f r0 = (q1.f) r0
            int r0 = r0.f13809g
            q1.f r1 = r8.f13855i
            int r1 = r1.f13808f
            int r3 = r0 - r1
            java.util.List<q1.f> r0 = r12.f13814l
            java.lang.Object r0 = r0.get(r10)
            q1.f r0 = (q1.f) r0
            int r0 = r0.f13809g
            int r1 = r12.f13808f
            int r4 = r0 + r1
            java.util.List<q1.f> r0 = r13.f13814l
            java.lang.Object r0 = r0.get(r10)
            q1.f r0 = (q1.f) r0
            int r0 = r0.f13809g
            int r1 = r13.f13808f
            int r5 = r0 - r1
            int[] r1 = f13819k
            r0 = r16
            r6 = r15
            r7 = r14
            r0.q(r1, r2, r3, r4, r5, r6, r7)
            q1.g r0 = r8.f13851e
            int[] r1 = f13819k
            r1 = r1[r10]
            r0.d(r1)
            p1.e r0 = r8.f13848b
            q1.n r0 = r0.f13404f
            q1.g r0 = r0.f13851e
            int[] r1 = f13819k
            r1 = r1[r9]
            r0.d(r1)
            goto L_0x0324
        L_0x01ff:
            return
        L_0x0200:
            if (r1 == 0) goto L_0x028b
            if (r4 == 0) goto L_0x028b
            q1.f r0 = r8.f13854h
            boolean r0 = r0.f13805c
            if (r0 == 0) goto L_0x028a
            q1.f r0 = r8.f13855i
            boolean r0 = r0.f13805c
            if (r0 != 0) goto L_0x0212
            goto L_0x028a
        L_0x0212:
            p1.e r0 = r8.f13848b
            float r0 = r0.v()
            q1.f r1 = r8.f13854h
            java.util.List<q1.f> r1 = r1.f13814l
            java.lang.Object r1 = r1.get(r10)
            q1.f r1 = (q1.f) r1
            int r1 = r1.f13809g
            q1.f r2 = r8.f13854h
            int r2 = r2.f13808f
            int r1 = r1 + r2
            q1.f r2 = r8.f13855i
            java.util.List<q1.f> r2 = r2.f13814l
            java.lang.Object r2 = r2.get(r10)
            q1.f r2 = (q1.f) r2
            int r2 = r2.f13809g
            q1.f r4 = r8.f13855i
            int r4 = r4.f13808f
            int r2 = r2 - r4
            if (r14 == r3) goto L_0x0266
            if (r14 == 0) goto L_0x0266
            if (r14 == r9) goto L_0x0242
            goto L_0x0324
        L_0x0242:
            int r2 = r2 - r1
            int r1 = r8.g(r2, r10)
            float r2 = (float) r1
            float r2 = r2 / r0
            float r2 = r2 + r11
            int r2 = (int) r2
            int r3 = r8.g(r2, r9)
            if (r2 == r3) goto L_0x0256
            float r1 = (float) r3
            float r1 = r1 * r0
            float r1 = r1 + r11
            int r1 = (int) r1
        L_0x0256:
            q1.g r0 = r8.f13851e
            r0.d(r1)
            p1.e r0 = r8.f13848b
            q1.n r0 = r0.f13404f
            q1.g r0 = r0.f13851e
            r0.d(r3)
            goto L_0x0324
        L_0x0266:
            int r2 = r2 - r1
            int r1 = r8.g(r2, r10)
            float r2 = (float) r1
            float r2 = r2 * r0
            float r2 = r2 + r11
            int r2 = (int) r2
            int r3 = r8.g(r2, r9)
            if (r2 == r3) goto L_0x027a
            float r1 = (float) r3
            float r1 = r1 / r0
            float r1 = r1 + r11
            int r1 = (int) r1
        L_0x027a:
            q1.g r0 = r8.f13851e
            r0.d(r1)
            p1.e r0 = r8.f13848b
            q1.n r0 = r0.f13404f
            q1.g r0 = r0.f13851e
            r0.d(r3)
            goto L_0x0324
        L_0x028a:
            return
        L_0x028b:
            if (r2 == 0) goto L_0x0324
            if (r5 == 0) goto L_0x0324
            boolean r0 = r12.f13805c
            if (r0 == 0) goto L_0x0305
            boolean r0 = r13.f13805c
            if (r0 != 0) goto L_0x0298
            goto L_0x0305
        L_0x0298:
            p1.e r0 = r8.f13848b
            float r0 = r0.v()
            java.util.List<q1.f> r1 = r12.f13814l
            java.lang.Object r1 = r1.get(r10)
            q1.f r1 = (q1.f) r1
            int r1 = r1.f13809g
            int r2 = r12.f13808f
            int r1 = r1 + r2
            java.util.List<q1.f> r2 = r13.f13814l
            java.lang.Object r2 = r2.get(r10)
            q1.f r2 = (q1.f) r2
            int r2 = r2.f13809g
            int r4 = r13.f13808f
            int r2 = r2 - r4
            if (r14 == r3) goto L_0x02e2
            if (r14 == 0) goto L_0x02bf
            if (r14 == r9) goto L_0x02e2
            goto L_0x0324
        L_0x02bf:
            int r2 = r2 - r1
            int r1 = r8.g(r2, r9)
            float r2 = (float) r1
            float r2 = r2 * r0
            float r2 = r2 + r11
            int r2 = (int) r2
            int r3 = r8.g(r2, r10)
            if (r2 == r3) goto L_0x02d3
            float r1 = (float) r3
            float r1 = r1 / r0
            float r1 = r1 + r11
            int r1 = (int) r1
        L_0x02d3:
            q1.g r0 = r8.f13851e
            r0.d(r3)
            p1.e r0 = r8.f13848b
            q1.n r0 = r0.f13404f
            q1.g r0 = r0.f13851e
            r0.d(r1)
            goto L_0x0324
        L_0x02e2:
            int r2 = r2 - r1
            int r1 = r8.g(r2, r9)
            float r2 = (float) r1
            float r2 = r2 / r0
            float r2 = r2 + r11
            int r2 = (int) r2
            int r3 = r8.g(r2, r10)
            if (r2 == r3) goto L_0x02f6
            float r1 = (float) r3
            float r1 = r1 * r0
            float r1 = r1 + r11
            int r1 = (int) r1
        L_0x02f6:
            q1.g r0 = r8.f13851e
            r0.d(r3)
            p1.e r0 = r8.f13848b
            q1.n r0 = r0.f13404f
            q1.g r0 = r0.f13851e
            r0.d(r1)
            goto L_0x0324
        L_0x0305:
            return
        L_0x0306:
            p1.e r0 = r0.K()
            if (r0 == 0) goto L_0x0324
            q1.l r0 = r0.f13402e
            q1.g r0 = r0.f13851e
            boolean r1 = r0.f13812j
            if (r1 == 0) goto L_0x0324
            p1.e r1 = r8.f13848b
            float r1 = r1.B
            int r0 = r0.f13809g
            float r0 = (float) r0
            float r0 = r0 * r1
            float r0 = r0 + r11
            int r0 = (int) r0
            q1.g r1 = r8.f13851e
            r1.d(r0)
        L_0x0324:
            q1.f r0 = r8.f13854h
            boolean r1 = r0.f13805c
            if (r1 == 0) goto L_0x0446
            q1.f r1 = r8.f13855i
            boolean r2 = r1.f13805c
            if (r2 != 0) goto L_0x0332
            goto L_0x0446
        L_0x0332:
            boolean r0 = r0.f13812j
            if (r0 == 0) goto L_0x0341
            boolean r0 = r1.f13812j
            if (r0 == 0) goto L_0x0341
            q1.g r0 = r8.f13851e
            boolean r0 = r0.f13812j
            if (r0 == 0) goto L_0x0341
            return
        L_0x0341:
            q1.g r0 = r8.f13851e
            boolean r0 = r0.f13812j
            if (r0 != 0) goto L_0x038b
            p1.e$b r0 = r8.f13850d
            p1.e$b r1 = p1.e.b.MATCH_CONSTRAINT
            if (r0 != r1) goto L_0x038b
            p1.e r0 = r8.f13848b
            int r1 = r0.f13438w
            if (r1 != 0) goto L_0x038b
            boolean r0 = r0.i0()
            if (r0 != 0) goto L_0x038b
            q1.f r0 = r8.f13854h
            java.util.List<q1.f> r0 = r0.f13814l
            java.lang.Object r0 = r0.get(r10)
            q1.f r0 = (q1.f) r0
            q1.f r1 = r8.f13855i
            java.util.List<q1.f> r1 = r1.f13814l
            java.lang.Object r1 = r1.get(r10)
            q1.f r1 = (q1.f) r1
            int r0 = r0.f13809g
            q1.f r2 = r8.f13854h
            int r3 = r2.f13808f
            int r0 = r0 + r3
            int r1 = r1.f13809g
            q1.f r3 = r8.f13855i
            int r3 = r3.f13808f
            int r1 = r1 + r3
            int r3 = r1 - r0
            r2.d(r0)
            q1.f r0 = r8.f13855i
            r0.d(r1)
            q1.g r0 = r8.f13851e
            r0.d(r3)
            return
        L_0x038b:
            q1.g r0 = r8.f13851e
            boolean r0 = r0.f13812j
            if (r0 != 0) goto L_0x03ef
            p1.e$b r0 = r8.f13850d
            p1.e$b r1 = p1.e.b.MATCH_CONSTRAINT
            if (r0 != r1) goto L_0x03ef
            int r0 = r8.f13847a
            if (r0 != r9) goto L_0x03ef
            q1.f r0 = r8.f13854h
            java.util.List<q1.f> r0 = r0.f13814l
            int r0 = r0.size()
            if (r0 <= 0) goto L_0x03ef
            q1.f r0 = r8.f13855i
            java.util.List<q1.f> r0 = r0.f13814l
            int r0 = r0.size()
            if (r0 <= 0) goto L_0x03ef
            q1.f r0 = r8.f13854h
            java.util.List<q1.f> r0 = r0.f13814l
            java.lang.Object r0 = r0.get(r10)
            q1.f r0 = (q1.f) r0
            q1.f r1 = r8.f13855i
            java.util.List<q1.f> r1 = r1.f13814l
            java.lang.Object r1 = r1.get(r10)
            q1.f r1 = (q1.f) r1
            int r0 = r0.f13809g
            q1.f r2 = r8.f13854h
            int r2 = r2.f13808f
            int r0 = r0 + r2
            int r1 = r1.f13809g
            q1.f r2 = r8.f13855i
            int r2 = r2.f13808f
            int r1 = r1 + r2
            int r1 = r1 - r0
            q1.g r0 = r8.f13851e
            int r0 = r0.f13815m
            int r0 = java.lang.Math.min(r1, r0)
            p1.e r1 = r8.f13848b
            int r2 = r1.A
            int r1 = r1.f13444z
            int r0 = java.lang.Math.max(r1, r0)
            if (r2 <= 0) goto L_0x03ea
            int r0 = java.lang.Math.min(r2, r0)
        L_0x03ea:
            q1.g r1 = r8.f13851e
            r1.d(r0)
        L_0x03ef:
            q1.g r0 = r8.f13851e
            boolean r0 = r0.f13812j
            if (r0 != 0) goto L_0x03f6
            return
        L_0x03f6:
            q1.f r0 = r8.f13854h
            java.util.List<q1.f> r0 = r0.f13814l
            java.lang.Object r0 = r0.get(r10)
            q1.f r0 = (q1.f) r0
            q1.f r1 = r8.f13855i
            java.util.List<q1.f> r1 = r1.f13814l
            java.lang.Object r1 = r1.get(r10)
            q1.f r1 = (q1.f) r1
            int r2 = r0.f13809g
            q1.f r3 = r8.f13854h
            int r3 = r3.f13808f
            int r2 = r2 + r3
            int r3 = r1.f13809g
            q1.f r4 = r8.f13855i
            int r4 = r4.f13808f
            int r3 = r3 + r4
            p1.e r4 = r8.f13848b
            float r4 = r4.y()
            if (r0 != r1) goto L_0x0426
            int r2 = r0.f13809g
            int r3 = r1.f13809g
            r4 = 1056964608(0x3f000000, float:0.5)
        L_0x0426:
            int r3 = r3 - r2
            q1.g r0 = r8.f13851e
            int r0 = r0.f13809g
            int r3 = r3 - r0
            q1.f r0 = r8.f13854h
            float r1 = (float) r2
            float r1 = r1 + r11
            float r2 = (float) r3
            float r2 = r2 * r4
            float r1 = r1 + r2
            int r1 = (int) r1
            r0.d(r1)
            q1.f r0 = r8.f13855i
            q1.f r1 = r8.f13854h
            int r1 = r1.f13809g
            q1.g r2 = r8.f13851e
            int r2 = r2.f13809g
            int r1 = r1 + r2
            r0.d(r1)
        L_0x0446:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q1.l.a(q1.d):void");
    }

    /* access modifiers changed from: package-private */
    public void d() {
        e K;
        e K2;
        e eVar = this.f13848b;
        if (eVar.f13394a) {
            this.f13851e.d(eVar.W());
        }
        if (!this.f13851e.f13812j) {
            e.b A = this.f13848b.A();
            this.f13850d = A;
            if (A != e.b.MATCH_CONSTRAINT) {
                e.b bVar = e.b.MATCH_PARENT;
                if (A == bVar && (K2 = this.f13848b.K()) != null && (K2.A() == e.b.FIXED || K2.A() == bVar)) {
                    int W = (K2.W() - this.f13848b.O.f()) - this.f13848b.Q.f();
                    b(this.f13854h, K2.f13402e.f13854h, this.f13848b.O.f());
                    b(this.f13855i, K2.f13402e.f13855i, -this.f13848b.Q.f());
                    this.f13851e.d(W);
                    return;
                } else if (this.f13850d == e.b.FIXED) {
                    this.f13851e.d(this.f13848b.W());
                }
            }
        } else {
            e.b bVar2 = this.f13850d;
            e.b bVar3 = e.b.MATCH_PARENT;
            if (bVar2 == bVar3 && (K = this.f13848b.K()) != null && (K.A() == e.b.FIXED || K.A() == bVar3)) {
                b(this.f13854h, K.f13402e.f13854h, this.f13848b.O.f());
                b(this.f13855i, K.f13402e.f13855i, -this.f13848b.Q.f());
                return;
            }
        }
        g gVar = this.f13851e;
        if (gVar.f13812j) {
            e eVar2 = this.f13848b;
            if (eVar2.f13394a) {
                d[] dVarArr = eVar2.W;
                d dVar = dVarArr[0];
                d dVar2 = dVar.f13389f;
                if (dVar2 == null || dVarArr[1].f13389f == null) {
                    if (dVar2 != null) {
                        f h10 = h(dVar);
                        if (h10 != null) {
                            b(this.f13854h, h10, this.f13848b.W[0].f());
                            b(this.f13855i, this.f13854h, this.f13851e.f13809g);
                            return;
                        }
                        return;
                    }
                    d dVar3 = dVarArr[1];
                    if (dVar3.f13389f != null) {
                        f h11 = h(dVar3);
                        if (h11 != null) {
                            b(this.f13855i, h11, -this.f13848b.W[1].f());
                            b(this.f13854h, this.f13855i, -this.f13851e.f13809g);
                            return;
                        }
                        return;
                    } else if (!(eVar2 instanceof i) && eVar2.K() != null && this.f13848b.o(d.b.CENTER).f13389f == null) {
                        b(this.f13854h, this.f13848b.K().f13402e.f13854h, this.f13848b.X());
                        b(this.f13855i, this.f13854h, this.f13851e.f13809g);
                        return;
                    } else {
                        return;
                    }
                } else if (eVar2.i0()) {
                    this.f13854h.f13808f = this.f13848b.W[0].f();
                    this.f13855i.f13808f = -this.f13848b.W[1].f();
                    return;
                } else {
                    f h12 = h(this.f13848b.W[0]);
                    if (h12 != null) {
                        b(this.f13854h, h12, this.f13848b.W[0].f());
                    }
                    f h13 = h(this.f13848b.W[1]);
                    if (h13 != null) {
                        b(this.f13855i, h13, -this.f13848b.W[1].f());
                    }
                    this.f13854h.f13804b = true;
                    this.f13855i.f13804b = true;
                    return;
                }
            }
        }
        if (this.f13850d == e.b.MATCH_CONSTRAINT) {
            e eVar3 = this.f13848b;
            int i10 = eVar3.f13438w;
            if (i10 == 2) {
                e K3 = eVar3.K();
                if (K3 != null) {
                    g gVar2 = K3.f13404f.f13851e;
                    this.f13851e.f13814l.add(gVar2);
                    gVar2.f13813k.add(this.f13851e);
                    g gVar3 = this.f13851e;
                    gVar3.f13804b = true;
                    gVar3.f13813k.add(this.f13854h);
                    this.f13851e.f13813k.add(this.f13855i);
                }
            } else if (i10 == 3) {
                if (eVar3.f13440x == 3) {
                    this.f13854h.f13803a = this;
                    this.f13855i.f13803a = this;
                    n nVar = eVar3.f13404f;
                    nVar.f13854h.f13803a = this;
                    nVar.f13855i.f13803a = this;
                    gVar.f13803a = this;
                    if (eVar3.k0()) {
                        this.f13851e.f13814l.add(this.f13848b.f13404f.f13851e);
                        this.f13848b.f13404f.f13851e.f13813k.add(this.f13851e);
                        n nVar2 = this.f13848b.f13404f;
                        nVar2.f13851e.f13803a = this;
                        this.f13851e.f13814l.add(nVar2.f13854h);
                        this.f13851e.f13814l.add(this.f13848b.f13404f.f13855i);
                        this.f13848b.f13404f.f13854h.f13813k.add(this.f13851e);
                        this.f13848b.f13404f.f13855i.f13813k.add(this.f13851e);
                    } else if (this.f13848b.i0()) {
                        this.f13848b.f13404f.f13851e.f13814l.add(this.f13851e);
                        this.f13851e.f13813k.add(this.f13848b.f13404f.f13851e);
                    } else {
                        this.f13848b.f13404f.f13851e.f13814l.add(this.f13851e);
                    }
                } else {
                    g gVar4 = eVar3.f13404f.f13851e;
                    gVar.f13814l.add(gVar4);
                    gVar4.f13813k.add(this.f13851e);
                    this.f13848b.f13404f.f13854h.f13813k.add(this.f13851e);
                    this.f13848b.f13404f.f13855i.f13813k.add(this.f13851e);
                    g gVar5 = this.f13851e;
                    gVar5.f13804b = true;
                    gVar5.f13813k.add(this.f13854h);
                    this.f13851e.f13813k.add(this.f13855i);
                    this.f13854h.f13814l.add(this.f13851e);
                    this.f13855i.f13814l.add(this.f13851e);
                }
            }
        }
        e eVar4 = this.f13848b;
        d[] dVarArr2 = eVar4.W;
        d dVar4 = dVarArr2[0];
        d dVar5 = dVar4.f13389f;
        if (dVar5 == null || dVarArr2[1].f13389f == null) {
            if (dVar5 != null) {
                f h14 = h(dVar4);
                if (h14 != null) {
                    b(this.f13854h, h14, this.f13848b.W[0].f());
                    c(this.f13855i, this.f13854h, 1, this.f13851e);
                    return;
                }
                return;
            }
            d dVar6 = dVarArr2[1];
            if (dVar6.f13389f != null) {
                f h15 = h(dVar6);
                if (h15 != null) {
                    b(this.f13855i, h15, -this.f13848b.W[1].f());
                    c(this.f13854h, this.f13855i, -1, this.f13851e);
                }
            } else if (!(eVar4 instanceof i) && eVar4.K() != null) {
                b(this.f13854h, this.f13848b.K().f13402e.f13854h, this.f13848b.X());
                c(this.f13855i, this.f13854h, 1, this.f13851e);
            }
        } else if (eVar4.i0()) {
            this.f13854h.f13808f = this.f13848b.W[0].f();
            this.f13855i.f13808f = -this.f13848b.W[1].f();
        } else {
            f h16 = h(this.f13848b.W[0]);
            f h17 = h(this.f13848b.W[1]);
            if (h16 != null) {
                h16.b(this);
            }
            if (h17 != null) {
                h17.b(this);
            }
            this.f13856j = p.b.CENTER;
        }
    }

    public void e() {
        f fVar = this.f13854h;
        if (fVar.f13812j) {
            this.f13848b.m1(fVar.f13809g);
        }
    }

    /* access modifiers changed from: package-private */
    public void f() {
        this.f13849c = null;
        this.f13854h.c();
        this.f13855i.c();
        this.f13851e.c();
        this.f13853g = false;
    }

    /* access modifiers changed from: package-private */
    public boolean m() {
        if (this.f13850d != e.b.MATCH_CONSTRAINT || this.f13848b.f13438w == 0) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public void r() {
        this.f13853g = false;
        this.f13854h.c();
        this.f13854h.f13812j = false;
        this.f13855i.c();
        this.f13855i.f13812j = false;
        this.f13851e.f13812j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f13848b.t();
    }
}
