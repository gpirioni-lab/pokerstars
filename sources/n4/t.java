package n4;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import androidx.annotation.Nullable;
import l4.j0;
import l4.o0;
import o4.a;
import o4.q;
import s4.r;
import t4.b;
import y4.c;

public class t extends a {

    /* renamed from: r  reason: collision with root package name */
    private final b f12776r;

    /* renamed from: s  reason: collision with root package name */
    private final String f12777s;

    /* renamed from: t  reason: collision with root package name */
    private final boolean f12778t;

    /* renamed from: u  reason: collision with root package name */
    private final a<Integer, Integer> f12779u;
    @Nullable

    /* renamed from: v  reason: collision with root package name */
    private a<ColorFilter, ColorFilter> f12780v;

    public t(j0 j0Var, b bVar, r rVar) {
        super(j0Var, bVar, rVar.b().toPaintCap(), rVar.e().toPaintJoin(), rVar.g(), rVar.i(), rVar.j(), rVar.f(), rVar.d());
        this.f12776r = bVar;
        this.f12777s = rVar.h();
        this.f12778t = rVar.k();
        a<Integer, Integer> a10 = rVar.c().a();
        this.f12779u = a10;
        a10.a(this);
        bVar.i(a10);
    }

    public <T> void d(T t10, @Nullable c<T> cVar) {
        super.d(t10, cVar);
        if (t10 == o0.f12029b) {
            this.f12779u.n(cVar);
        } else if (t10 == o0.K) {
            a<ColorFilter, ColorFilter> aVar = this.f12780v;
            if (aVar != null) {
                this.f12776r.G(aVar);
            }
            if (cVar == null) {
                this.f12780v = null;
                return;
            }
            q qVar = new q(cVar);
            this.f12780v = qVar;
            qVar.a(this);
            this.f12776r.i(this.f12779u);
        }
    }

    public void g(Canvas canvas, Matrix matrix, int i10) {
        if (!this.f12778t) {
            this.f12647i.setColor(((o4.b) this.f12779u).p());
            a<ColorFilter, ColorFilter> aVar = this.f12780v;
            if (aVar != null) {
                this.f12647i.setColorFilter(aVar.h());
            }
            super.g(canvas, matrix, i10);
        }
    }

    public String getName() {
        return this.f12777s;
    }
}
