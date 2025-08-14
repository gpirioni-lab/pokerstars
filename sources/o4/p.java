package o4;

import android.graphics.Matrix;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import java.util.Collections;
import l4.o0;
import o4.a;
import r4.l;
import t4.b;
import y4.c;
import y4.d;

public class p {

    /* renamed from: a  reason: collision with root package name */
    private final Matrix f13222a = new Matrix();

    /* renamed from: b  reason: collision with root package name */
    private final Matrix f13223b;

    /* renamed from: c  reason: collision with root package name */
    private final Matrix f13224c;

    /* renamed from: d  reason: collision with root package name */
    private final Matrix f13225d;

    /* renamed from: e  reason: collision with root package name */
    private final float[] f13226e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private a<PointF, PointF> f13227f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private a<?, PointF> f13228g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private a<d, d> f13229h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private a<Float, Float> f13230i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private a<Integer, Integer> f13231j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private d f13232k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private d f13233l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private a<?, Float> f13234m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private a<?, Float> f13235n;

    public p(l lVar) {
        a<PointF, PointF> aVar;
        a<PointF, PointF> aVar2;
        a<d, d> aVar3;
        a<Float, Float> aVar4;
        d dVar;
        d dVar2;
        if (lVar.c() == null) {
            aVar = null;
        } else {
            aVar = lVar.c().a();
        }
        this.f13227f = aVar;
        if (lVar.f() == null) {
            aVar2 = null;
        } else {
            aVar2 = lVar.f().a();
        }
        this.f13228g = aVar2;
        if (lVar.h() == null) {
            aVar3 = null;
        } else {
            aVar3 = lVar.h().a();
        }
        this.f13229h = aVar3;
        if (lVar.g() == null) {
            aVar4 = null;
        } else {
            aVar4 = lVar.g().a();
        }
        this.f13230i = aVar4;
        if (lVar.i() == null) {
            dVar = null;
        } else {
            dVar = (d) lVar.i().a();
        }
        this.f13232k = dVar;
        if (dVar != null) {
            this.f13223b = new Matrix();
            this.f13224c = new Matrix();
            this.f13225d = new Matrix();
            this.f13226e = new float[9];
        } else {
            this.f13223b = null;
            this.f13224c = null;
            this.f13225d = null;
            this.f13226e = null;
        }
        if (lVar.j() == null) {
            dVar2 = null;
        } else {
            dVar2 = (d) lVar.j().a();
        }
        this.f13233l = dVar2;
        if (lVar.e() != null) {
            this.f13231j = lVar.e().a();
        }
        if (lVar.k() != null) {
            this.f13234m = lVar.k().a();
        } else {
            this.f13234m = null;
        }
        if (lVar.d() != null) {
            this.f13235n = lVar.d().a();
        } else {
            this.f13235n = null;
        }
    }

    private void d() {
        for (int i10 = 0; i10 < 9; i10++) {
            this.f13226e[i10] = 0.0f;
        }
    }

    public void a(b bVar) {
        bVar.i(this.f13231j);
        bVar.i(this.f13234m);
        bVar.i(this.f13235n);
        bVar.i(this.f13227f);
        bVar.i(this.f13228g);
        bVar.i(this.f13229h);
        bVar.i(this.f13230i);
        bVar.i(this.f13232k);
        bVar.i(this.f13233l);
    }

    public void b(a.b bVar) {
        a<Integer, Integer> aVar = this.f13231j;
        if (aVar != null) {
            aVar.a(bVar);
        }
        a<?, Float> aVar2 = this.f13234m;
        if (aVar2 != null) {
            aVar2.a(bVar);
        }
        a<?, Float> aVar3 = this.f13235n;
        if (aVar3 != null) {
            aVar3.a(bVar);
        }
        a<PointF, PointF> aVar4 = this.f13227f;
        if (aVar4 != null) {
            aVar4.a(bVar);
        }
        a<?, PointF> aVar5 = this.f13228g;
        if (aVar5 != null) {
            aVar5.a(bVar);
        }
        a<d, d> aVar6 = this.f13229h;
        if (aVar6 != null) {
            aVar6.a(bVar);
        }
        a<Float, Float> aVar7 = this.f13230i;
        if (aVar7 != null) {
            aVar7.a(bVar);
        }
        d dVar = this.f13232k;
        if (dVar != null) {
            dVar.a(bVar);
        }
        d dVar2 = this.f13233l;
        if (dVar2 != null) {
            dVar2.a(bVar);
        }
    }

