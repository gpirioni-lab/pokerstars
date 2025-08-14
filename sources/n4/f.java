package n4;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import java.util.List;
import l4.j0;
import l4.o0;
import o4.a;
import q4.e;
import s4.b;
import s4.s;
import x4.k;
import y4.c;

public class f implements m, a.b, k {

    /* renamed from: a  reason: collision with root package name */
    private final Path f12670a = new Path();

    /* renamed from: b  reason: collision with root package name */
    private final String f12671b;

    /* renamed from: c  reason: collision with root package name */
    private final j0 f12672c;

    /* renamed from: d  reason: collision with root package name */
    private final a<?, PointF> f12673d;

    /* renamed from: e  reason: collision with root package name */
    private final a<?, PointF> f12674e;

    /* renamed from: f  reason: collision with root package name */
    private final b f12675f;

    /* renamed from: g  reason: collision with root package name */
    private final b f12676g = new b();

    /* renamed from: h  reason: collision with root package name */
    private boolean f12677h;

    public f(j0 j0Var, t4.b bVar, b bVar2) {
        this.f12671b = bVar2.b();
        this.f12672c = j0Var;
        a<PointF, PointF> a10 = bVar2.d().a();
        this.f12673d = a10;
        a<PointF, PointF> a11 = bVar2.c().a();
        this.f12674e = a11;
        this.f12675f = bVar2;
        bVar.i(a10);
        bVar.i(a11);
        a10.a(this);
        a11.a(this);
    }

    private void f() {
        this.f12677h = false;
        this.f12672c.invalidateSelf();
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
                    this.f12676g.a(uVar);
                    uVar.c(this);
                }
            }
        }
    }

    public void c(e eVar, int i10, List<e> list, e eVar2) {
        k.k(eVar, i10, list, eVar2, this);
    }

    public <T> void d(T t10, @Nullable c<T> cVar) {
        if (t10 == o0.f12038k) {
            this.f12673d.n(cVar);
        } else if (t10 == o0.f12041n) {
            this.f12674e.n(cVar);
        }
    }

    public String getName() {
        return this.f12671b;
    }

    public Path getPath() {
        if (this.f12677h) {
            return this.f12670a;
        }
        this.f12670a.reset();
        if (this.f12675f.e()) {
            this.f12677h = true;
            return this.f12670a;
        }
        PointF h10 = this.f12673d.h();
        float f10 = h10.x / 2.0f;
        float f11 = h10.y / 2.0f;
        float f12 = f10 * 0.55228f;
        float f13 = 0.55228f * f11;
        this.f12670a.reset();
        if (this.f12675f.f()) {
            float f14 = -f11;
            this.f12670a.moveTo(0.0f, f14);
            float f15 = 0.0f - f12;
            float f16 = -f10;
            float f17 = 0.0f - f13;
            this.f12670a.cubicTo(f15, f14, f16, f17, f16, 0.0f);
            float f18 = f13 + 0.0f;
            float f19 = f14;
            this.f12670a.cubicTo(f16, f18, f15, f11, 0.0f, f11);
            float f20 = f12 + 0.0f;
            this.f12670a.cubicTo(f20, f11, f10, f18, f10, 0.0f);
            this.f12670a.cubicTo(f10, f17, f20, f19, 0.0f, f19);
        } else {
            float f21 = -f11;
            this.f12670a.moveTo(0.0f, f21);
            float f22 = f12 + 0.0f;
            float f23 = 0.0f - f13;
            this.f12670a.cubicTo(f22, f21, f10, f23, f10, 0.0f);
            float f24 = f13 + 0.0f;
            this.f12670a.cubicTo(f10, f24, f22, f11, 0.0f, f11);
            float f25 = 0.0f - f12;
            float f26 = -f10;
            this.f12670a.cubicTo(f25, f11, f26, f24, f26, 0.0f);
            float f27 = f21;
            this.f12670a.cubicTo(f26, f23, f25, f27, 0.0f, f27);
        }
        PointF h11 = this.f12674e.h();
        this.f12670a.offset(h11.x, h11.y);
        this.f12670a.close();
        this.f12676g.b(this.f12670a);
        this.f12677h = true;
        return this.f12670a;
    }
}
