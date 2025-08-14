package q1;

import java.util.ArrayList;
import p1.d;
import p1.e;
import p1.h;
import p1.j;

public class i {
    public static o a(e eVar, int i10, ArrayList<o> arrayList, o oVar) {
        int i11;
        int s12;
        if (i10 == 0) {
            i11 = eVar.I0;
        } else {
            i11 = eVar.J0;
        }
        int i12 = 0;
        if (i11 != -1 && (oVar == null || i11 != oVar.f13834b)) {
            int i13 = 0;
            while (true) {
                if (i13 >= arrayList.size()) {
                    break;
                }
                o oVar2 = arrayList.get(i13);
                if (oVar2.c() == i11) {
                    if (oVar != null) {
                        oVar.g(i10, oVar2);
                        arrayList.remove(oVar);
                    }
                    oVar = oVar2;
                } else {
                    i13++;
                }
            }
        } else if (i11 != -1) {
            return oVar;
        }
        if (oVar == null) {
            if ((eVar instanceof j) && (s12 = ((j) eVar).s1(i10)) != -1) {
                int i14 = 0;
                while (true) {
                    if (i14 >= arrayList.size()) {
                        break;
                    }
                    o oVar3 = arrayList.get(i14);
                    if (oVar3.c() == s12) {
                        oVar = oVar3;
                        break;
                    }
                    i14++;
                }
            }
            if (oVar == null) {
                oVar = new o(i10);
            }
            arrayList.add(oVar);
        }
        if (oVar.a(eVar)) {
            if (eVar instanceof h) {
                h hVar = (h) eVar;
                d r12 = hVar.r1();
                if (hVar.s1() == 0) {
                    i12 = 1;
                }
                r12.c(i12, arrayList, oVar);
            }
            if (i10 == 0) {
                eVar.I0 = oVar.c();
                eVar.O.c(i10, arrayList, oVar);
                eVar.Q.c(i10, arrayList, oVar);
            } else {
                eVar.J0 = oVar.c();
                eVar.P.c(i10, arrayList, oVar);
                eVar.S.c(i10, arrayList, oVar);
                eVar.R.c(i10, arrayList, oVar);
            }
            eVar.V.c(i10, arrayList, oVar);
        }
        return oVar;
    }