    public <T> boolean c(T t10, @Nullable c<T> cVar) {
        if (t10 == o0.f12033f) {
            a<PointF, PointF> aVar = this.f13227f;
            if (aVar == null) {
                this.f13227f = new q(cVar, new PointF());
                return true;
            }
            aVar.n(cVar);
            return true;
        } else if (t10 == o0.f12034g) {
            a<?, PointF> aVar2 = this.f13228g;
            if (aVar2 == null) {
                this.f13228g = new q(cVar, new PointF());
                return true;
            }
            aVar2.n(cVar);
            return true;
        } else {
            if (t10 == o0.f12035h) {
                a<?, PointF> aVar3 = this.f13228g;
                if (aVar3 instanceof n) {
                    ((n) aVar3).r(cVar);
                    return true;
                }
            }
            if (t10 == o0.f12036i) {
                a<?, PointF> aVar4 = this.f13228g;
                if (aVar4 instanceof n) {
                    ((n) aVar4).s(cVar);
                    return true;
                }
            }
            if (t10 == o0.f12042o) {
                a<d, d> aVar5 = this.f13229h;
                if (aVar5 == null) {
                    this.f13229h = new q(cVar, new d());
                    return true;
                }
                aVar5.n(cVar);
                return true;
            } else if (t10 == o0.f12043p) {
                a<Float, Float> aVar6 = this.f13230i;
                if (aVar6 == null) {
                    this.f13230i = new q(cVar, Float.valueOf(0.0f));
                    return true;
                }
                aVar6.n(cVar);
                return true;
            } else if (t10 == o0.f12030c) {
                a<Integer, Integer> aVar7 = this.f13231j;
                if (aVar7 == null) {
                    this.f13231j = new q(cVar, 100);
                    return true;
                }
                aVar7.n(cVar);
                return true;
            } else if (t10 == o0.C) {
                a<?, Float> aVar8 = this.f13234m;
                if (aVar8 == null) {
                    this.f13234m = new q(cVar, Float.valueOf(100.0f));
                    return true;
                }
                aVar8.n(cVar);
                return true;
            } else if (t10 == o0.D) {
                a<?, Float> aVar9 = this.f13235n;
                if (aVar9 == null) {
                    this.f13235n = new q(cVar, Float.valueOf(100.0f));
                    return true;
                }
                aVar9.n(cVar);
                return true;
            } else if (t10 == o0.f12044q) {
                if (this.f13232k == null) {
                    this.f13232k = new d(Collections.singletonList(new y4.a(Float.valueOf(0.0f))));
                }
                this.f13232k.n(cVar);
                return true;
            } else if (t10 != o0.f12045r) {
                return false;
            } else {
                if (this.f13233l == null) {
                    this.f13233l = new d(Collections.singletonList(new y4.a(Float.valueOf(0.0f))));
                }
                this.f13233l.n(cVar);
                return true;
            }
        }
    }

    @Nullable
    public a<?, Float> e() {
        return this.f13235n;
    }

