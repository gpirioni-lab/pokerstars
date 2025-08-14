package v4;

import w4.c;

class l0 {

    /* renamed from: a  reason: collision with root package name */
    private static final c.a f15859a = c.a.a("nm", p9.c.f27618a, "w", "o", "lc", "lj", "ml", "hd", "d");

    /* renamed from: b  reason: collision with root package name */
    private static final c.a f15860b = c.a.a("n", "v");

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static s4.r a(w4.c r18, l4.k r19) throws java.io.IOException {
        /*
            r0 = r18
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r1 = 0
            r4 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
        L_0x0012:
            boolean r13 = r18.hasNext()
            if (r13 == 0) goto L_0x00fe
            w4.c$a r13 = f15859a
            int r13 = r0.D(r13)
            r14 = 1
            switch(r13) {
                case 0: goto L_0x00f6;
                case 1: goto L_0x00ee;
                case 2: goto L_0x00e6;
                case 3: goto L_0x00de;
                case 4: goto L_0x00cf;
                case 5: goto L_0x00c0;
                case 6: goto L_0x00b7;
                case 7: goto L_0x00af;
                case 8: goto L_0x0028;
                default: goto L_0x0022;
            }
        L_0x0022:
            r2 = r19
            r18.skipValue()
            goto L_0x0012
        L_0x0028:
            r18.b()
        L_0x002b:
            boolean r13 = r18.hasNext()
            if (r13 == 0) goto L_0x0099
            r18.d()
            r13 = 0
            r15 = 0
        L_0x0036:
            boolean r16 = r18.hasNext()
            if (r16 == 0) goto L_0x0057
            w4.c$a r2 = f15860b
            int r2 = r0.D(r2)
            if (r2 == 0) goto L_0x0052
            if (r2 == r14) goto L_0x004d
            r18.E()
            r18.skipValue()
            goto L_0x0036
        L_0x004d:
            r4.b r15 = v4.d.e(r18, r19)
            goto L_0x0036
        L_0x0052:
            java.lang.String r13 = r18.nextString()
            goto L_0x0036
        L_0x0057:
            r18.m()
            r13.hashCode()
            int r17 = r13.hashCode()
            switch(r17) {
                case 100: goto L_0x007c;
                case 103: goto L_0x0071;
                case 111: goto L_0x0066;
                default: goto L_0x0064;
            }
        L_0x0064:
            r2 = -1
            goto L_0x0086
        L_0x0066:
            java.lang.String r2 = "o"
            boolean r2 = r13.equals(r2)
            if (r2 != 0) goto L_0x006f
            goto L_0x0064
        L_0x006f:
            r2 = 2
            goto L_0x0086
        L_0x0071:
            java.lang.String r2 = "g"
            boolean r2 = r13.equals(r2)
            if (r2 != 0) goto L_0x007a
            goto L_0x0064
        L_0x007a:
            r2 = 1
            goto L_0x0086
        L_0x007c:
            java.lang.String r2 = "d"
            boolean r2 = r13.equals(r2)
            if (r2 != 0) goto L_0x0085
            goto L_0x0064
        L_0x0085:
            r2 = 0
        L_0x0086:
            switch(r2) {
                case 0: goto L_0x0090;
                case 1: goto L_0x0090;
                case 2: goto L_0x008c;
                default: goto L_0x0089;
            }
        L_0x0089:
            r2 = r19
            goto L_0x002b
        L_0x008c:
            r2 = r19
            r5 = r15
            goto L_0x002b
        L_0x0090:
            r2 = r19
            r2.u(r14)
            r3.add(r15)
            goto L_0x002b
        L_0x0099:
            r2 = r19
            r18.g()
            int r13 = r3.size()
            if (r13 != r14) goto L_0x0012
            java.lang.Object r13 = r3.get(r1)
            r4.b r13 = (r4.b) r13
            r3.add(r13)
            goto L_0x0012
        L_0x00af:
            r2 = r19
            boolean r10 = r18.nextBoolean()
            goto L_0x0012
        L_0x00b7:
            r2 = r19
            double r13 = r18.nextDouble()
            float r9 = (float) r13
            goto L_0x0012
        L_0x00c0:
            r2 = r19
            s4.r$c[] r12 = s4.r.c.values()
            int r13 = r18.nextInt()
            int r13 = r13 - r14
            r12 = r12[r13]
            goto L_0x0012
        L_0x00cf:
            r2 = r19
            s4.r$b[] r11 = s4.r.b.values()
            int r13 = r18.nextInt()
            int r13 = r13 - r14
            r11 = r11[r13]
            goto L_0x0012
        L_0x00de:
            r2 = r19
            r4.d r8 = v4.d.h(r18, r19)
            goto L_0x0012
        L_0x00e6:
            r2 = r19
            r4.b r7 = v4.d.e(r18, r19)
            goto L_0x0012
        L_0x00ee:
            r2 = r19
            r4.a r6 = v4.d.c(r18, r19)
            goto L_0x0012
        L_0x00f6:
            r2 = r19
            java.lang.String r4 = r18.nextString()
            goto L_0x0012
        L_0x00fe:
            if (r8 != 0) goto L_0x0115
            r4.d r0 = new r4.d
            y4.a r1 = new y4.a
            r2 = 100
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.<init>(r2)
            java.util.List r1 = java.util.Collections.singletonList(r1)
            r0.<init>(r1)
            r8 = r0
        L_0x0115:
            if (r11 != 0) goto L_0x011a
            s4.r$b r0 = s4.r.b.BUTT
            r11 = r0
        L_0x011a:
            if (r12 != 0) goto L_0x011f
            s4.r$c r0 = s4.r.c.MITER
            r12 = r0
        L_0x011f:
            s4.r r13 = new s4.r
            r0 = r13
            r1 = r4
            r2 = r5
            r4 = r6
            r5 = r8
            r6 = r7
            r7 = r11
            r8 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: v4.l0.a(w4.c, l4.k):s4.r");
    }
}
