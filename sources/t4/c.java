package t4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import androidx.collection.d;
import java.util.ArrayList;
import java.util.List;
import l4.j0;
import l4.k;
import l4.o0;
import o4.q;
import q4.e;
import r4.b;
import x4.l;

public class c extends b {
    @Nullable
    private o4.a<Float, Float> D;
    private final List<b> E = new ArrayList();
    private final RectF F = new RectF();
    private final RectF G = new RectF();
    private final Paint H = new Paint();
    private float I;
    private boolean J = true;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15049a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                t4.e$b[] r0 = t4.e.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f15049a = r0
                t4.e$b r1 = t4.e.b.ADD     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15049a     // Catch:{ NoSuchFieldError -> 0x001d }
                t4.e$b r1 = t4.e.b.INVERT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: t4.c.a.<clinit>():void");
        }
    }

    public c(j0 j0Var, e eVar, List<e> list, k kVar) {
        super(j0Var, eVar);
        int i10;
        b bVar;
        b u10 = eVar.u();
        if (u10 != null) {
            o4.a<Float, Float> a10 = u10.a();
            this.D = a10;
            i(a10);
            this.D.a(this);
        } else {
            this.D = null;
        }
        d dVar = new d(kVar.k().size());
        int size = list.size() - 1;
        b bVar2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            e eVar2 = list.get(size);
            b u11 = b.u(this, eVar2, j0Var, kVar);
            if (u11 != null) {
                dVar.m(u11.y().d(), u11);
                if (bVar2 != null) {
                    bVar2.I(u11);
                    bVar2 = null;
                } else {
                    this.E.add(0, u11);
                    int i11 = a.f15049a[eVar2.h().ordinal()];
                    if (i11 == 1 || i11 == 2) {
                        bVar2 = u11;
                    }
                }
            }
            size--;
        }
        for (i10 = 0; i10 < dVar.p(); i10++) {
            b bVar3 = (b) dVar.h(dVar.l(i10));
            if (!(bVar3 == null || (bVar = (b) dVar.h(bVar3.y().j())) == null)) {
                bVar3.K(bVar);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void H(e eVar, int i10, List<e> list, e eVar2) {
        for (int i11 = 0; i11 < this.E.size(); i11++) {
            this.E.get(i11).c(eVar, i10, list, eVar2);
        }
    }

    public void J(boolean z10) {
        super.J(z10);
        for (b J2 : this.E) {
            J2.J(z10);
        }
    }

    public void L(float f10) {
        l4.e.b("CompositionLayer#setProgress");
        this.I = f10;
        super.L(f10);
        if (this.D != null) {
            f10 = ((this.D.h().floatValue() * this.f15037q.b().i()) - this.f15037q.b().p()) / (this.f15036p.I().e() + 0.01f);
        }
        if (this.D == null) {
            f10 -= this.f15037q.r();
        }
        if (this.f15037q.v() != 0.0f && !"__container".equals(this.f15037q.i())) {
            f10 /= this.f15037q.v();
        }
        for (int size = this.E.size() - 1; size >= 0; size--) {
            this.E.get(size).L(f10);
        }
        l4.e.c("CompositionLayer#setProgress");
    }

    public float O() {
        return this.I;
    }

    public void P(boolean z10) {
        this.J = z10;
    }

    public <T> void d(T t10, @Nullable y4.c<T> cVar) {
        super.d(t10, cVar);
        if (t10 != o0.E) {
            return;
        }
        if (cVar == null) {
            o4.a<Float, Float> aVar = this.D;
            if (aVar != null) {
                aVar.n((y4.c<Float>) null);
                return;
            }
            return;
        }
        q qVar = new q(cVar);
        this.D = qVar;
        qVar.a(this);
        i(this.D);
    }

    public void e(RectF rectF, Matrix matrix, boolean z10) {
        super.e(rectF, matrix, z10);
        for (int size = this.E.size() - 1; size >= 0; size--) {
            this.F.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.E.get(size).e(this.F, this.f15035o, true);
            rectF.union(this.F);
        }
    }

    /* access modifiers changed from: package-private */
    public void t(Canvas canvas, Matrix matrix, int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        l4.e.b("CompositionLayer#draw");
        this.G.set(0.0f, 0.0f, this.f15037q.l(), this.f15037q.k());
        matrix.mapRect(this.G);
        if (!this.f15036p.d0() || this.E.size() <= 1 || i10 == 255) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            this.H.setAlpha(i10);
            l.m(canvas, this.G, this.H);
        } else {
            canvas.save();
        }
        if (z10) {
            i10 = 255;
        }
        for (int size = this.E.size() - 1; size >= 0; size--) {
            if (this.J || !"__container".equals(this.f15037q.i())) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11 || this.G.isEmpty()) {
                z12 = true;
            } else {
                z12 = canvas.clipRect(this.G);
            }
            if (z12) {
                this.E.get(size).g(canvas, matrix, i10);
            }
        }
        canvas.restore();
        l4.e.c("CompositionLayer#draw");
    }
}