    public Matrix f() {
        PointF h10;
        float f10;
        float f11;
        float f12;
        PointF h11;
        this.f13222a.reset();
        a<?, PointF> aVar = this.f13228g;
        if (!(aVar == null || (h11 = aVar.h()) == null)) {
            float f13 = h11.x;
            if (!(f13 == 0.0f && h11.y == 0.0f)) {
                this.f13222a.preTranslate(f13, h11.y);
            }
        }
        a<Float, Float> aVar2 = this.f13230i;
        if (aVar2 != null) {
            if (aVar2 instanceof q) {
                f12 = aVar2.h().floatValue();
            } else {
                f12 = ((d) aVar2).p();
            }
            if (f12 != 0.0f) {
                this.f13222a.preRotate(f12);
            }
        }
        d dVar = this.f13232k;
        if (dVar != null) {
            d dVar2 = this.f13233l;
            if (dVar2 == null) {
                f10 = 0.0f;
            } else {
                f10 = (float) Math.cos(Math.toRadians((double) ((-dVar2.p()) + 90.0f)));
            }
            d dVar3 = this.f13233l;
            if (dVar3 == null) {
                f11 = 1.0f;
            } else {
                f11 = (float) Math.sin(Math.toRadians((double) ((-dVar3.p()) + 90.0f)));
            }
            float tan = (float) Math.tan(Math.toRadians((double) dVar.p()));
            d();
            float[] fArr = this.f13226e;
            fArr[0] = f10;
            fArr[1] = f11;
            float f14 = -f11;
            fArr[3] = f14;
            fArr[4] = f10;
            fArr[8] = 1.0f;
            this.f13223b.setValues(fArr);
            d();
            float[] fArr2 = this.f13226e;
            fArr2[0] = 1.0f;
            fArr2[3] = tan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f13224c.setValues(fArr2);
            d();
            float[] fArr3 = this.f13226e;
            fArr3[0] = f10;
            fArr3[1] = f14;
            fArr3[3] = f11;
            fArr3[4] = f10;
            fArr3[8] = 1.0f;
            this.f13225d.setValues(fArr3);
            this.f13224c.preConcat(this.f13223b);
            this.f13225d.preConcat(this.f13224c);
            this.f13222a.preConcat(this.f13225d);
        }
        a<d, d> aVar3 = this.f13229h;
        if (aVar3 != null) {
            d h12 = aVar3.h();
            if (!(h12.b() == 1.0f && h12.c() == 1.0f)) {
                this.f13222a.preScale(h12.b(), h12.c());
            }
        }
        a<PointF, PointF> aVar4 = this.f13227f;
        if (!(aVar4 == null || (((h10 = aVar4.h()) == null || h10.x == 0.0f) && h10.y == 0.0f))) {
            this.f13222a.preTranslate(-h10.x, -h10.y);
        }
        return this.f13222a;
    }

    public Matrix g(float f10) {
        PointF pointF;
        d dVar;
        float f11;
        a<?, PointF> aVar = this.f13228g;
        PointF pointF2 = null;
        if (aVar == null) {
            pointF = null;
        } else {
            pointF = aVar.h();
        }
        a<d, d> aVar2 = this.f13229h;
        if (aVar2 == null) {
            dVar = null;
        } else {
            dVar = aVar2.h();
        }
        this.f13222a.reset();
        if (pointF != null) {
            this.f13222a.preTranslate(pointF.x * f10, pointF.y * f10);
        }
        if (dVar != null) {
            double d10 = (double) f10;
            this.f13222a.preScale((float) Math.pow((double) dVar.b(), d10), (float) Math.pow((double) dVar.c(), d10));
        }
        a<Float, Float> aVar3 = this.f13230i;
        if (aVar3 != null) {
            float floatValue = aVar3.h().floatValue();
            a<PointF, PointF> aVar4 = this.f13227f;
            if (aVar4 != null) {
                pointF2 = aVar4.h();
            }
            Matrix matrix = this.f13222a;
            float f12 = floatValue * f10;
            float f13 = 0.0f;
            if (pointF2 == null) {
                f11 = 0.0f;
            } else {
                f11 = pointF2.x;
            }
            if (pointF2 != null) {
                f13 = pointF2.y;
            }
            matrix.preRotate(f12, f11, f13);
        }
        return this.f13222a;
    }

    @Nullable
    public a<?, Integer> h() {
        return this.f13231j;
    }

    @Nullable
    public a<?, Float> i() {
        return this.f13234m;
    }

    public void j(float f10) {
        a<Integer, Integer> aVar = this.f13231j;
        if (aVar != null) {
            aVar.m(f10);
        }
        a<?, Float> aVar2 = this.f13234m;
        if (aVar2 != null) {
            aVar2.m(f10);
        }
        a<?, Float> aVar3 = this.f13235n;
        if (aVar3 != null) {
            aVar3.m(f10);
        }
        a<PointF, PointF> aVar4 = this.f13227f;
        if (aVar4 != null) {
            aVar4.m(f10);
        }
        a<?, PointF> aVar5 = this.f13228g;
        if (aVar5 != null) {
            aVar5.m(f10);
        }
        a<d, d> aVar6 = this.f13229h;
        if (aVar6 != null) {
            aVar6.m(f10);
        }
        a<Float, Float> aVar7 = this.f13230i;
        if (aVar7 != null) {
            aVar7.m(f10);
        }
        d dVar = this.f13232k;
        if (dVar != null) {
            dVar.m(f10);
        }
        d dVar2 = this.f13233l;
        if (dVar2 != null) {
            dVar2.m(f10);
        }
    }
}
