package q1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p1.e;
import p1.f;
import p1.h;
import p1.j;
import q1.b;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private f f13794a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f13795b = true;

    /* renamed from: c  reason: collision with root package name */
    private boolean f13796c = true;

    /* renamed from: d  reason: collision with root package name */
    private f f13797d;

    /* renamed from: e  reason: collision with root package name */
    private ArrayList<p> f13798e = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    private ArrayList<m> f13799f = new ArrayList<>();

    /* renamed from: g  reason: collision with root package name */
    private b.C0191b f13800g = null;

    /* renamed from: h  reason: collision with root package name */
    private b.a f13801h = new b.a();

    /* renamed from: i  reason: collision with root package name */
    ArrayList<m> f13802i = new ArrayList<>();

    public e(f fVar) {
        this.f13794a = fVar;
        this.f13797d = fVar;
    }

    private void a(f fVar, int i10, int i11, f fVar2, ArrayList<m> arrayList, m mVar) {
        p pVar = fVar.f13806d;
        if (pVar.f13849c == null) {
            f fVar3 = this.f13794a;
            if (pVar != fVar3.f13402e && pVar != fVar3.f13404f) {
                if (mVar == null) {
                    mVar = new m(pVar, i11);
                    arrayList.add(mVar);
                }
                pVar.f13849c = mVar;
                mVar.a(pVar);
                for (d next : pVar.f13854h.f13813k) {
                    if (next instanceof f) {
                        a((f) next, i10, 0, fVar2, arrayList, mVar);
                    }
                }
                for (d next2 : pVar.f13855i.f13813k) {
                    if (next2 instanceof f) {
                        a((f) next2, i10, 1, fVar2, arrayList, mVar);
                    }
                }
                if (i10 == 1 && (pVar instanceof n)) {
                    for (d next3 : ((n) pVar).f13829k.f13813k) {
                        if (next3 instanceof f) {
                            a((f) next3, i10, 2, fVar2, arrayList, mVar);
                        }
                    }
                }
                for (f next4 : pVar.f13854h.f13814l) {
                    if (next4 == fVar2) {
                        mVar.f13823b = true;
                    }
                    a(next4, i10, 0, fVar2, arrayList, mVar);
                }
                for (f next5 : pVar.f13855i.f13814l) {
                    if (next5 == fVar2) {
                        mVar.f13823b = true;
                    }
                    a(next5, i10, 1, fVar2, arrayList, mVar);
                }
                if (i10 == 1 && (pVar instanceof n)) {
                    for (f a10 : ((n) pVar).f13829k.f13814l) {
                        a(a10, i10, 2, fVar2, arrayList, mVar);
                    }
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:122:0x0284, code lost:
        r4 = r0.Z;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean b(p1.f r17) {
        /*
            r16 = this;
            r0 = r17
            java.util.ArrayList<p1.e> r1 = r0.L0
            java.util.Iterator r1 = r1.iterator()
        L_0x0008:
            boolean r2 = r1.hasNext()
            r3 = 0
            if (r2 == 0) goto L_0x033e
            java.lang.Object r2 = r1.next()
            p1.e r2 = (p1.e) r2
            p1.e$b[] r4 = r2.Z
            r5 = r4[r3]
            r10 = 1
            r4 = r4[r10]
            int r6 = r2.V()
            r7 = 8
            if (r6 != r7) goto L_0x0027
            r2.f13394a = r10
            goto L_0x0008
        L_0x0027:
            float r6 = r2.B
            r11 = 1065353216(0x3f800000, float:1.0)
            r7 = 2
            int r6 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r6 >= 0) goto L_0x0036
            p1.e$b r6 = p1.e.b.MATCH_CONSTRAINT
            if (r5 != r6) goto L_0x0036
            r2.f13438w = r7
        L_0x0036:
            float r6 = r2.E
            int r6 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r6 >= 0) goto L_0x0042
            p1.e$b r6 = p1.e.b.MATCH_CONSTRAINT
            if (r4 != r6) goto L_0x0042
            r2.f13440x = r7
        L_0x0042:
            float r6 = r2.v()
            r8 = 0
            r9 = 3
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L_0x0078
            p1.e$b r6 = p1.e.b.MATCH_CONSTRAINT
            if (r5 != r6) goto L_0x005b
            p1.e$b r8 = p1.e.b.WRAP_CONTENT
            if (r4 == r8) goto L_0x0058
            p1.e$b r8 = p1.e.b.FIXED
            if (r4 != r8) goto L_0x005b
        L_0x0058:
            r2.f13438w = r9
            goto L_0x0078
        L_0x005b:
            if (r4 != r6) goto L_0x0068
            p1.e$b r8 = p1.e.b.WRAP_CONTENT
            if (r5 == r8) goto L_0x0065
            p1.e$b r8 = p1.e.b.FIXED
            if (r5 != r8) goto L_0x0068
        L_0x0065:
            r2.f13440x = r9
            goto L_0x0078
        L_0x0068:
            if (r5 != r6) goto L_0x0078
            if (r4 != r6) goto L_0x0078
            int r6 = r2.f13438w
            if (r6 != 0) goto L_0x0072
            r2.f13438w = r9
        L_0x0072:
            int r6 = r2.f13440x
            if (r6 != 0) goto L_0x0078
            r2.f13440x = r9
        L_0x0078:
            p1.e$b r6 = p1.e.b.MATCH_CONSTRAINT
            if (r5 != r6) goto L_0x008e
            int r8 = r2.f13438w
            if (r8 != r10) goto L_0x008e
            p1.d r8 = r2.O
            p1.d r8 = r8.f13389f
            if (r8 == 0) goto L_0x008c
            p1.d r8 = r2.Q
            p1.d r8 = r8.f13389f
            if (r8 != 0) goto L_0x008e
        L_0x008c:
            p1.e$b r5 = p1.e.b.WRAP_CONTENT
        L_0x008e:
            r8 = r5
            if (r4 != r6) goto L_0x00a3
            int r5 = r2.f13440x
            if (r5 != r10) goto L_0x00a3
            p1.d r5 = r2.P
            p1.d r5 = r5.f13389f
            if (r5 == 0) goto L_0x00a1
            p1.d r5 = r2.R
            p1.d r5 = r5.f13389f
            if (r5 != 0) goto L_0x00a3
        L_0x00a1:
            p1.e$b r4 = p1.e.b.WRAP_CONTENT
        L_0x00a3:
            r12 = r4
            q1.l r4 = r2.f13402e
            r4.f13850d = r8
            int r5 = r2.f13438w
            r4.f13847a = r5
            q1.n r4 = r2.f13404f
            r4.f13850d = r12
            int r13 = r2.f13440x
            r4.f13847a = r13
            p1.e$b r4 = p1.e.b.MATCH_PARENT
            if (r8 == r4) goto L_0x00c0
            p1.e$b r14 = p1.e.b.FIXED
            if (r8 == r14) goto L_0x00c0
            p1.e$b r14 = p1.e.b.WRAP_CONTENT
            if (r8 != r14) goto L_0x00cc
        L_0x00c0:
            if (r12 == r4) goto L_0x02e8
            p1.e$b r14 = p1.e.b.FIXED
            if (r12 == r14) goto L_0x02e8
            p1.e$b r14 = p1.e.b.WRAP_CONTENT
            if (r12 != r14) goto L_0x00cc
            goto L_0x02e8
        L_0x00cc:
            r14 = 1056964608(0x3f000000, float:0.5)
            if (r8 != r6) goto L_0x019b
            p1.e$b r15 = p1.e.b.WRAP_CONTENT
            if (r12 == r15) goto L_0x00d8
            p1.e$b r11 = p1.e.b.FIXED
            if (r12 != r11) goto L_0x019b
        L_0x00d8:
            if (r5 != r9) goto L_0x0114
            if (r12 != r15) goto L_0x00e6
            r7 = 0
            r9 = 0
            r4 = r16
            r5 = r2
            r6 = r15
            r8 = r15
            r4.l(r5, r6, r7, r8, r9)
        L_0x00e6:
            int r9 = r2.x()
            float r3 = (float) r9
            float r4 = r2.f13401d0
            float r3 = r3 * r4
            float r3 = r3 + r14
            int r7 = (int) r3
            p1.e$b r8 = p1.e.b.FIXED
            r4 = r16
            r5 = r2
            r6 = r8
            r4.l(r5, r6, r7, r8, r9)
            q1.l r3 = r2.f13402e
            q1.g r3 = r3.f13851e
            int r4 = r2.W()
            r3.d(r4)
            q1.n r3 = r2.f13404f
            q1.g r3 = r3.f13851e
            int r4 = r2.x()
            r3.d(r4)
            r2.f13394a = r10
            goto L_0x0008
        L_0x0114:
            if (r5 != r10) goto L_0x012c
            r7 = 0
            r9 = 0
            r4 = r16
            r5 = r2
            r6 = r15
            r8 = r12
            r4.l(r5, r6, r7, r8, r9)
            q1.l r3 = r2.f13402e
            q1.g r3 = r3.f13851e
            int r2 = r2.W()
            r3.f13815m = r2
            goto L_0x0008
        L_0x012c:
            if (r5 != r7) goto L_0x0169
            p1.e$b[] r11 = r0.Z
            r11 = r11[r3]
            p1.e$b r15 = p1.e.b.FIXED
            if (r11 == r15) goto L_0x0138
            if (r11 != r4) goto L_0x019b
        L_0x0138:
            float r3 = r2.B
            int r4 = r17.W()
            float r4 = (float) r4
            float r3 = r3 * r4
            float r3 = r3 + r14
            int r7 = (int) r3
            int r9 = r2.x()
            r4 = r16
            r5 = r2
            r6 = r15
            r8 = r12
            r4.l(r5, r6, r7, r8, r9)
            q1.l r3 = r2.f13402e
            q1.g r3 = r3.f13851e
            int r4 = r2.W()
            r3.d(r4)
            q1.n r3 = r2.f13404f
            q1.g r3 = r3.f13851e
            int r4 = r2.x()
            r3.d(r4)
            r2.f13394a = r10
            goto L_0x0008
        L_0x0169:
            p1.d[] r11 = r2.W
            r7 = r11[r3]
            p1.d r7 = r7.f13389f
            if (r7 == 0) goto L_0x0177
            r7 = r11[r10]
            p1.d r7 = r7.f13389f
            if (r7 != 0) goto L_0x019b
        L_0x0177:
            r7 = 0
            r9 = 0
            r4 = r16
            r5 = r2
            r6 = r15
            r8 = r12
            r4.l(r5, r6, r7, r8, r9)
            q1.l r3 = r2.f13402e
            q1.g r3 = r3.f13851e
            int r4 = r2.W()
            r3.d(r4)
            q1.n r3 = r2.f13404f
            q1.g r3 = r3.f13851e
            int r4 = r2.x()
            r3.d(r4)
            r2.f13394a = r10
            goto L_0x0008
        L_0x019b:
            if (r12 != r6) goto L_0x0276
            p1.e$b r11 = p1.e.b.WRAP_CONTENT
            if (r8 == r11) goto L_0x01a5
            p1.e$b r7 = p1.e.b.FIXED
            if (r8 != r7) goto L_0x0276
        L_0x01a5:
            if (r13 != r9) goto L_0x01ec
            if (r8 != r11) goto L_0x01b3
            r7 = 0
            r9 = 0
            r4 = r16
            r5 = r2
            r6 = r11
            r8 = r11
            r4.l(r5, r6, r7, r8, r9)
        L_0x01b3:
            int r7 = r2.W()
            float r3 = r2.f13401d0
            int r4 = r2.w()
            r5 = -1
            if (r4 != r5) goto L_0x01c4
            r4 = 1065353216(0x3f800000, float:1.0)
            float r3 = r4 / r3
        L_0x01c4:
            float r4 = (float) r7
            float r4 = r4 * r3
            float r4 = r4 + r14
            int r9 = (int) r4
            p1.e$b r8 = p1.e.b.FIXED
            r4 = r16
            r5 = r2
            r6 = r8
            r4.l(r5, r6, r7, r8, r9)
            q1.l r3 = r2.f13402e
            q1.g r3 = r3.f13851e
            int r4 = r2.W()
            r3.d(r4)
            q1.n r3 = r2.f13404f
            q1.g r3 = r3.f13851e
            int r4 = r2.x()
            r3.d(r4)
            r2.f13394a = r10
            goto L_0x0008
        L_0x01ec:
            if (r13 != r10) goto L_0x0204
            r7 = 0
            r9 = 0
            r4 = r16
            r5 = r2
            r6 = r8
            r8 = r11
            r4.l(r5, r6, r7, r8, r9)
            q1.n r3 = r2.f13404f
            q1.g r3 = r3.f13851e
            int r2 = r2.x()
            r3.f13815m = r2
            goto L_0x0008
        L_0x0204:
            r7 = 2
            if (r13 != r7) goto L_0x0243
            p1.e$b[] r7 = r0.Z
            r7 = r7[r10]
            p1.e$b r9 = p1.e.b.FIXED
            if (r7 == r9) goto L_0x0211
            if (r7 != r4) goto L_0x0276
        L_0x0211:
            float r3 = r2.E
            int r7 = r2.W()
            int r4 = r17.x()
            float r4 = (float) r4
            float r3 = r3 * r4
            float r3 = r3 + r14
            int r3 = (int) r3
            r4 = r16
            r5 = r2
            r6 = r8
            r8 = r9
            r9 = r3
            r4.l(r5, r6, r7, r8, r9)
            q1.l r3 = r2.f13402e
            q1.g r3 = r3.f13851e
            int r4 = r2.W()
            r3.d(r4)
            q1.n r3 = r2.f13404f
            q1.g r3 = r3.f13851e
            int r4 = r2.x()
            r3.d(r4)
            r2.f13394a = r10
            goto L_0x0008
        L_0x0243:
            p1.d[] r4 = r2.W
            r7 = 2
            r15 = r4[r7]
            p1.d r7 = r15.f13389f
            if (r7 == 0) goto L_0x0252
            r4 = r4[r9]
            p1.d r4 = r4.f13389f
            if (r4 != 0) goto L_0x0276
        L_0x0252:
            r7 = 0
            r9 = 0
            r4 = r16
            r5 = r2
            r6 = r11
            r8 = r12
            r4.l(r5, r6, r7, r8, r9)
            q1.l r3 = r2.f13402e
            q1.g r3 = r3.f13851e
            int r4 = r2.W()
            r3.d(r4)
            q1.n r3 = r2.f13404f
            q1.g r3 = r3.f13851e
            int r4 = r2.x()
            r3.d(r4)
            r2.f13394a = r10
            goto L_0x0008
        L_0x0276:
            if (r8 != r6) goto L_0x0008
            if (r12 != r6) goto L_0x0008
            if (r5 == r10) goto L_0x02c7
            if (r13 != r10) goto L_0x027f
            goto L_0x02c7
        L_0x027f:
            r4 = 2
            if (r13 != r4) goto L_0x0008
            if (r5 != r4) goto L_0x0008
            p1.e$b[] r4 = r0.Z
            r3 = r4[r3]
            p1.e$b r8 = p1.e.b.FIXED
            if (r3 != r8) goto L_0x0008
            r3 = r4[r10]
            if (r3 != r8) goto L_0x0008
            float r3 = r2.B
            float r4 = r2.E
            int r5 = r17.W()
            float r5 = (float) r5
            float r3 = r3 * r5
            float r3 = r3 + r14
            int r7 = (int) r3
            int r3 = r17.x()
            float r3 = (float) r3
            float r4 = r4 * r3
            float r4 = r4 + r14
            int r9 = (int) r4
            r4 = r16
            r5 = r2
            r6 = r8
            r4.l(r5, r6, r7, r8, r9)
            q1.l r3 = r2.f13402e
            q1.g r3 = r3.f13851e
            int r4 = r2.W()
            r3.d(r4)
            q1.n r3 = r2.f13404f
            q1.g r3 = r3.f13851e
            int r4 = r2.x()
            r3.d(r4)
            r2.f13394a = r10
            goto L_0x0008
        L_0x02c7:
            p1.e$b r8 = p1.e.b.WRAP_CONTENT
            r7 = 0
            r9 = 0
            r4 = r16
            r5 = r2
            r6 = r8
            r4.l(r5, r6, r7, r8, r9)
            q1.l r3 = r2.f13402e
            q1.g r3 = r3.f13851e
            int r4 = r2.W()
            r3.f13815m = r4
            q1.n r3 = r2.f13404f
            q1.g r3 = r3.f13851e
            int r2 = r2.x()
            r3.f13815m = r2
            goto L_0x0008
        L_0x02e8:
            int r3 = r2.W()
            if (r8 != r4) goto L_0x0301
            int r3 = r17.W()
            p1.d r5 = r2.O
            int r5 = r5.f13390g
            int r3 = r3 - r5
            p1.d r5 = r2.Q
            int r5 = r5.f13390g
            int r3 = r3 - r5
            p1.e$b r5 = p1.e.b.FIXED
            r7 = r3
            r6 = r5
            goto L_0x0303
        L_0x0301:
            r7 = r3
            r6 = r8
        L_0x0303:
            int r3 = r2.x()
            if (r12 != r4) goto L_0x031c
            int r3 = r17.x()
            p1.d r4 = r2.P
            int r4 = r4.f13390g
            int r3 = r3 - r4
            p1.d r4 = r2.R
            int r4 = r4.f13390g
            int r3 = r3 - r4
            p1.e$b r4 = p1.e.b.FIXED
            r9 = r3
            r8 = r4
            goto L_0x031e
        L_0x031c:
            r9 = r3
            r8 = r12
        L_0x031e:
            r4 = r16
            r5 = r2
            r4.l(r5, r6, r7, r8, r9)
            q1.l r3 = r2.f13402e
            q1.g r3 = r3.f13851e
            int r4 = r2.W()
            r3.d(r4)
            q1.n r3 = r2.f13404f
            q1.g r3 = r3.f13851e
            int r4 = r2.x()
            r3.d(r4)
            r2.f13394a = r10
            goto L_0x0008
        L_0x033e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: q1.e.b(p1.f):boolean");
    }

    private int e(f fVar, int i10) {
        int size = this.f13802i.size();
        long j10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            j10 = Math.max(j10, this.f13802i.get(i11).b(fVar, i10));
        }
        return (int) j10;
    }

    private void i(p pVar, int i10, ArrayList<m> arrayList) {
        for (d next : pVar.f13854h.f13813k) {
            if (next instanceof f) {
                a((f) next, i10, 0, pVar.f13855i, arrayList, (m) null);
            } else if (next instanceof p) {
                a(((p) next).f13854h, i10, 0, pVar.f13855i, arrayList, (m) null);
            }
        }
        for (d next2 : pVar.f13855i.f13813k) {
            if (next2 instanceof f) {
                a((f) next2, i10, 1, pVar.f13854h, arrayList, (m) null);
            } else if (next2 instanceof p) {
                a(((p) next2).f13855i, i10, 1, pVar.f13854h, arrayList, (m) null);
            }
        }
        if (i10 == 1) {
            for (d next3 : ((n) pVar).f13829k.f13813k) {
                if (next3 instanceof f) {
                    a((f) next3, i10, 2, (f) null, arrayList, (m) null);
                }
            }
        }
    }

    private void l(p1.e eVar, e.b bVar, int i10, e.b bVar2, int i11) {
        b.a aVar = this.f13801h;
        aVar.f13782a = bVar;
        aVar.f13783b = bVar2;
        aVar.f13784c = i10;
        aVar.f13785d = i11;
        this.f13800g.b(eVar, aVar);
        eVar.k1(this.f13801h.f13786e);
        eVar.L0(this.f13801h.f13787f);
        eVar.K0(this.f13801h.f13789h);
        eVar.A0(this.f13801h.f13788g);
    }

    public void c() {
        d(this.f13798e);
        this.f13802i.clear();
        m.f13821h = 0;
        i(this.f13794a.f13402e, 0, this.f13802i);
        i(this.f13794a.f13404f, 1, this.f13802i);
        this.f13795b = false;
    }

    public void d(ArrayList<p> arrayList) {
        arrayList.clear();
        this.f13797d.f13402e.f();
        this.f13797d.f13404f.f();
        arrayList.add(this.f13797d.f13402e);
        arrayList.add(this.f13797d.f13404f);
        Iterator<p1.e> it = this.f13797d.L0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            p1.e next = it.next();
            if (next instanceof h) {
                arrayList.add(new j(next));
            } else {
                if (next.i0()) {
                    if (next.f13398c == null) {
                        next.f13398c = new c(next, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f13398c);
                } else {
                    arrayList.add(next.f13402e);
                }
                if (next.k0()) {
                    if (next.f13400d == null) {
                        next.f13400d = new c(next, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f13400d);
                } else {
                    arrayList.add(next.f13404f);
                }
                if (next instanceof j) {
                    arrayList.add(new k(next));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<p> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next().f();
        }
        Iterator<p> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            p next2 = it3.next();
            if (next2.f13848b != this.f13797d) {
                next2.d();
            }
        }
    }

    public boolean f(boolean z10) {
        boolean z11;
        boolean z12 = true;
        boolean z13 = z10 & true;
        if (this.f13795b || this.f13796c) {
            Iterator<p1.e> it = this.f13794a.L0.iterator();
            while (it.hasNext()) {
                p1.e next = it.next();
                next.n();
                next.f13394a = false;
                next.f13402e.r();
                next.f13404f.q();
            }
            this.f13794a.n();
            f fVar = this.f13794a;
            fVar.f13394a = false;
            fVar.f13402e.r();
            this.f13794a.f13404f.q();
            this.f13796c = false;
        }
        if (b(this.f13797d)) {
            return false;
        }
        this.f13794a.m1(0);
        this.f13794a.n1(0);
        e.b u10 = this.f13794a.u(0);
        e.b u11 = this.f13794a.u(1);
        if (this.f13795b) {
            c();
        }
        int X = this.f13794a.X();
        int Y = this.f13794a.Y();
        this.f13794a.f13402e.f13854h.d(X);
        this.f13794a.f13404f.f13854h.d(Y);
        m();
        e.b bVar = e.b.WRAP_CONTENT;
        if (u10 == bVar || u11 == bVar) {
            if (z13) {
                Iterator<p> it2 = this.f13798e.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!it2.next().m()) {
                            z13 = false;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (z13 && u10 == e.b.WRAP_CONTENT) {
                this.f13794a.P0(e.b.FIXED);
                f fVar2 = this.f13794a;
                fVar2.k1(e(fVar2, 0));
                f fVar3 = this.f13794a;
                fVar3.f13402e.f13851e.d(fVar3.W());
            }
            if (z13 && u11 == e.b.WRAP_CONTENT) {
                this.f13794a.g1(e.b.FIXED);
                f fVar4 = this.f13794a;
                fVar4.L0(e(fVar4, 1));
                f fVar5 = this.f13794a;
                fVar5.f13404f.f13851e.d(fVar5.x());
            }
        }
        f fVar6 = this.f13794a;
        e.b bVar2 = fVar6.Z[0];
        e.b bVar3 = e.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == e.b.MATCH_PARENT) {
            int W = fVar6.W() + X;
            this.f13794a.f13402e.f13855i.d(W);
            this.f13794a.f13402e.f13851e.d(W - X);
            m();
            f fVar7 = this.f13794a;
            e.b bVar4 = fVar7.Z[1];
            if (bVar4 == bVar3 || bVar4 == e.b.MATCH_PARENT) {
                int x10 = fVar7.x() + Y;
                this.f13794a.f13404f.f13855i.d(x10);
                this.f13794a.f13404f.f13851e.d(x10 - Y);
            }
            m();
            z11 = true;
        } else {
            z11 = false;
        }
        Iterator<p> it3 = this.f13798e.iterator();
        while (it3.hasNext()) {
            p next2 = it3.next();
            if (next2.f13848b != this.f13794a || next2.f13853g) {
                next2.e();
            }
        }
        Iterator<p> it4 = this.f13798e.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            p next3 = it4.next();
            if ((z11 || next3.f13848b != this.f13794a) && (!next3.f13854h.f13812j || ((!next3.f13855i.f13812j && !(next3 instanceof j)) || (!next3.f13851e.f13812j && !(next3 instanceof c) && !(next3 instanceof j))))) {
                z12 = false;
            }
        }
        z12 = false;
        this.f13794a.P0(u10);
        this.f13794a.g1(u11);
        return z12;
    }

    public boolean g(boolean z10) {
        if (this.f13795b) {
            Iterator<p1.e> it = this.f13794a.L0.iterator();
            while (it.hasNext()) {
                p1.e next = it.next();
                next.n();
                next.f13394a = false;
                l lVar = next.f13402e;
                lVar.f13851e.f13812j = false;
                lVar.f13853g = false;
                lVar.r();
                n nVar = next.f13404f;
                nVar.f13851e.f13812j = false;
                nVar.f13853g = false;
                nVar.q();
            }
            this.f13794a.n();
            f fVar = this.f13794a;
            fVar.f13394a = false;
            l lVar2 = fVar.f13402e;
            lVar2.f13851e.f13812j = false;
            lVar2.f13853g = false;
            lVar2.r();
            n nVar2 = this.f13794a.f13404f;
            nVar2.f13851e.f13812j = false;
            nVar2.f13853g = false;
            nVar2.q();
            c();
        }
        if (b(this.f13797d)) {
            return false;
        }
        this.f13794a.m1(0);
        this.f13794a.n1(0);
        this.f13794a.f13402e.f13854h.d(0);
        this.f13794a.f13404f.f13854h.d(0);
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0111  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x013f A[EDGE_INSN: B:76:0x013f->B:62:0x013f ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean h(boolean r10, int r11) {
        /*
            r9 = this;
            r0 = 1
            r10 = r10 & r0
            p1.f r1 = r9.f13794a
            r2 = 0
            p1.e$b r1 = r1.u(r2)
            p1.f r3 = r9.f13794a
            p1.e$b r3 = r3.u(r0)
            p1.f r4 = r9.f13794a
            int r4 = r4.X()
            p1.f r5 = r9.f13794a
            int r5 = r5.Y()
            if (r10 == 0) goto L_0x0089
            p1.e$b r6 = p1.e.b.WRAP_CONTENT
            if (r1 == r6) goto L_0x0023
            if (r3 != r6) goto L_0x0089
        L_0x0023:
            java.util.ArrayList<q1.p> r6 = r9.f13798e
            java.util.Iterator r6 = r6.iterator()
        L_0x0029:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0040
            java.lang.Object r7 = r6.next()
            q1.p r7 = (q1.p) r7
            int r8 = r7.f13852f
            if (r8 != r11) goto L_0x0029
            boolean r7 = r7.m()
            if (r7 != 0) goto L_0x0029
            r10 = 0
        L_0x0040:
            if (r11 != 0) goto L_0x0066
            if (r10 == 0) goto L_0x0089
            p1.e$b r10 = p1.e.b.WRAP_CONTENT
            if (r1 != r10) goto L_0x0089
            p1.f r10 = r9.f13794a
            p1.e$b r6 = p1.e.b.FIXED
            r10.P0(r6)
            p1.f r10 = r9.f13794a
            int r6 = r9.e(r10, r2)
            r10.k1(r6)
            p1.f r10 = r9.f13794a
            q1.l r6 = r10.f13402e
            q1.g r6 = r6.f13851e
            int r10 = r10.W()
            r6.d(r10)
            goto L_0x0089
        L_0x0066:
            if (r10 == 0) goto L_0x0089
            p1.e$b r10 = p1.e.b.WRAP_CONTENT
            if (r3 != r10) goto L_0x0089
            p1.f r10 = r9.f13794a
            p1.e$b r6 = p1.e.b.FIXED
            r10.g1(r6)
            p1.f r10 = r9.f13794a
            int r6 = r9.e(r10, r0)
            r10.L0(r6)
            p1.f r10 = r9.f13794a
            q1.n r6 = r10.f13404f
            q1.g r6 = r6.f13851e
            int r10 = r10.x()
            r6.d(r10)
        L_0x0089:
            if (r11 != 0) goto L_0x00b2
            p1.f r10 = r9.f13794a
            p1.e$b[] r5 = r10.Z
            r5 = r5[r2]
            p1.e$b r6 = p1.e.b.FIXED
            if (r5 == r6) goto L_0x0099
            p1.e$b r6 = p1.e.b.MATCH_PARENT
            if (r5 != r6) goto L_0x00c1
        L_0x0099:
            int r10 = r10.W()
            int r10 = r10 + r4
            p1.f r5 = r9.f13794a
            q1.l r5 = r5.f13402e
            q1.f r5 = r5.f13855i
            r5.d(r10)
            p1.f r5 = r9.f13794a
            q1.l r5 = r5.f13402e
            q1.g r5 = r5.f13851e
            int r10 = r10 - r4
            r5.d(r10)
            goto L_0x00db
        L_0x00b2:
            p1.f r10 = r9.f13794a
            p1.e$b[] r4 = r10.Z
            r4 = r4[r0]
            p1.e$b r6 = p1.e.b.FIXED
            if (r4 == r6) goto L_0x00c3
            p1.e$b r6 = p1.e.b.MATCH_PARENT
            if (r4 != r6) goto L_0x00c1
            goto L_0x00c3
        L_0x00c1:
            r10 = 0
            goto L_0x00dc
        L_0x00c3:
            int r10 = r10.x()
            int r10 = r10 + r5
            p1.f r4 = r9.f13794a
            q1.n r4 = r4.f13404f
            q1.f r4 = r4.f13855i
            r4.d(r10)
            p1.f r4 = r9.f13794a
            q1.n r4 = r4.f13404f
            q1.g r4 = r4.f13851e
            int r10 = r10 - r5
            r4.d(r10)
        L_0x00db:
            r10 = 1
        L_0x00dc:
            r9.m()
            java.util.ArrayList<q1.p> r4 = r9.f13798e
            java.util.Iterator r4 = r4.iterator()
        L_0x00e5:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0105
            java.lang.Object r5 = r4.next()
            q1.p r5 = (q1.p) r5
            int r6 = r5.f13852f
            if (r6 == r11) goto L_0x00f6
            goto L_0x00e5
        L_0x00f6:
            p1.e r6 = r5.f13848b
            p1.f r7 = r9.f13794a
            if (r6 != r7) goto L_0x0101
            boolean r6 = r5.f13853g
            if (r6 != 0) goto L_0x0101
            goto L_0x00e5
        L_0x0101:
            r5.e()
            goto L_0x00e5
        L_0x0105:
            java.util.ArrayList<q1.p> r4 = r9.f13798e
            java.util.Iterator r4 = r4.iterator()
        L_0x010b:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x013f
            java.lang.Object r5 = r4.next()
            q1.p r5 = (q1.p) r5
            int r6 = r5.f13852f
            if (r6 == r11) goto L_0x011c
            goto L_0x010b
        L_0x011c:
            if (r10 != 0) goto L_0x0125
            p1.e r6 = r5.f13848b
            p1.f r7 = r9.f13794a
            if (r6 != r7) goto L_0x0125
            goto L_0x010b
        L_0x0125:
            q1.f r6 = r5.f13854h
            boolean r6 = r6.f13812j
            if (r6 != 0) goto L_0x012d
        L_0x012b:
            r0 = 0
            goto L_0x013f
        L_0x012d:
            q1.f r6 = r5.f13855i
            boolean r6 = r6.f13812j
            if (r6 != 0) goto L_0x0134
            goto L_0x012b
        L_0x0134:
            boolean r6 = r5 instanceof q1.c
            if (r6 != 0) goto L_0x010b
            q1.g r5 = r5.f13851e
            boolean r5 = r5.f13812j
            if (r5 != 0) goto L_0x010b
            goto L_0x012b
        L_0x013f:
            p1.f r10 = r9.f13794a
            r10.P0(r1)
            p1.f r10 = r9.f13794a
            r10.g1(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: q1.e.h(boolean, int):boolean");
    }

    public void j() {
        this.f13795b = true;
    }

    public void k() {
        this.f13796c = true;
    }

    public void m() {
        boolean z10;
        g gVar;
        Iterator<p1.e> it = this.f13794a.L0.iterator();
        while (it.hasNext()) {
            p1.e next = it.next();
            if (!next.f13394a) {
                e.b[] bVarArr = next.Z;
                boolean z11 = false;
                e.b bVar = bVarArr[0];
                e.b bVar2 = bVarArr[1];
                int i10 = next.f13438w;
                int i11 = next.f13440x;
                e.b bVar3 = e.b.WRAP_CONTENT;
                if (bVar == bVar3 || (bVar == e.b.MATCH_CONSTRAINT && i10 == 1)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (bVar2 == bVar3 || (bVar2 == e.b.MATCH_CONSTRAINT && i11 == 1)) {
                    z11 = true;
                }
                g gVar2 = next.f13402e.f13851e;
                boolean z12 = gVar2.f13812j;
                g gVar3 = next.f13404f.f13851e;
                boolean z13 = gVar3.f13812j;
                if (z12 && z13) {
                    e.b bVar4 = e.b.FIXED;
                    l(next, bVar4, gVar2.f13809g, bVar4, gVar3.f13809g);
                    next.f13394a = true;
                } else if (z12 && z11) {
                    e.b bVar5 = e.b.FIXED;
                    int i12 = gVar2.f13809g;
                    l(next, bVar5, i12, bVar3, gVar3.f13809g);
                    if (bVar2 == e.b.MATCH_CONSTRAINT) {
                        next.f13404f.f13851e.f13815m = next.x();
                    } else {
                        next.f13404f.f13851e.d(next.x());
                        next.f13394a = true;
                    }
                } else if (z13 && z10) {
                    int i13 = gVar2.f13809g;
                    l(next, bVar3, i13, e.b.FIXED, gVar3.f13809g);
                    if (bVar == e.b.MATCH_CONSTRAINT) {
                        next.f13402e.f13851e.f13815m = next.W();
                    } else {
                        next.f13402e.f13851e.d(next.W());
                        next.f13394a = true;
                    }
                }
                if (next.f13394a && (gVar = next.f13404f.f13830l) != null) {
                    gVar.d(next.p());
                }
            }
        }
    }

    public void n(b.C0191b bVar) {
        this.f13800g = bVar;
    }
}