    private static o b(ArrayList<o> arrayList, int i10) {
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            o oVar = arrayList.get(i11);
            if (i10 == oVar.f13834b) {
                return oVar;
            }
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:175:0x0354  */
    /* JADX WARNING: Removed duplicated region for block: B:186:0x0390  */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x0395 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean c(p1.f r16, q1.b.C0191b r17) {
        /*
            r0 = r16
            java.util.ArrayList r1 = r16.r1()
            int r2 = r1.size()
            r3 = 0
            r4 = 0
        L_0x000c:
            if (r4 >= r2) goto L_0x0033
            java.lang.Object r5 = r1.get(r4)
            p1.e r5 = (p1.e) r5
            p1.e$b r6 = r16.A()
            p1.e$b r7 = r16.T()
            p1.e$b r8 = r5.A()
            p1.e$b r9 = r5.T()
            boolean r6 = d(r6, r7, r8, r9)
            if (r6 != 0) goto L_0x002b
            return r3
        L_0x002b:
            boolean r5 = r5 instanceof p1.g
            if (r5 == 0) goto L_0x0030
            return r3
        L_0x0030:
            int r4 = r4 + 1
            goto L_0x000c
        L_0x0033:
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
        L_0x003a:
            if (r5 >= r2) goto L_0x0116
            java.lang.Object r13 = r1.get(r5)
            p1.e r13 = (p1.e) r13
            p1.e$b r14 = r16.A()
            p1.e$b r15 = r16.T()
            p1.e$b r4 = r13.A()
            p1.e$b r12 = r13.T()
            boolean r4 = d(r14, r15, r4, r12)
            if (r4 != 0) goto L_0x0062
            q1.b$a r4 = r0.f13463p1
            int r12 = q1.b.a.f13779k
            r14 = r17
            p1.f.T1(r3, r13, r14, r4, r12)
            goto L_0x0064
        L_0x0062:
            r14 = r17
        L_0x0064:
            boolean r4 = r13 instanceof p1.h
            if (r4 == 0) goto L_0x008d
            r12 = r13
            p1.h r12 = (p1.h) r12
            int r15 = r12.s1()
            if (r15 != 0) goto L_0x007b
            if (r8 != 0) goto L_0x0078
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
        L_0x0078:
            r8.add(r12)
        L_0x007b:
            int r15 = r12.s1()
            r3 = 1
            if (r15 != r3) goto L_0x008d
            if (r6 != 0) goto L_0x008a
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r6 = r3
        L_0x008a:
            r6.add(r12)
        L_0x008d:
            boolean r3 = r13 instanceof p1.j
            if (r3 == 0) goto L_0x00d1
            boolean r3 = r13 instanceof p1.a
            if (r3 == 0) goto L_0x00ba
            r3 = r13
            p1.a r3 = (p1.a) r3
            int r12 = r3.x1()
            if (r12 != 0) goto L_0x00a8
            if (r7 != 0) goto L_0x00a5
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L_0x00a5:
            r7.add(r3)
        L_0x00a8:
            int r12 = r3.x1()
            r15 = 1
            if (r12 != r15) goto L_0x00d1
            if (r9 != 0) goto L_0x00b6
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
        L_0x00b6:
            r9.add(r3)
            goto L_0x00d1
        L_0x00ba:
            r3 = r13
            p1.j r3 = (p1.j) r3
            if (r7 != 0) goto L_0x00c4
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L_0x00c4:
            r7.add(r3)
            if (r9 != 0) goto L_0x00ce
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
        L_0x00ce:
            r9.add(r3)
        L_0x00d1:
            p1.d r3 = r13.O
            p1.d r3 = r3.f13389f
            if (r3 != 0) goto L_0x00ee
            p1.d r3 = r13.Q
            p1.d r3 = r3.f13389f
            if (r3 != 0) goto L_0x00ee
            if (r4 != 0) goto L_0x00ee
            boolean r3 = r13 instanceof p1.a
            if (r3 != 0) goto L_0x00ee
            if (r10 != 0) goto L_0x00eb
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r10 = r3
        L_0x00eb:
            r10.add(r13)
        L_0x00ee:
            p1.d r3 = r13.P
            p1.d r3 = r3.f13389f
            if (r3 != 0) goto L_0x0111
            p1.d r3 = r13.R
            p1.d r3 = r3.f13389f
            if (r3 != 0) goto L_0x0111
            p1.d r3 = r13.S
            p1.d r3 = r3.f13389f
            if (r3 != 0) goto L_0x0111
            if (r4 != 0) goto L_0x0111
            boolean r3 = r13 instanceof p1.a
            if (r3 != 0) goto L_0x0111
            if (r11 != 0) goto L_0x010e
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r11 = r3
        L_0x010e:
            r11.add(r13)
        L_0x0111:
            int r5 = r5 + 1
            r3 = 0
            goto L_0x003a
        L_0x0116:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            if (r6 == 0) goto L_0x0133
            java.util.Iterator r4 = r6.iterator()
        L_0x0121:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0133
            java.lang.Object r5 = r4.next()
            p1.h r5 = (p1.h) r5
            r6 = 0
            r12 = 0
            a(r5, r6, r3, r12)
            goto L_0x0121
        L_0x0133:
            r6 = 0
            r12 = 0
            if (r7 == 0) goto L_0x0154
            java.util.Iterator r4 = r7.iterator()
        L_0x013b:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0154
            java.lang.Object r5 = r4.next()
            p1.j r5 = (p1.j) r5
            q1.o r7 = a(r5, r6, r3, r12)
            r5.r1(r3, r6, r7)
            r7.b(r3)
            r6 = 0
            r12 = 0
            goto L_0x013b
        L_0x0154:
            p1.d$b r4 = p1.d.b.LEFT
            p1.d r4 = r0.o(r4)
            java.util.HashSet r5 = r4.d()
            if (r5 == 0) goto L_0x017c
            java.util.HashSet r4 = r4.d()
            java.util.Iterator r4 = r4.iterator()
        L_0x0168:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x017c
            java.lang.Object r5 = r4.next()
            p1.d r5 = (p1.d) r5
            p1.e r5 = r5.f13387d
            r6 = 0
            r7 = 0
            a(r5, r6, r3, r7)
            goto L_0x0168
        L_0x017c:
            p1.d$b r4 = p1.d.b.RIGHT
            p1.d r4 = r0.o(r4)
            java.util.HashSet r5 = r4.d()
            if (r5 == 0) goto L_0x01a4
            java.util.HashSet r4 = r4.d()
            java.util.Iterator r4 = r4.iterator()
        L_0x0190:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x01a4
            java.lang.Object r5 = r4.next()
            p1.d r5 = (p1.d) r5
            p1.e r5 = r5.f13387d
            r6 = 0
            r7 = 0
            a(r5, r6, r3, r7)
            goto L_0x0190
        L_0x01a4:
            p1.d$b r4 = p1.d.b.CENTER
            p1.d r4 = r0.o(r4)
            java.util.HashSet r5 = r4.d()
            if (r5 == 0) goto L_0x01cc
            java.util.HashSet r4 = r4.d()
            java.util.Iterator r4 = r4.iterator()
        L_0x01b8:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x01cc
            java.lang.Object r5 = r4.next()
            p1.d r5 = (p1.d) r5
            p1.e r5 = r5.f13387d
            r6 = 0
            r7 = 0
            a(r5, r6, r3, r7)
            goto L_0x01b8
        L_0x01cc:
            r6 = 0
            r7 = 0
            if (r10 == 0) goto L_0x01e4
            java.util.Iterator r4 = r10.iterator()
        L_0x01d4:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x01e4
            java.lang.Object r5 = r4.next()
            p1.e r5 = (p1.e) r5
            a(r5, r6, r3, r7)
            goto L_0x01d4
        L_0x01e4:
            if (r8 == 0) goto L_0x01fb
            java.util.Iterator r4 = r8.iterator()
        L_0x01ea:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x01fb
            java.lang.Object r5 = r4.next()
            p1.h r5 = (p1.h) r5
            r6 = 1
            a(r5, r6, r3, r7)
            goto L_0x01ea
        L_0x01fb:
            r6 = 1
            if (r9 == 0) goto L_0x021b
            java.util.Iterator r4 = r9.iterator()
        L_0x0202:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x021b
            java.lang.Object r5 = r4.next()
            p1.j r5 = (p1.j) r5
            q1.o r8 = a(r5, r6, r3, r7)
            r5.r1(r3, r6, r8)
            r8.b(r3)
            r6 = 1
            r7 = 0
            goto L_0x0202
        L_0x021b:
            p1.d$b r4 = p1.d.b.TOP
            p1.d r4 = r0.o(r4)
            java.util.HashSet r5 = r4.d()
            if (r5 == 0) goto L_0x0243
            java.util.HashSet r4 = r4.d()
            java.util.Iterator r4 = r4.iterator()
        L_0x022f:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0243
            java.lang.Object r5 = r4.next()
            p1.d r5 = (p1.d) r5
            p1.e r5 = r5.f13387d
            r6 = 1
            r7 = 0
            a(r5, r6, r3, r7)
            goto L_0x022f
        L_0x0243:
            p1.d$b r4 = p1.d.b.BASELINE
            p1.d r4 = r0.o(r4)
            java.util.HashSet r5 = r4.d()
            if (r5 == 0) goto L_0x026b
            java.util.HashSet r4 = r4.d()
            java.util.Iterator r4 = r4.iterator()
        L_0x0257:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x026b
            java.lang.Object r5 = r4.next()
            p1.d r5 = (p1.d) r5
            p1.e r5 = r5.f13387d
            r6 = 1
            r7 = 0
            a(r5, r6, r3, r7)
            goto L_0x0257
        L_0x026b:
            p1.d$b r4 = p1.d.b.BOTTOM
            p1.d r4 = r0.o(r4)
            java.util.HashSet r5 = r4.d()
            if (r5 == 0) goto L_0x0293
            java.util.HashSet r4 = r4.d()
            java.util.Iterator r4 = r4.iterator()
        L_0x027f:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0293
            java.lang.Object r5 = r4.next()
            p1.d r5 = (p1.d) r5
            p1.e r5 = r5.f13387d
            r6 = 1
            r7 = 0
            a(r5, r6, r3, r7)
            goto L_0x027f
        L_0x0293:
            p1.d$b r4 = p1.d.b.CENTER
            p1.d r4 = r0.o(r4)
            java.util.HashSet r5 = r4.d()
            if (r5 == 0) goto L_0x02bb
            java.util.HashSet r4 = r4.d()
            java.util.Iterator r4 = r4.iterator()
        L_0x02a7:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x02bb
            java.lang.Object r5 = r4.next()
            p1.d r5 = (p1.d) r5
            p1.e r5 = r5.f13387d
            r6 = 1
            r12 = 0
            a(r5, r6, r3, r12)
            goto L_0x02a7
        L_0x02bb:
            r6 = 1
            r12 = 0
            if (r11 == 0) goto L_0x02d3
            java.util.Iterator r4 = r11.iterator()
        L_0x02c3:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x02d3
            java.lang.Object r5 = r4.next()
            p1.e r5 = (p1.e) r5
            a(r5, r6, r3, r12)
            goto L_0x02c3
        L_0x02d3:
            r4 = 0
        L_0x02d4:
            if (r4 >= r2) goto L_0x0300
            java.lang.Object r5 = r1.get(r4)
            p1.e r5 = (p1.e) r5
            boolean r6 = r5.s0()
            if (r6 == 0) goto L_0x02fd
            int r6 = r5.I0
            q1.o r6 = b(r3, r6)
            int r5 = r5.J0
            q1.o r5 = b(r3, r5)
            if (r6 == 0) goto L_0x02fd
            if (r5 == 0) goto L_0x02fd
            r7 = 0
            r6.g(r7, r5)
            r7 = 2
            r5.i(r7)
            r3.remove(r6)
        L_0x02fd:
            int r4 = r4 + 1
            goto L_0x02d4
        L_0x0300:
            int r1 = r3.size()
            r2 = 1
            if (r1 > r2) goto L_0x0309
            r1 = 0
            return r1
        L_0x0309:
            p1.e$b r1 = r16.A()
            p1.e$b r2 = p1.e.b.WRAP_CONTENT
            if (r1 != r2) goto L_0x034b
            java.util.Iterator r1 = r3.iterator()
            r2 = r12
            r6 = 0
        L_0x0317:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x033c
            java.lang.Object r4 = r1.next()
            q1.o r4 = (q1.o) r4
            int r5 = r4.d()
            r7 = 1
            if (r5 != r7) goto L_0x032b
            goto L_0x0317
        L_0x032b:
            r5 = 0
            r4.h(r5)
            m1.d r7 = r16.L1()
            int r7 = r4.f(r7, r5)
            if (r7 <= r6) goto L_0x0317
            r2 = r4
            r6 = r7
            goto L_0x0317
        L_0x033c:
            if (r2 == 0) goto L_0x034b
            p1.e$b r1 = p1.e.b.FIXED
            r0.P0(r1)
            r0.k1(r6)
            r1 = 1
            r2.h(r1)
            goto L_0x034c
        L_0x034b:
            r2 = r12
        L_0x034c:
            p1.e$b r1 = r16.T()
            p1.e$b r4 = p1.e.b.WRAP_CONTENT
            if (r1 != r4) goto L_0x0390
            java.util.Iterator r1 = r3.iterator()
            r3 = r12
            r6 = 0
        L_0x035a:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x037f
            java.lang.Object r4 = r1.next()
            q1.o r4 = (q1.o) r4
            int r5 = r4.d()
            if (r5 != 0) goto L_0x036d
            goto L_0x035a
        L_0x036d:
            r5 = 0
            r4.h(r5)
            m1.d r7 = r16.L1()
            r8 = 1
            int r7 = r4.f(r7, r8)
            if (r7 <= r6) goto L_0x035a
            r3 = r4
            r6 = r7
            goto L_0x035a
        L_0x037f:
            r5 = 0
            r8 = 1
            if (r3 == 0) goto L_0x0392
            p1.e$b r1 = p1.e.b.FIXED
            r0.g1(r1)
            r0.L0(r6)
            r3.h(r8)
            r4 = r3
            goto L_0x0393
        L_0x0390:
            r5 = 0
            r8 = 1
        L_0x0392:
            r4 = r12
        L_0x0393:
            if (r2 != 0) goto L_0x039a
            if (r4 == 0) goto L_0x0398
            goto L_0x039a
        L_0x0398:
            r3 = 0
            goto L_0x039b
        L_0x039a:
            r3 = 1
        L_0x039b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: q1.i.c(p1.f, q1.b$b):boolean");
    }

    public static boolean d(e.b bVar, e.b bVar2, e.b bVar3, e.b bVar4) {
        boolean z10;
        boolean z11;
        e.b bVar5;
        e.b bVar6;
        e.b bVar7 = e.b.FIXED;
        if (bVar3 == bVar7 || bVar3 == (bVar6 = e.b.WRAP_CONTENT) || (bVar3 == e.b.MATCH_PARENT && bVar != bVar6)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (bVar4 == bVar7 || bVar4 == (bVar5 = e.b.WRAP_CONTENT) || (bVar4 == e.b.MATCH_PARENT && bVar2 != bVar5)) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10 || z11) {
            return true;
        }
        return false;
    }
}
