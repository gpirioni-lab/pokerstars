package q1;

import java.util.ArrayList;
import java.util.Iterator;
import p1.d;
import p1.e;
import p1.f;

public class c extends p {

    /* renamed from: k  reason: collision with root package name */
    ArrayList<p> f13792k = new ArrayList<>();

    /* renamed from: l  reason: collision with root package name */
    private int f13793l;

    public c(e eVar, int i10) {
        super(eVar);
        this.f13852f = i10;
        q();
    }

    private void q() {
        e eVar;
        boolean z10;
        int i10;
        e eVar2 = this.f13848b;
        e L = eVar2.L(this.f13852f);
        while (true) {
            e eVar3 = L;
            eVar = eVar2;
            eVar2 = eVar3;
            if (eVar2 == null) {
                break;
            }
            L = eVar2.L(this.f13852f);
        }
        this.f13848b = eVar;
        this.f13792k.add(eVar.N(this.f13852f));
        e J = eVar.J(this.f13852f);
        while (J != null) {
            this.f13792k.add(J.N(this.f13852f));
            J = J.J(this.f13852f);
        }
        Iterator<p> it = this.f13792k.iterator();
        while (it.hasNext()) {
            p next = it.next();
            int i11 = this.f13852f;
            if (i11 == 0) {
                next.f13848b.f13398c = this;
            } else if (i11 == 1) {
                next.f13848b.f13400d = this;
            }
        }
        if (this.f13852f != 0 || !((f) this.f13848b.K()).Q1()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10 && this.f13792k.size() > 1) {
            ArrayList<p> arrayList = this.f13792k;
            this.f13848b = arrayList.get(arrayList.size() - 1).f13848b;
        }
        if (this.f13852f == 0) {
            i10 = this.f13848b.z();
        } else {
            i10 = this.f13848b.S();
        }
        this.f13793l = i10;
    }

    private e r() {
        for (int i10 = 0; i10 < this.f13792k.size(); i10++) {
            p pVar = this.f13792k.get(i10);
            if (pVar.f13848b.V() != 8) {
                return pVar.f13848b;
            }
        }
        return null;
    }

