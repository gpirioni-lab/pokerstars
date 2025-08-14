package n4;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.d;
import java.util.ArrayList;
import java.util.List;
import l4.j0;
import l4.k;
import l4.o0;
import o4.a;
import o4.c;
import o4.q;
import s4.e;
import s4.g;
import t4.b;

public class h implements e, a.b, k {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final String f12691a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f12692b;

    /* renamed from: c  reason: collision with root package name */
    private final b f12693c;

    /* renamed from: d  reason: collision with root package name */
    private final d<LinearGradient> f12694d = new d<>();

    /* renamed from: e  reason: collision with root package name */
    private final d<RadialGradient> f12695e = new d<>();

    /* renamed from: f  reason: collision with root package name */
    private final Path f12696f;

    /* renamed from: g  reason: collision with root package name */
    private final Paint f12697g;

    /* renamed from: h  reason: collision with root package name */
    private final RectF f12698h;

    /* renamed from: i  reason: collision with root package name */
    private final List<m> f12699i;

    /* renamed from: j  reason: collision with root package name */
    private final g f12700j;

    /* renamed from: k  reason: collision with root package name */
    private final a<s4.d, s4.d> f12701k;

    /* renamed from: l  reason: collision with root package name */
    private final a<Integer, Integer> f12702l;

    /* renamed from: m  reason: collision with root package name */
    private final a<PointF, PointF> f12703m;

    /* renamed from: n  reason: collision with root package name */
    private final a<PointF, PointF> f12704n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private a<ColorFilter, ColorFilter> f12705o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private q f12706p;

    /* renamed from: q  reason: collision with root package name */
    private final j0 f12707q;

    /* renamed from: r  reason: collision with root package name */
    private final int f12708r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private a<Float, Float> f12709s;

    /* renamed from: t  reason: collision with root package name */
    float f12710t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private c f12711u;

    public h(j0 j0Var, k kVar, b bVar, e eVar) {
        Path path = new Path();
        this.f12696f = path;
        this.f12697g = new m4.a(1);
        this.f12698h = new RectF();
        this.f12699i = new ArrayList();
        this.f12710t = 0.0f;
        this.f12693c = bVar;
        this.f12691a = eVar.f();
        this.f12692b = eVar.i();
        this.f12707q = j0Var;
        this.f12700j = eVar.e();
        path.setFillType(eVar.c());
        this.f12708r = (int) (kVar.d() / 32.0f);
        a<s4.d, s4.d> a10 = eVar.d().a();
        this.f12701k = a10;
        a10.a(this);
        bVar.i(a10);
        a<Integer, Integer> a11 = eVar.g().a();
        this.f12702l = a11;
        a11.a(this);
        bVar.i(a11);
        a<PointF, PointF> a12 = eVar.h().a();
        this.f12703m = a12;
        a12.a(this);
        bVar.i(a12);
        a<PointF, PointF> a13 = eVar.b().a();
        this.f12704n = a13;
        a13.a(this);
        bVar.i(a13);
        if (bVar.v() != null) {
            a<Float, Float> a14 = bVar.v().a().a();
            this.f12709s = a14;
            a14.a(this);
            bVar.i(this.f12709s);
        }
        if (bVar.x() != null) {
            this.f12711u = new c(this, bVar, bVar.x());
        }
    }

    private int[] f(int[] iArr) {
        q qVar = this.f12706p;
        if (qVar != null) {
            Integer[] numArr = (Integer[]) qVar.h();
            int i10 = 0;
            if (iArr.length == numArr.length) {
                while (i10 < iArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i10 < numArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            }
        }
        return iArr;
    }

    private int i() {
        int i10;
        int round = Math.round(this.f12703m.f() * ((float) this.f12708r));
        int round2 = Math.round(this.f12704n.f() * ((float) this.f12708r));
        int round3 = Math.round(this.f12701k.f() * ((float) this.f12708r));
        if (round != 0) {
            i10 = 527 * round;
        } else {
            i10 = 17;
        }
        if (round2 != 0) {
            i10 = i10 * 31 * round2;
        }
        if (round3 != 0) {
            return i10 * 31 * round3;
        }
        return i10;
    }

    private LinearGradient j() {
        long i10 = (long) i();
        LinearGradient h10 = this.f12694d.h(i10);
        if (h10 != null) {
            return h10;
        }
        PointF h11 = this.f12703m.h();
        PointF h12 = this.f12704n.h();
        s4.d h13 = this.f12701k.h();
        LinearGradient linearGradient = new LinearGradient(h11.x, h11.y, h12.x, h12.y, f(h13.c()), h13.d(), Shader.TileMode.CLAMP);
        this.f12694d.m(i10, linearGradient);
        return linearGradient;
    }

    private RadialGradient k() {
        float f10;
        long i10 = (long) i();
        RadialGradient h10 = this.f12695e.h(i10);
        if (h10 != null) {
            return h10;
        }
        PointF h11 = this.f12703m.h();
        PointF h12 = this.f12704n.h();
        s4.d h13 = this.f12701k.h();
        int[] f11 = f(h13.c());
        float[] d10 = h13.d();
        float f12 = h11.x;
        float f13 = h11.y;
        float hypot = (float) Math.hypot((double) (h12.x - f12), (double) (h12.y - f13));
        if (hypot <= 0.0f) {
            f10 = 0.001f;
        } else {
            f10 = hypot;
        }
        RadialGradient radialGradient = new RadialGradient(f12, f13, f10, f11, d10, Shader.TileMode.CLAMP);
        this.f12695e.m(i10, radialGradient);
        return radialGradient;
    }

    public void a() {
        this.f12707q.invalidateSelf();
    }

    public void b(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            c cVar = list2.get(i10);
            if (cVar instanceof m) {
                this.f12699i.add((m) cVar);
            }
        }
    }

