package n4;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import l4.j0;
import l4.o0;
import o4.a;
import o4.c;
import o4.q;
import q4.e;
import s4.o;
import t4.b;
import x4.k;

public class g implements e, a.b, k {

    /* renamed from: a  reason: collision with root package name */
    private final Path f12678a;

    /* renamed from: b  reason: collision with root package name */
    private final Paint f12679b = new m4.a(1);

    /* renamed from: c  reason: collision with root package name */
    private final b f12680c;

    /* renamed from: d  reason: collision with root package name */
    private final String f12681d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f12682e;

    /* renamed from: f  reason: collision with root package name */
    private final List<m> f12683f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private final a<Integer, Integer> f12684g;

    /* renamed from: h  reason: collision with root package name */
    private final a<Integer, Integer> f12685h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private a<ColorFilter, ColorFilter> f12686i;

    /* renamed from: j  reason: collision with root package name */
    private final j0 f12687j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private a<Float, Float> f12688k;

    /* renamed from: l  reason: collision with root package name */
    float f12689l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private c f12690m;

    public g(j0 j0Var, b bVar, o oVar) {
        Path path = new Path();
        this.f12678a = path;
        this.f12680c = bVar;
        this.f12681d = oVar.d();
        this.f12682e = oVar.f();
        this.f12687j = j0Var;
        if (bVar.v() != null) {
            a<Float, Float> a10 = bVar.v().a().a();
            this.f12688k = a10;
            a10.a(this);
            bVar.i(this.f12688k);
        }
        if (bVar.x() != null) {
            this.f12690m = new c(this, bVar, bVar.x());
        }
        if (oVar.b() == null || oVar.e() == null) {
            this.f12684g = null;
            this.f12685h = null;
            return;
        }
        path.setFillType(oVar.c());
        a<Integer, Integer> a11 = oVar.b().a();
        this.f12684g = a11;
        a11.a(this);
        bVar.i(a11);
        a<Integer, Integer> a12 = oVar.e().a();
        this.f12685h = a12;
        a12.a(this);
        bVar.i(a12);
    }

    public void a() {
        this.f12687j.invalidateSelf();
    }

    public void b(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            c cVar = list2.get(i10);
            if (cVar instanceof m) {
                this.f12683f.add((m) cVar);
            }
        }
    }

    public void c(e eVar, int i10, List<e> list, e eVar2) {
        k.k(eVar, i10, list, eVar2, this);
    }

    public <T> void d(T t10, @Nullable y4.c<T> cVar) {
        c cVar2;
        c cVar3;
        c cVar4;
        c cVar5;
        c cVar6;
        if (t10 == o0.f12028a) {
            this.f12684g.n(cVar);
        } else if (t10 == o0.f12031d) {
            this.f12685h.n(cVar);
        } else if (t10 == o0.K) {
            a<ColorFilter, ColorFilter> aVar = this.f12686i;
            if (aVar != null) {
                this.f12680c.G(aVar);
            }
            if (cVar == null) {
                this.f12686i = null;
                return;
            }
            q qVar = new q(cVar);
            this.f12686i = qVar;
            qVar.a(this);
            this.f12680c.i(this.f12686i);
        } else if (t10 == o0.f12037j) {
            a<Float, Float> aVar2 = this.f12688k;
            if (aVar2 != null) {
                aVar2.n(cVar);
                return;
            }
            q qVar2 = new q(cVar);
            this.f12688k = qVar2;
            qVar2.a(this);
            this.f12680c.i(this.f12688k);
        } else if (t10 == o0.f12032e && (cVar6 = this.f12690m) != null) {
            cVar6.c(cVar);
        } else if (t10 == o0.G && (cVar5 = this.f12690m) != null) {
            cVar5.f(cVar);
        } else if (t10 == o0.H && (cVar4 = this.f12690m) != null) {
            cVar4.d(cVar);
        } else if (t10 == o0.I && (cVar3 = this.f12690m) != null) {
            cVar3.e(cVar);
        } else if (t10 == o0.J && (cVar2 = this.f12690m) != null) {
            cVar2.g(cVar);
        }
    }

    public void e(RectF rectF, Matrix matrix, boolean z10) {
        this.f12678a.reset();
        for (int i10 = 0; i10 < this.f12683f.size(); i10++) {
            this.f12678a.addPath(this.f12683f.get(i10).getPath(), matrix);
        }
        this.f12678a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    public void g(Canvas canvas, Matrix matrix, int i10) {
        if (!this.f12682e) {
            l4.e.b("FillContent#draw");
            this.f12679b.setColor((k.c((int) ((((((float) i10) / 255.0f) * ((float) this.f12685h.h().intValue())) / 100.0f) * 255.0f), 0, 255) << 24) | (((o4.b) this.f12684g).p() & FlexItem.MAX_SIZE));
            a<ColorFilter, ColorFilter> aVar = this.f12686i;
            if (aVar != null) {
                this.f12679b.setColorFilter(aVar.h());
            }
            a<Float, Float> aVar2 = this.f12688k;
            if (aVar2 != null) {
                float floatValue = aVar2.h().floatValue();
                if (floatValue == 0.0f) {
                    this.f12679b.setMaskFilter((MaskFilter) null);
                } else if (floatValue != this.f12689l) {
                    this.f12679b.setMaskFilter(this.f12680c.w(floatValue));
                }
                this.f12689l = floatValue;
            }
            c cVar = this.f12690m;
            if (cVar != null) {
                cVar.b(this.f12679b);
            }
            this.f12678a.reset();
            for (int i11 = 0; i11 < this.f12683f.size(); i11++) {
                this.f12678a.addPath(this.f12683f.get(i11).getPath(), matrix);
            }
            canvas.drawPath(this.f12678a, this.f12679b);
            l4.e.c("FillContent#draw");
        }
    }

    public String getName() {
        return this.f12681d;
    }
}
