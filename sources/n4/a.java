package n4;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import l4.e;
import l4.j0;
import l4.o0;
import o4.a;
import o4.c;
import o4.f;
import o4.q;
import r4.d;
import s4.s;
import x4.k;
import x4.l;

public abstract class a implements a.b, k, e {

    /* renamed from: a  reason: collision with root package name */
    private final PathMeasure f12639a = new PathMeasure();

    /* renamed from: b  reason: collision with root package name */
    private final Path f12640b = new Path();

    /* renamed from: c  reason: collision with root package name */
    private final Path f12641c = new Path();

    /* renamed from: d  reason: collision with root package name */
    private final RectF f12642d = new RectF();

    /* renamed from: e  reason: collision with root package name */
    private final j0 f12643e;

    /* renamed from: f  reason: collision with root package name */
    protected final t4.b f12644f;

    /* renamed from: g  reason: collision with root package name */
    private final List<b> f12645g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private final float[] f12646h;

    /* renamed from: i  reason: collision with root package name */
    final Paint f12647i;

    /* renamed from: j  reason: collision with root package name */
    private final o4.a<?, Float> f12648j;

    /* renamed from: k  reason: collision with root package name */
    private final o4.a<?, Integer> f12649k;

    /* renamed from: l  reason: collision with root package name */
    private final List<o4.a<?, Float>> f12650l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private final o4.a<?, Float> f12651m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private o4.a<ColorFilter, ColorFilter> f12652n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private o4.a<Float, Float> f12653o;

    /* renamed from: p  reason: collision with root package name */
    float f12654p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private c f12655q;

    private static final class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final List<m> f12656a;
        /* access modifiers changed from: private */
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        public final u f12657b;