    public void c(q4.e eVar, int i10, List<q4.e> list, q4.e eVar2) {
        x4.k.k(eVar, i10, list, eVar2, this);
    }

    public <T> void d(T t10, @Nullable y4.c<T> cVar) {
        c cVar2;
        c cVar3;
        c cVar4;
        c cVar5;
        c cVar6;
        if (t10 == o0.f12031d) {
            this.f12702l.n(cVar);
        } else if (t10 == o0.K) {
            a<ColorFilter, ColorFilter> aVar = this.f12705o;
            if (aVar != null) {
                this.f12693c.G(aVar);
            }
            if (cVar == null) {
                this.f12705o = null;
                return;
            }
            q qVar = new q(cVar);
            this.f12705o = qVar;
            qVar.a(this);
            this.f12693c.i(this.f12705o);
        } else if (t10 == o0.L) {
            q qVar2 = this.f12706p;
            if (qVar2 != null) {
                this.f12693c.G(qVar2);
            }
            if (cVar == null) {
                this.f12706p = null;
                return;
            }
            this.f12694d.b();
            this.f12695e.b();
            q qVar3 = new q(cVar);
            this.f12706p = qVar3;
            qVar3.a(this);
            this.f12693c.i(this.f12706p);
        } else if (t10 == o0.f12037j) {
            a<Float, Float> aVar2 = this.f12709s;
            if (aVar2 != null) {
                aVar2.n(cVar);
                return;
            }
            q qVar4 = new q(cVar);
            this.f12709s = qVar4;
            qVar4.a(this);
            this.f12693c.i(this.f12709s);
        } else if (t10 == o0.f12032e && (cVar6 = this.f12711u) != null) {
            cVar6.c(cVar);
        } else if (t10 == o0.G && (cVar5 = this.f12711u) != null) {
            cVar5.f(cVar);
        } else if (t10 == o0.H && (cVar4 = this.f12711u) != null) {
            cVar4.d(cVar);
        } else if (t10 == o0.I && (cVar3 = this.f12711u) != null) {
            cVar3.e(cVar);
        } else if (t10 == o0.J && (cVar2 = this.f12711u) != null) {
            cVar2.g(cVar);
        }
    }

    public void e(RectF rectF, Matrix matrix, boolean z10) {
        this.f12696f.reset();
        for (int i10 = 0; i10 < this.f12699i.size(); i10++) {
            this.f12696f.addPath(this.f12699i.get(i10).getPath(), matrix);
        }
        this.f12696f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    public void g(Canvas canvas, Matrix matrix, int i10) {
        Shader shader;
        if (!this.f12692b) {
            l4.e.b("GradientFillContent#draw");
            this.f12696f.reset();
            for (int i11 = 0; i11 < this.f12699i.size(); i11++) {
                this.f12696f.addPath(this.f12699i.get(i11).getPath(), matrix);
            }
            this.f12696f.computeBounds(this.f12698h, false);
            if (this.f12700j == g.LINEAR) {
                shader = j();
            } else {
                shader = k();
            }
            shader.setLocalMatrix(matrix);
            this.f12697g.setShader(shader);
            a<ColorFilter, ColorFilter> aVar = this.f12705o;
            if (aVar != null) {
                this.f12697g.setColorFilter(aVar.h());
            }
            a<Float, Float> aVar2 = this.f12709s;
            if (aVar2 != null) {
                float floatValue = aVar2.h().floatValue();
                if (floatValue == 0.0f) {
                    this.f12697g.setMaskFilter((MaskFilter) null);
                } else if (floatValue != this.f12710t) {
                    this.f12697g.setMaskFilter(new BlurMaskFilter(floatValue, BlurMaskFilter.Blur.NORMAL));
                }
                this.f12710t = floatValue;
            }
            c cVar = this.f12711u;
            if (cVar != null) {
                cVar.b(this.f12697g);
            }
            this.f12697g.setAlpha(x4.k.c((int) ((((((float) i10) / 255.0f) * ((float) this.f12702l.h().intValue())) / 100.0f) * 255.0f), 0, 255));
            canvas.drawPath(this.f12696f, this.f12697g);
            l4.e.c("GradientFillContent#draw");
        }
    }

    public String getName() {
        return this.f12691a;
    }
}
