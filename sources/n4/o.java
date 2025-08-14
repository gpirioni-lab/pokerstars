package n4;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import java.util.List;
import l4.j0;
import l4.o0;
import o4.a;
import o4.d;
import q4.e;
import s4.k;
import s4.s;
import t4.b;
import y4.c;

public class o implements a.b, k, m {

    /* renamed from: a  reason: collision with root package name */
    private final Path f12744a = new Path();

    /* renamed from: b  reason: collision with root package name */
    private final RectF f12745b = new RectF();

    /* renamed from: c  reason: collision with root package name */
    private final String f12746c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f12747d;

    /* renamed from: e  reason: collision with root package name */
    private final j0 f12748e;

    /* renamed from: f  reason: collision with root package name */
    private final a<?, PointF> f12749f;

    /* renamed from: g  reason: collision with root package name */
    private final a<?, PointF> f12750g;

    /* renamed from: h  reason: collision with root package name */
    private final a<?, Float> f12751h;

    /* renamed from: i  reason: collision with root package name */
    private final b f12752i = new b();
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private a<Float, Float> f12753j = null;

    /* renamed from: k  reason: collision with root package name */
    private boolean f12754k;

    public o(j0 j0Var, b bVar, k kVar) {
        this.f12746c = kVar.c();
        this.f12747d = kVar.f();
        this.f12748e = j0Var;
        a<PointF, PointF> a10 = kVar.d().a();
        this.f12749f = a10;
        a<PointF, PointF> a11 = kVar.e().a();
        this.f12750g = a11;
        a<Float, Float> a12 = kVar.b().a();
        this.f12751h = a12;
        bVar.i(a10);
        bVar.i(a11);
        bVar.i(a12);
        a10.a(this);
        a11.a(this);
        a12.a(this);
    }

    private void f() {
        this.f12754k = false;
        this.f12748e.invalidateSelf();
    }

    public void a() {
        f();
    }

    public void b(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = list.get(i10);
            if (cVar instanceof u) {
                u uVar = (u) cVar;
                if (uVar.j() == s.a.SIMULTANEOUSLY) {
                    this.f12752i.a(uVar);
                    uVar.c(this);
                }
            }
            if (cVar instanceof q) {
                this.f12753j = ((q) cVar).f();
            }
        }
    }

    public void c(e eVar, int i10, List<e> list, e eVar2) {
        x4.k.k(eVar, i10, list, eVar2, this);
    }

    public <T> void d(T t10, @Nullable c<T> cVar) {
        if (t10 == o0.f12039l) {
            this.f12750g.n(cVar);
        } else if (t10 == o0.f12041n) {
            this.f12749f.n(cVar);
        } else if (t10 == o0.f12040m) {
            this.f12751h.n(cVar);
        }
    }

    public String getName() {
        return this.f12746c;
    }

    public Path getPath() {
        float f10;
        a<Float, Float> aVar;
        if (this.f12754k) {
            return this.f12744a;
        }
        this.f12744a.reset();
        if (this.f12747d) {
            this.f12754k = true;
            return this.f12744a;
        }
        PointF h10 = this.f12750g.h();
        float f11 = h10.x / 2.0f;
        float f12 = h10.y / 2.0f;
        a<?, Float> aVar2 = this.f12751h;
        if (aVar2 == null) {
            f10 = 0.0f;
        } else {
            f10 = ((d) aVar2).p();
        }
        if (f10 == 0.0f && (aVar = this.f12753j) != null) {
            f10 = Math.min(aVar.h().floatValue(), Math.min(f11, f12));
        }
        float min = Math.min(f11, f12);
        if (f10 > min) {
            f10 = min;
        }
        PointF h11 = this.f12749f.h();
        this.f12744a.moveTo(h11.x + f11, (h11.y - f12) + f10);
        this.f12744a.lineTo(h11.x + f11, (h11.y + f12) - f10);
        int i10 = (f10 > 0.0f ? 1 : (f10 == 0.0f ? 0 : -1));
        if (i10 > 0) {
            RectF rectF = this.f12745b;
            float f13 = h11.x;
            float f14 = f10 * 2.0f;
            float f15 = h11.y;
            rectF.set((f13 + f11) - f14, (f15 + f12) - f14, f13 + f11, f15 + f12);
            this.f12744a.arcTo(this.f12745b, 0.0f, 90.0f, false);
        }
        this.f12744a.lineTo((h11.x - f11) + f10, h11.y + f12);
        if (i10 > 0) {
            RectF rectF2 = this.f12745b;
            float f16 = h11.x;
            float f17 = h11.y;
            float f18 = f10 * 2.0f;
            rectF2.set(f16 - f11, (f17 + f12) - f18, (f16 - f11) + f18, f17 + f12);
            this.f12744a.arcTo(this.f12745b, 90.0f, 90.0f, false);
        }
        this.f12744a.lineTo(h11.x - f11, (h11.y - f12) + f10);
        if (i10 > 0) {
            RectF rectF3 = this.f12745b;
            float f19 = h11.x;
            float f20 = h11.y;
            float f21 = f10 * 2.0f;
            rectF3.set(f19 - f11, f20 - f12, (f19 - f11) + f21, (f20 - f12) + f21);
            this.f12744a.arcTo(this.f12745b, 180.0f, 90.0f, false);
        }
        this.f12744a.lineTo((h11.x + f11) - f10, h11.y - f12);
        if (i10 > 0) {
            RectF rectF4 = this.f12745b;
            float f22 = h11.x;
            float f23 = f10 * 2.0f;
            float f24 = h11.y;
            rectF4.set((f22 + f11) - f23, f24 - f12, f22 + f11, (f24 - f12) + f23);
            this.f12744a.arcTo(this.f12745b, 270.0f, 90.0f, false);
        }
        this.f12744a.close();
        this.f12752i.b(this.f12744a);
        this.f12754k = true;
        return this.f12744a;
    }
}
