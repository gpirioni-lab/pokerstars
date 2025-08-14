package q1;

import java.util.ArrayList;
import p1.f;

class m {

    /* renamed from: h  reason: collision with root package name */
    public static int f13821h;

    /* renamed from: a  reason: collision with root package name */
    public int f13822a = 0;

    /* renamed from: b  reason: collision with root package name */
    public boolean f13823b = false;

    /* renamed from: c  reason: collision with root package name */
    p f13824c = null;

    /* renamed from: d  reason: collision with root package name */
    p f13825d = null;

    /* renamed from: e  reason: collision with root package name */
    ArrayList<p> f13826e = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    int f13827f;

    /* renamed from: g  reason: collision with root package name */
    int f13828g;

    public m(p pVar, int i10) {
        int i11 = f13821h;
        this.f13827f = i11;
        f13821h = i11 + 1;
        this.f13824c = pVar;
        this.f13825d = pVar;
        this.f13828g = i10;
    }

    private long c(f fVar, long j10) {
        p pVar = fVar.f13806d;
        if (pVar instanceof k) {
            return j10;
        }
        int size = fVar.f13813k.size();
        long j11 = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = fVar.f13813k.get(i10);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f13806d != pVar) {
                    j11 = Math.min(j11, c(fVar2, ((long) fVar2.f13808f) + j10));
                }
            }
        }
        if (fVar != pVar.f13855i) {
            return j11;
        }
        long j12 = j10 - pVar.j();
        return Math.min(Math.min(j11, c(pVar.f13854h, j12)), j12 - ((long) pVar.f13854h.f13808f));
    }

    private long d(f fVar, long j10) {
        p pVar = fVar.f13806d;
        if (pVar instanceof k) {
            return j10;
        }
        int size = fVar.f13813k.size();
        long j11 = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = fVar.f13813k.get(i10);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f13806d != pVar) {
                    j11 = Math.max(j11, d(fVar2, ((long) fVar2.f13808f) + j10));
                }
            }
        }
        if (fVar != pVar.f13854h) {
            return j11;
        }
        long j12 = j10 + pVar.j();
        return Math.max(Math.max(j11, d(pVar.f13855i, j12)), j12 - ((long) pVar.f13855i.f13808f));
    }

    public void a(p pVar) {
        this.f13826e.add(pVar);
        this.f13825d = pVar;
    }

    public long b(f fVar, int i10) {
        p pVar;
        p pVar2;
        int i11;
        long j10;
        p pVar3 = this.f13824c;
        long j11 = 0;
        if (pVar3 instanceof c) {
            if (((c) pVar3).f13852f != i10) {
                return 0;
            }
        } else if (i10 == 0) {
            if (!(pVar3 instanceof l)) {
                return 0;
            }
        } else if (!(pVar3 instanceof n)) {
            return 0;
        }
        if (i10 == 0) {
            pVar = fVar.f13402e;
        } else {
            pVar = fVar.f13404f;
        }
        f fVar2 = pVar.f13854h;
        if (i10 == 0) {
            pVar2 = fVar.f13402e;
        } else {
            pVar2 = fVar.f13404f;
        }
        f fVar3 = pVar2.f13855i;
        boolean contains = pVar3.f13854h.f13814l.contains(fVar2);
        boolean contains2 = this.f13824c.f13855i.f13814l.contains(fVar3);
        long j12 = this.f13824c.j();
        if (contains && contains2) {
            long d10 = d(this.f13824c.f13854h, 0);
            long c10 = c(this.f13824c.f13855i, 0);
            long j13 = d10 - j12;
            p pVar4 = this.f13824c;
            int i12 = pVar4.f13855i.f13808f;
            if (j13 >= ((long) (-i12))) {
                j13 += (long) i12;
            }
            int i13 = pVar4.f13854h.f13808f;
            long j14 = ((-c10) - j12) - ((long) i13);
            if (j14 >= ((long) i13)) {
                j14 -= (long) i13;
            }
            float q10 = pVar4.f13848b.q(i10);
            if (q10 > 0.0f) {
                j11 = (long) ((((float) j14) / q10) + (((float) j13) / (1.0f - q10)));
            }
            float f10 = (float) j11;
            long j15 = ((long) ((f10 * q10) + 0.5f)) + j12 + ((long) ((f10 * (1.0f - q10)) + 0.5f));
            p pVar5 = this.f13824c;
            j10 = ((long) pVar5.f13854h.f13808f) + j15;
            i11 = pVar5.f13855i.f13808f;
        } else if (contains) {
            f fVar4 = this.f13824c.f13854h;
            return Math.max(d(fVar4, (long) fVar4.f13808f), ((long) this.f13824c.f13854h.f13808f) + j12);
        } else if (contains2) {
            f fVar5 = this.f13824c.f13855i;
            return Math.max(-c(fVar5, (long) fVar5.f13808f), ((long) (-this.f13824c.f13855i.f13808f)) + j12);
        } else {
            p pVar6 = this.f13824c;
            j10 = ((long) pVar6.f13854h.f13808f) + pVar6.j();
            i11 = this.f13824c.f13855i.f13808f;
        }
        return j10 - ((long) i11);
    }
}