        private b(@Nullable u uVar) {
            this.f12656a = new ArrayList();
            this.f12657b = uVar;
        }
    }

    a(j0 j0Var, t4.b bVar, Paint.Cap cap, Paint.Join join, float f10, d dVar, r4.b bVar2, List<r4.b> list, r4.b bVar3) {
        m4.a aVar = new m4.a(1);
        this.f12647i = aVar;
        this.f12654p = 0.0f;
        this.f12643e = j0Var;
        this.f12644f = bVar;
        aVar.setStyle(Paint.Style.STROKE);
        aVar.setStrokeCap(cap);
        aVar.setStrokeJoin(join);
        aVar.setStrokeMiter(f10);
        this.f12649k = dVar.a();
        this.f12648j = bVar2.a();
        if (bVar3 == null) {
            this.f12651m = null;
        } else {
            this.f12651m = bVar3.a();
        }
        this.f12650l = new ArrayList(list.size());
        this.f12646h = new float[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f12650l.add(list.get(i10).a());
        }
        bVar.i(this.f12649k);
        bVar.i(this.f12648j);
        for (int i11 = 0; i11 < this.f12650l.size(); i11++) {
            bVar.i(this.f12650l.get(i11));
        }
        o4.a<?, Float> aVar2 = this.f12651m;
        if (aVar2 != null) {
            bVar.i(aVar2);
        }
        this.f12649k.a(this);
        this.f12648j.a(this);
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.f12650l.get(i12).a(this);
        }
        o4.a<?, Float> aVar3 = this.f12651m;
        if (aVar3 != null) {
            aVar3.a(this);
        }
        if (bVar.v() != null) {
            o4.a<Float, Float> a10 = bVar.v().a().a();
            this.f12653o = a10;
            a10.a(this);
            bVar.i(this.f12653o);
        }
        if (bVar.x() != null) {
            this.f12655q = new c(this, bVar, bVar.x());
        }
    }

    private void f(Matrix matrix) {
        float f10;
        e.b("StrokeContent#applyDashPattern");
        if (this.f12650l.isEmpty()) {
            e.c("StrokeContent#applyDashPattern");
            return;
        }
        float g10 = l.g(matrix);
        for (int i10 = 0; i10 < this.f12650l.size(); i10++) {
            this.f12646h[i10] = ((Float) this.f12650l.get(i10).h()).floatValue();
            if (i10 % 2 == 0) {
                float[] fArr = this.f12646h;
                if (fArr[i10] < 1.0f) {
                    fArr[i10] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f12646h;
                if (fArr2[i10] < 0.1f) {
                    fArr2[i10] = 0.1f;
                }
            }
            float[] fArr3 = this.f12646h;
            fArr3[i10] = fArr3[i10] * g10;
        }
        o4.a<?, Float> aVar = this.f12651m;
        if (aVar == null) {
            f10 = 0.0f;
        } else {
            f10 = g10 * aVar.h().floatValue();
        }
        this.f12647i.setPathEffect(new DashPathEffect(this.f12646h, f10));
        e.c("StrokeContent#applyDashPattern");
    }

    private void i(Canvas canvas, b bVar, Matrix matrix) {
        float f10;
        float f11;
        float f12;
        Canvas canvas2 = canvas;
        Matrix matrix2 = matrix;
        e.b("StrokeContent#applyTrimPath");
        if (bVar.f12657b == null) {
            e.c("StrokeContent#applyTrimPath");
            return;
        }
        this.f12640b.reset();
        for (int size = bVar.f12656a.size() - 1; size >= 0; size--) {
            this.f12640b.addPath(((m) bVar.f12656a.get(size)).getPath(), matrix2);
        }
        float floatValue = bVar.f12657b.i().h().floatValue() / 100.0f;
        float floatValue2 = bVar.f12657b.d().h().floatValue() / 100.0f;
        float floatValue3 = bVar.f12657b.f().h().floatValue() / 360.0f;
        if (floatValue >= 0.01f || floatValue2 <= 0.99f) {
            this.f12639a.setPath(this.f12640b, false);
            float length = this.f12639a.getLength();
            while (this.f12639a.nextContour()) {
                length += this.f12639a.getLength();
            }
            float f13 = floatValue3 * length;
            float f14 = (floatValue * length) + f13;
            float min = Math.min((floatValue2 * length) + f13, (f14 + length) - 1.0f);
            float f15 = 0.0f;
            for (int size2 = bVar.f12656a.size() - 1; size2 >= 0; size2--) {
                this.f12641c.set(((m) bVar.f12656a.get(size2)).getPath());
                this.f12641c.transform(matrix2);
                this.f12639a.setPath(this.f12641c, false);
                float length2 = this.f12639a.getLength();
                if (min > length) {
                    float f16 = min - length;
                    if (f16 < f15 + length2 && f15 < f16) {
                        if (f14 > length) {
                            f12 = (f14 - length) / length2;
                        } else {
                            f12 = 0.0f;
                        }
                        l.a(this.f12641c, f12, Math.min(f16 / length2, 1.0f), 0.0f);
                        canvas2.drawPath(this.f12641c, this.f12647i);
                        f15 += length2;
                    }
                }
                float f17 = f15 + length2;
                if (f17 >= f14 && f15 <= min) {
                    if (f17 > min || f14 >= f15) {
                        if (f14 < f15) {
                            f10 = 0.0f;
                        } else {
                            f10 = (f14 - f15) / length2;
                        }
                        if (min > f17) {
                            f11 = 1.0f;
                        } else {
                            f11 = (min - f15) / length2;
                        }
                        l.a(this.f12641c, f10, f11, 0.0f);
                        canvas2.drawPath(this.f12641c, this.f12647i);
                    } else {
                        canvas2.drawPath(this.f12641c, this.f12647i);
                    }
                }
                f15 += length2;
            }
            e.c("StrokeContent#applyTrimPath");
            return;
        }
        canvas2.drawPath(this.f12640b, this.f12647i);
        e.c("StrokeContent#applyTrimPath");
    }

    public void a() {
        this.f12643e.invalidateSelf();
    }

    public void b(List<c> list, List<c> list2) {
        u uVar = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            c cVar = list.get(size);
            if (cVar instanceof u) {
                u uVar2 = (u) cVar;
                if (uVar2.j() == s.a.INDIVIDUALLY) {
                    uVar = uVar2;
                }
            }
        }
        if (uVar != null) {
            uVar.c(this);
        }
        b bVar = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            c cVar2 = list2.get(size2);
            if (cVar2 instanceof u) {
                u uVar3 = (u) cVar2;
                if (uVar3.j() == s.a.INDIVIDUALLY) {
                    if (bVar != null) {
                        this.f12645g.add(bVar);
                    }
                    bVar = new b(uVar3);
                    uVar3.c(this);
                }
            }
            if (cVar2 instanceof m) {
                if (bVar == null) {
                    bVar = new b(uVar);
                }
                bVar.f12656a.add((m) cVar2);
            }
        }
        if (bVar != null) {
            this.f12645g.add(bVar);
        }
    }

    public void c(q4.e eVar, int i10, List<q4.e> list, q4.e eVar2) {
        k.k(eVar, i10, list, eVar2, this);
    }

    public <T> void d(T t10, @Nullable y4.c<T> cVar) {
        c cVar2;
        c cVar3;
        c cVar4;
        c cVar5;
        c cVar6;
        if (t10 == o0.f12031d) {
            this.f12649k.n(cVar);
        } else if (t10 == o0.f12046s) {
            this.f12648j.n(cVar);
        } else if (t10 == o0.K) {
            o4.a<ColorFilter, ColorFilter> aVar = this.f12652n;
            if (aVar != null) {
                this.f12644f.G(aVar);
            }
            if (cVar == null) {
                this.f12652n = null;
                return;
            }
            q qVar = new q(cVar);
            this.f12652n = qVar;
            qVar.a(this);
            this.f12644f.i(this.f12652n);
        } else if (t10 == o0.f12037j) {
            o4.a<Float, Float> aVar2 = this.f12653o;
            if (aVar2 != null) {
                aVar2.n(cVar);
                return;
            }
            q qVar2 = new q(cVar);
            this.f12653o = qVar2;
            qVar2.a(this);
            this.f12644f.i(this.f12653o);
        } else if (t10 == o0.f12032e && (cVar6 = this.f12655q) != null) {
            cVar6.c(cVar);
        } else if (t10 == o0.G && (cVar5 = this.f12655q) != null) {
            cVar5.f(cVar);
        } else if (t10 == o0.H && (cVar4 = this.f12655q) != null) {
            cVar4.d(cVar);
        } else if (t10 == o0.I && (cVar3 = this.f12655q) != null) {
            cVar3.e(cVar);
        } else if (t10 == o0.J && (cVar2 = this.f12655q) != null) {
            cVar2.g(cVar);
        }
    }

    public void e(RectF rectF, Matrix matrix, boolean z10) {
        e.b("StrokeContent#getBounds");
        this.f12640b.reset();
        for (int i10 = 0; i10 < this.f12645g.size(); i10++) {
            b bVar = this.f12645g.get(i10);
            for (int i11 = 0; i11 < bVar.f12656a.size(); i11++) {
                this.f12640b.addPath(((m) bVar.f12656a.get(i11)).getPath(), matrix);
            }
        }
        this.f12640b.computeBounds(this.f12642d, false);
        float p10 = ((o4.d) this.f12648j).p();
        RectF rectF2 = this.f12642d;
        float f10 = p10 / 2.0f;
        rectF2.set(rectF2.left - f10, rectF2.top - f10, rectF2.right + f10, rectF2.bottom + f10);
        rectF.set(this.f12642d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        e.c("StrokeContent#getBounds");
    }

    public void g(Canvas canvas, Matrix matrix, int i10) {
        e.b("StrokeContent#draw");
        if (l.h(matrix)) {
            e.c("StrokeContent#draw");
            return;
        }
        this.f12647i.setAlpha(k.c((int) ((((((float) i10) / 255.0f) * ((float) ((f) this.f12649k).p())) / 100.0f) * 255.0f), 0, 255));
        this.f12647i.setStrokeWidth(((o4.d) this.f12648j).p() * l.g(matrix));
        if (this.f12647i.getStrokeWidth() <= 0.0f) {
            e.c("StrokeContent#draw");
            return;
        }
        f(matrix);
        o4.a<ColorFilter, ColorFilter> aVar = this.f12652n;
        if (aVar != null) {
            this.f12647i.setColorFilter(aVar.h());
        }
        o4.a<Float, Float> aVar2 = this.f12653o;
        if (aVar2 != null) {
            float floatValue = aVar2.h().floatValue();
            if (floatValue == 0.0f) {
                this.f12647i.setMaskFilter((MaskFilter) null);
            } else if (floatValue != this.f12654p) {
                this.f12647i.setMaskFilter(this.f12644f.w(floatValue));
            }
            this.f12654p = floatValue;
        }
        c cVar = this.f12655q;
        if (cVar != null) {
            cVar.b(this.f12647i);
        }
        for (int i11 = 0; i11 < this.f12645g.size(); i11++) {
            b bVar = this.f12645g.get(i11);
            if (bVar.f12657b != null) {
                i(canvas, bVar, matrix);
            } else {
                e.b("StrokeContent#buildPath");
                this.f12640b.reset();
                for (int size = bVar.f12656a.size() - 1; size >= 0; size--) {
                    this.f12640b.addPath(((m) bVar.f12656a.get(size)).getPath(), matrix);
                }
                e.c("StrokeContent#buildPath");
                e.b("StrokeContent#drawPath");
                canvas.drawPath(this.f12640b, this.f12647i);
                e.c("StrokeContent#drawPath");
            }
        }
        e.c("StrokeContent#draw");
    }
}