    private e s() {
        for (int size = this.f13792k.size() - 1; size >= 0; size--) {
            p pVar = this.f13792k.get(size);
            if (pVar.f13848b.V() != 8) {
                return pVar.f13848b;
            }
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:58:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00e9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(q1.d r27) {
        /*
            r26 = this;
            r0 = r26
            q1.f r1 = r0.f13854h
            boolean r1 = r1.f13812j
            if (r1 == 0) goto L_0x0429
            q1.f r1 = r0.f13855i
            boolean r1 = r1.f13812j
            if (r1 != 0) goto L_0x0010
            goto L_0x0429
        L_0x0010:
            p1.e r1 = r0.f13848b
            p1.e r1 = r1.K()
            boolean r2 = r1 instanceof p1.f
            if (r2 == 0) goto L_0x0021
            p1.f r1 = (p1.f) r1
            boolean r1 = r1.Q1()
            goto L_0x0022
        L_0x0021:
            r1 = 0
        L_0x0022:
            q1.f r2 = r0.f13855i
            int r2 = r2.f13809g
            q1.f r4 = r0.f13854h
            int r4 = r4.f13809g
            int r2 = r2 - r4
            java.util.ArrayList<q1.p> r4 = r0.f13792k
            int r4 = r4.size()
            r5 = 0
        L_0x0032:
            r6 = -1
            r7 = 8
            if (r5 >= r4) goto L_0x004a
            java.util.ArrayList<q1.p> r8 = r0.f13792k
            java.lang.Object r8 = r8.get(r5)
            q1.p r8 = (q1.p) r8
            p1.e r8 = r8.f13848b
            int r8 = r8.V()
            if (r8 != r7) goto L_0x004b
            int r5 = r5 + 1
            goto L_0x0032
        L_0x004a:
            r5 = -1
        L_0x004b:
            int r8 = r4 + -1
            r9 = r8
        L_0x004e:
            if (r9 < 0) goto L_0x0064
            java.util.ArrayList<q1.p> r10 = r0.f13792k
            java.lang.Object r10 = r10.get(r9)
            q1.p r10 = (q1.p) r10
            p1.e r10 = r10.f13848b
            int r10 = r10.V()
            if (r10 != r7) goto L_0x0063
            int r9 = r9 + -1
            goto L_0x004e
        L_0x0063:
            r6 = r9
        L_0x0064:
            r9 = 0
        L_0x0065:
            r11 = 2
            if (r9 >= r11) goto L_0x0109
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
        L_0x006f:
            if (r13 >= r4) goto L_0x00fb
            java.util.ArrayList<q1.p> r3 = r0.f13792k
            java.lang.Object r3 = r3.get(r13)
            q1.p r3 = (q1.p) r3
            p1.e r11 = r3.f13848b
            int r11 = r11.V()
            if (r11 != r7) goto L_0x0083
            goto L_0x00f4
        L_0x0083:
            int r16 = r16 + 1
            if (r13 <= 0) goto L_0x008e
            if (r13 < r5) goto L_0x008e
            q1.f r11 = r3.f13854h
            int r11 = r11.f13808f
            int r14 = r14 + r11
        L_0x008e:
            q1.g r11 = r3.f13851e
            int r7 = r11.f13809g
            p1.e$b r10 = r3.f13850d
            p1.e$b r12 = p1.e.b.MATCH_CONSTRAINT
            if (r10 == r12) goto L_0x009a
            r10 = 1
            goto L_0x009b
        L_0x009a:
            r10 = 0
        L_0x009b:
            if (r10 == 0) goto L_0x00bd
            int r11 = r0.f13852f
            if (r11 != 0) goto L_0x00ac
            p1.e r12 = r3.f13848b
            q1.l r12 = r12.f13402e
            q1.g r12 = r12.f13851e
            boolean r12 = r12.f13812j
            if (r12 != 0) goto L_0x00ac
            return
        L_0x00ac:
            r12 = 1
            if (r11 != r12) goto L_0x00ba
            p1.e r11 = r3.f13848b
            q1.n r11 = r11.f13404f
            q1.g r11 = r11.f13851e
            boolean r11 = r11.f13812j
            if (r11 != 0) goto L_0x00ba
            return
        L_0x00ba:
            r19 = r7
            goto L_0x00d3
        L_0x00bd:
            r19 = r7
            r12 = 1
            int r7 = r3.f13847a
            if (r7 != r12) goto L_0x00cb
            if (r9 != 0) goto L_0x00cb
            int r7 = r11.f13815m
            int r15 = r15 + 1
            goto L_0x00d1
        L_0x00cb:
            boolean r7 = r11.f13812j
            if (r7 == 0) goto L_0x00d3
            r7 = r19
        L_0x00d1:
            r10 = 1
            goto L_0x00d5
        L_0x00d3:
            r7 = r19
        L_0x00d5:
            if (r10 != 0) goto L_0x00e9
            int r15 = r15 + 1
            p1.e r7 = r3.f13848b
            float[] r7 = r7.D0
            int r10 = r0.f13852f
            r7 = r7[r10]
            r10 = 0
            int r11 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r11 < 0) goto L_0x00ea
            float r17 = r17 + r7
            goto L_0x00ea
        L_0x00e9:
            int r14 = r14 + r7
        L_0x00ea:
            if (r13 >= r8) goto L_0x00f4
            if (r13 >= r6) goto L_0x00f4
            q1.f r3 = r3.f13855i
            int r3 = r3.f13808f
            int r3 = -r3
            int r14 = r14 + r3
        L_0x00f4:
            int r13 = r13 + 1
            r7 = 8
            r11 = 2
            goto L_0x006f
        L_0x00fb:
            if (r14 < r2) goto L_0x0106
            if (r15 != 0) goto L_0x0100
            goto L_0x0106
        L_0x0100:
            int r9 = r9 + 1
            r7 = 8
            goto L_0x0065
        L_0x0106:
            r3 = r16
            goto L_0x010e
        L_0x0109:
            r3 = 0
            r14 = 0
            r15 = 0
            r17 = 0
        L_0x010e:
            q1.f r7 = r0.f13854h
            int r7 = r7.f13809g
            if (r1 == 0) goto L_0x0118
            q1.f r7 = r0.f13855i
            int r7 = r7.f13809g
        L_0x0118:
            r9 = 1056964608(0x3f000000, float:0.5)
            if (r14 <= r2) goto L_0x012f
            r10 = 1073741824(0x40000000, float:2.0)
            if (r1 == 0) goto L_0x0128
            int r11 = r14 - r2
            float r11 = (float) r11
            float r11 = r11 / r10
            float r11 = r11 + r9
            int r10 = (int) r11
            int r7 = r7 + r10
            goto L_0x012f
        L_0x0128:
            int r11 = r14 - r2
            float r11 = (float) r11
            float r11 = r11 / r10
            float r11 = r11 + r9
            int r10 = (int) r11
            int r7 = r7 - r10
        L_0x012f:
            if (r15 <= 0) goto L_0x0227
            int r10 = r2 - r14
            float r10 = (float) r10
            float r11 = (float) r15
            float r11 = r10 / r11
            float r11 = r11 + r9
            int r11 = (int) r11
            r12 = 0
            r13 = 0
        L_0x013b:
            if (r12 >= r4) goto L_0x01d9
            java.util.ArrayList<q1.p> r9 = r0.f13792k
            java.lang.Object r9 = r9.get(r12)
            q1.p r9 = (q1.p) r9
            r19 = r11
            p1.e r11 = r9.f13848b
            int r11 = r11.V()
            r20 = r14
            r14 = 8
            if (r11 != r14) goto L_0x0155
            goto L_0x01bf
        L_0x0155:
            p1.e$b r11 = r9.f13850d
            p1.e$b r14 = p1.e.b.MATCH_CONSTRAINT
            if (r11 != r14) goto L_0x01bf
            q1.g r11 = r9.f13851e
            boolean r14 = r11.f13812j
            if (r14 != 0) goto L_0x01bf
            r14 = 0
            int r18 = (r17 > r14 ? 1 : (r17 == r14 ? 0 : -1))
            if (r18 <= 0) goto L_0x0179
            p1.e r14 = r9.f13848b
            float[] r14 = r14.D0
            r21 = r7
            int r7 = r0.f13852f
            r7 = r14[r7]
            float r7 = r7 * r10
            float r7 = r7 / r17
            r14 = 1056964608(0x3f000000, float:0.5)
            float r7 = r7 + r14
            int r7 = (int) r7
            goto L_0x017d
        L_0x0179:
            r21 = r7
            r7 = r19
        L_0x017d:
            int r14 = r0.f13852f
            if (r14 != 0) goto L_0x018c
            p1.e r14 = r9.f13848b
            r22 = r10
            int r10 = r14.A
            int r14 = r14.f13444z
            r23 = r1
            goto L_0x019b
        L_0x018c:
            r22 = r10
            p1.e r10 = r9.f13848b
            int r14 = r10.D
            int r10 = r10.C
            r23 = r1
            r25 = r14
            r14 = r10
            r10 = r25
        L_0x019b:
            int r1 = r9.f13847a
            r24 = r3
            r3 = 1
            if (r1 != r3) goto L_0x01a9
            int r1 = r11.f13815m
            int r1 = java.lang.Math.min(r7, r1)
            goto L_0x01aa
        L_0x01a9:
            r1 = r7
        L_0x01aa:
            int r1 = java.lang.Math.max(r14, r1)
            if (r10 <= 0) goto L_0x01b4
            int r1 = java.lang.Math.min(r10, r1)
        L_0x01b4:
            if (r1 == r7) goto L_0x01b9
            int r13 = r13 + 1
            r7 = r1
        L_0x01b9:
            q1.g r1 = r9.f13851e
            r1.d(r7)
            goto L_0x01c7
        L_0x01bf:
            r23 = r1
            r24 = r3
            r21 = r7
            r22 = r10
        L_0x01c7:
            int r12 = r12 + 1
            r11 = r19
            r14 = r20
            r7 = r21
            r10 = r22
            r1 = r23
            r3 = r24
            r9 = 1056964608(0x3f000000, float:0.5)
            goto L_0x013b
        L_0x01d9:
            r23 = r1
            r24 = r3
            r21 = r7
            r20 = r14
            if (r13 <= 0) goto L_0x0218
            int r15 = r15 - r13
            r1 = 0
            r3 = 0
        L_0x01e6:
            if (r1 >= r4) goto L_0x0216
            java.util.ArrayList<q1.p> r7 = r0.f13792k
            java.lang.Object r7 = r7.get(r1)
            q1.p r7 = (q1.p) r7
            p1.e r9 = r7.f13848b
            int r9 = r9.V()
            r10 = 8
            if (r9 != r10) goto L_0x01fb
            goto L_0x0213
        L_0x01fb:
            if (r1 <= 0) goto L_0x0204
            if (r1 < r5) goto L_0x0204
            q1.f r9 = r7.f13854h
            int r9 = r9.f13808f
            int r3 = r3 + r9
        L_0x0204:
            q1.g r9 = r7.f13851e
            int r9 = r9.f13809g
            int r3 = r3 + r9
            if (r1 >= r8) goto L_0x0213
            if (r1 >= r6) goto L_0x0213
            q1.f r7 = r7.f13855i
            int r7 = r7.f13808f
            int r7 = -r7
            int r3 = r3 + r7
        L_0x0213:
            int r1 = r1 + 1
            goto L_0x01e6
        L_0x0216:
            r14 = r3
            goto L_0x021a
        L_0x0218:
            r14 = r20
        L_0x021a:
            int r1 = r0.f13793l
            r3 = 2
            if (r1 != r3) goto L_0x0225
            if (r13 != 0) goto L_0x0225
            r1 = 0
            r0.f13793l = r1
            goto L_0x0231
        L_0x0225:
            r1 = 0
            goto L_0x0231
        L_0x0227:
            r23 = r1
            r24 = r3
            r21 = r7
            r20 = r14
            r1 = 0
            r3 = 2
        L_0x0231:
            if (r14 <= r2) goto L_0x0235
            r0.f13793l = r3
        L_0x0235:
            if (r24 <= 0) goto L_0x023d
            if (r15 != 0) goto L_0x023d
            if (r5 != r6) goto L_0x023d
            r0.f13793l = r3
        L_0x023d:
            int r3 = r0.f13793l
            r7 = 1
            if (r3 != r7) goto L_0x02e1
            r9 = r24
            if (r9 <= r7) goto L_0x024b
            int r2 = r2 - r14
            int r3 = r9 + -1
            int r2 = r2 / r3
            goto L_0x0252
        L_0x024b:
            if (r9 != r7) goto L_0x0251
            int r2 = r2 - r14
            r3 = 2
            int r2 = r2 / r3
            goto L_0x0252
        L_0x0251:
            r2 = 0
        L_0x0252:
            if (r15 <= 0) goto L_0x0255
            r2 = 0
        L_0x0255:
            r7 = r21
            r3 = 0
        L_0x0258:
            if (r3 >= r4) goto L_0x0429
            if (r23 == 0) goto L_0x0261
            int r1 = r3 + 1
            int r1 = r4 - r1
            goto L_0x0262
        L_0x0261:
            r1 = r3
        L_0x0262:
            java.util.ArrayList<q1.p> r9 = r0.f13792k
            java.lang.Object r1 = r9.get(r1)
            q1.p r1 = (q1.p) r1
            p1.e r9 = r1.f13848b
            int r9 = r9.V()
            r10 = 8
            if (r9 != r10) goto L_0x027f
            q1.f r9 = r1.f13854h
            r9.d(r7)
            q1.f r1 = r1.f13855i
            r1.d(r7)
            goto L_0x02dd
        L_0x027f:
            if (r3 <= 0) goto L_0x0286
            if (r23 == 0) goto L_0x0285
            int r7 = r7 - r2
            goto L_0x0286
        L_0x0285:
            int r7 = r7 + r2
        L_0x0286:
            if (r3 <= 0) goto L_0x0297
            if (r3 < r5) goto L_0x0297
            if (r23 == 0) goto L_0x0292
            q1.f r9 = r1.f13854h
            int r9 = r9.f13808f
            int r7 = r7 - r9
            goto L_0x0297
        L_0x0292:
            q1.f r9 = r1.f13854h
            int r9 = r9.f13808f
            int r7 = r7 + r9
        L_0x0297:
            if (r23 == 0) goto L_0x029f
            q1.f r9 = r1.f13855i
            r9.d(r7)
            goto L_0x02a4
        L_0x029f:
            q1.f r9 = r1.f13854h
            r9.d(r7)
        L_0x02a4:
            q1.g r9 = r1.f13851e
            int r10 = r9.f13809g
            p1.e$b r11 = r1.f13850d
            p1.e$b r12 = p1.e.b.MATCH_CONSTRAINT
            if (r11 != r12) goto L_0x02b5
            int r11 = r1.f13847a
            r12 = 1
            if (r11 != r12) goto L_0x02b5
            int r10 = r9.f13815m
        L_0x02b5:
            if (r23 == 0) goto L_0x02b9
            int r7 = r7 - r10
            goto L_0x02ba
        L_0x02b9:
            int r7 = r7 + r10
        L_0x02ba:
            if (r23 == 0) goto L_0x02c2
            q1.f r9 = r1.f13854h
            r9.d(r7)
            goto L_0x02c7
        L_0x02c2:
            q1.f r9 = r1.f13855i
            r9.d(r7)
        L_0x02c7:
            r9 = 1
            r1.f13853g = r9
            if (r3 >= r8) goto L_0x02dd
            if (r3 >= r6) goto L_0x02dd
            if (r23 == 0) goto L_0x02d7
            q1.f r1 = r1.f13855i
            int r1 = r1.f13808f
            int r1 = -r1
            int r7 = r7 - r1
            goto L_0x02dd
        L_0x02d7:
            q1.f r1 = r1.f13855i
            int r1 = r1.f13808f
            int r1 = -r1
            int r7 = r7 + r1
        L_0x02dd:
            int r3 = r3 + 1
            goto L_0x0258
        L_0x02e1:
            r9 = r24
            if (r3 != 0) goto L_0x0378
            int r2 = r2 - r14
            r3 = 1
            int r7 = r9 + 1
            int r2 = r2 / r7
            if (r15 <= 0) goto L_0x02ed
            r2 = 0
        L_0x02ed:
            r7 = r21
            r3 = 0
        L_0x02f0:
            if (r3 >= r4) goto L_0x0429
            if (r23 == 0) goto L_0x02f9
            int r1 = r3 + 1
            int r1 = r4 - r1
            goto L_0x02fa
        L_0x02f9:
            r1 = r3
        L_0x02fa:
            java.util.ArrayList<q1.p> r9 = r0.f13792k
            java.lang.Object r1 = r9.get(r1)
            q1.p r1 = (q1.p) r1
            p1.e r9 = r1.f13848b
            int r9 = r9.V()
            r10 = 8
            if (r9 != r10) goto L_0x0317
            q1.f r9 = r1.f13854h
            r9.d(r7)
            q1.f r1 = r1.f13855i
            r1.d(r7)
            goto L_0x0374
        L_0x0317:
            if (r23 == 0) goto L_0x031b
            int r7 = r7 - r2
            goto L_0x031c
        L_0x031b:
            int r7 = r7 + r2
        L_0x031c:
            if (r3 <= 0) goto L_0x032d
            if (r3 < r5) goto L_0x032d
            if (r23 == 0) goto L_0x0328
            q1.f r9 = r1.f13854h
            int r9 = r9.f13808f
            int r7 = r7 - r9
            goto L_0x032d
        L_0x0328:
            q1.f r9 = r1.f13854h
            int r9 = r9.f13808f
            int r7 = r7 + r9
        L_0x032d:
            if (r23 == 0) goto L_0x0335
            q1.f r9 = r1.f13855i
            r9.d(r7)
            goto L_0x033a
        L_0x0335:
            q1.f r9 = r1.f13854h
            r9.d(r7)
        L_0x033a:
            q1.g r9 = r1.f13851e
            int r10 = r9.f13809g
            p1.e$b r11 = r1.f13850d
            p1.e$b r12 = p1.e.b.MATCH_CONSTRAINT
            if (r11 != r12) goto L_0x034f
            int r11 = r1.f13847a
            r12 = 1
            if (r11 != r12) goto L_0x034f
            int r9 = r9.f13815m
            int r10 = java.lang.Math.min(r10, r9)
        L_0x034f:
            if (r23 == 0) goto L_0x0353
            int r7 = r7 - r10
            goto L_0x0354
        L_0x0353:
            int r7 = r7 + r10
        L_0x0354:
            if (r23 == 0) goto L_0x035c
            q1.f r9 = r1.f13854h
            r9.d(r7)
            goto L_0x0361
        L_0x035c:
            q1.f r9 = r1.f13855i
            r9.d(r7)
        L_0x0361:
            if (r3 >= r8) goto L_0x0374
            if (r3 >= r6) goto L_0x0374
            if (r23 == 0) goto L_0x036e
            q1.f r1 = r1.f13855i
            int r1 = r1.f13808f
            int r1 = -r1
            int r7 = r7 - r1
            goto L_0x0374
        L_0x036e:
            q1.f r1 = r1.f13855i
            int r1 = r1.f13808f
            int r1 = -r1
            int r7 = r7 + r1
        L_0x0374:
            int r3 = r3 + 1
            goto L_0x02f0
        L_0x0378:
            r7 = 2
            if (r3 != r7) goto L_0x0429
            int r3 = r0.f13852f
            if (r3 != 0) goto L_0x0386
            p1.e r3 = r0.f13848b
            float r3 = r3.y()
            goto L_0x038c
        L_0x0386:
            p1.e r3 = r0.f13848b
            float r3 = r3.R()
        L_0x038c:
            if (r23 == 0) goto L_0x0392
            r7 = 1065353216(0x3f800000, float:1.0)
            float r3 = r7 - r3
        L_0x0392:
            int r2 = r2 - r14
            float r2 = (float) r2
            float r2 = r2 * r3
            r3 = 1056964608(0x3f000000, float:0.5)
            float r2 = r2 + r3
            int r2 = (int) r2
            if (r2 < 0) goto L_0x039e
            if (r15 <= 0) goto L_0x039f
        L_0x039e:
            r2 = 0
        L_0x039f:
            if (r23 == 0) goto L_0x03a4
            int r7 = r21 - r2
            goto L_0x03a6
        L_0x03a4:
            int r7 = r21 + r2
        L_0x03a6:
            r3 = 0
        L_0x03a7:
            if (r3 >= r4) goto L_0x0429
            if (r23 == 0) goto L_0x03b0
            int r1 = r3 + 1
            int r1 = r4 - r1
            goto L_0x03b1
        L_0x03b0:
            r1 = r3
        L_0x03b1:
            java.util.ArrayList<q1.p> r2 = r0.f13792k
            java.lang.Object r1 = r2.get(r1)
            q1.p r1 = (q1.p) r1
            p1.e r2 = r1.f13848b
            int r2 = r2.V()
            r9 = 8
            if (r2 != r9) goto L_0x03cf
            q1.f r2 = r1.f13854h
            r2.d(r7)
            q1.f r1 = r1.f13855i
            r1.d(r7)
            r12 = 1
            goto L_0x0425
        L_0x03cf:
            if (r3 <= 0) goto L_0x03e0
            if (r3 < r5) goto L_0x03e0
            if (r23 == 0) goto L_0x03db
            q1.f r2 = r1.f13854h
            int r2 = r2.f13808f
            int r7 = r7 - r2
            goto L_0x03e0
        L_0x03db:
            q1.f r2 = r1.f13854h
            int r2 = r2.f13808f
            int r7 = r7 + r2
        L_0x03e0:
            if (r23 == 0) goto L_0x03e8
            q1.f r2 = r1.f13855i
            r2.d(r7)
            goto L_0x03ed
        L_0x03e8:
            q1.f r2 = r1.f13854h
            r2.d(r7)
        L_0x03ed:
            q1.g r2 = r1.f13851e
            int r10 = r2.f13809g
            p1.e$b r11 = r1.f13850d
            p1.e$b r12 = p1.e.b.MATCH_CONSTRAINT
            if (r11 != r12) goto L_0x03ff
            int r11 = r1.f13847a
            r12 = 1
            if (r11 != r12) goto L_0x0400
            int r10 = r2.f13815m
            goto L_0x0400
        L_0x03ff:
            r12 = 1
        L_0x0400:
            if (r23 == 0) goto L_0x0404
            int r7 = r7 - r10
            goto L_0x0405
        L_0x0404:
            int r7 = r7 + r10
        L_0x0405:
            if (r23 == 0) goto L_0x040d
            q1.f r2 = r1.f13854h
            r2.d(r7)
            goto L_0x0412
        L_0x040d:
            q1.f r2 = r1.f13855i
            r2.d(r7)
        L_0x0412:
            if (r3 >= r8) goto L_0x0425
            if (r3 >= r6) goto L_0x0425
            if (r23 == 0) goto L_0x041f
            q1.f r1 = r1.f13855i
            int r1 = r1.f13808f
            int r1 = -r1
            int r7 = r7 - r1
            goto L_0x0425
        L_0x041f:
            q1.f r1 = r1.f13855i
            int r1 = r1.f13808f
            int r1 = -r1
            int r7 = r7 + r1
        L_0x0425:
            int r3 = r3 + 1
            goto L_0x03a7
        L_0x0429:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q1.c.a(q1.d):void");
    }

    /* access modifiers changed from: package-private */
    public void d() {
        Iterator<p> it = this.f13792k.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        int size = this.f13792k.size();
        if (size >= 1) {
            e eVar = this.f13792k.get(0).f13848b;
            e eVar2 = this.f13792k.get(size - 1).f13848b;
            if (this.f13852f == 0) {
                d dVar = eVar.O;
                d dVar2 = eVar2.Q;
                f i10 = i(dVar, 0);
                int f10 = dVar.f();
                e r10 = r();
                if (r10 != null) {
                    f10 = r10.O.f();
                }
                if (i10 != null) {
                    b(this.f13854h, i10, f10);
                }
                f i11 = i(dVar2, 0);
                int f11 = dVar2.f();
                e s10 = s();
                if (s10 != null) {
                    f11 = s10.Q.f();
                }
                if (i11 != null) {
                    b(this.f13855i, i11, -f11);
                }
            } else {
                d dVar3 = eVar.P;
                d dVar4 = eVar2.R;
                f i12 = i(dVar3, 1);
                int f12 = dVar3.f();
                e r11 = r();
                if (r11 != null) {
                    f12 = r11.P.f();
                }
                if (i12 != null) {
                    b(this.f13854h, i12, f12);
                }
                f i13 = i(dVar4, 1);
                int f13 = dVar4.f();
                e s11 = s();
                if (s11 != null) {
                    f13 = s11.R.f();
                }
                if (i13 != null) {
                    b(this.f13855i, i13, -f13);
                }
            }
            this.f13854h.f13803a = this;
            this.f13855i.f13803a = this;
        }
    }

    public void e() {
        for (int i10 = 0; i10 < this.f13792k.size(); i10++) {
            this.f13792k.get(i10).e();
        }
    }

    /* access modifiers changed from: package-private */
    public void f() {
        this.f13849c = null;
        Iterator<p> it = this.f13792k.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    public long j() {
        int size = this.f13792k.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            p pVar = this.f13792k.get(i10);
            j10 = j10 + ((long) pVar.f13854h.f13808f) + pVar.j() + ((long) pVar.f13855i.f13808f);
        }
        return j10;
    }

    /* access modifiers changed from: package-private */
    public boolean m() {
        int size = this.f13792k.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!this.f13792k.get(i10).m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("ChainRun ");
        if (this.f13852f == 0) {
            str = "horizontal : ";
        } else {
            str = "vertical : ";
        }
        sb2.append(str);
        Iterator<p> it = this.f13792k.iterator();
        while (it.hasNext()) {
            sb2.append("<");
            sb2.append(it.next());
            sb2.append("> ");
        }
        return sb2.toString();
    }
}
