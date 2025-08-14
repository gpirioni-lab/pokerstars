package n4;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.Nullable;
import androidx.collection.d;
import l4.j0;
import l4.o0;
import o4.a;
import o4.q;
import s4.f;
import s4.g;
import t4.b;
import y4.c;

public class i extends a {
    private final a<PointF, PointF> A;
    @Nullable
    private q B;

    /* renamed from: r  reason: collision with root package name */
    private final String f12712r;

    /* renamed from: s  reason: collision with root package name */
    private final boolean f12713s;

    /* renamed from: t  reason: collision with root package name */
    private final d<LinearGradient> f12714t = new d<>();

    /* renamed from: u  reason: collision with root package name */
    private final d<RadialGradient> f12715u = new d<>();

    /* renamed from: v  reason: collision with root package name */
    private final RectF f12716v = new RectF();

    /* renamed from: w  reason: collision with root package name */
    private final g f12717w;

    /* renamed from: x  reason: collision with root package name */
    private final int f12718x;

    /* renamed from: y  reason: collision with root package name */
    private final a<s4.d, s4.d> f12719y;

    /* renamed from: z  reason: collision with root package name */
    private final a<PointF, PointF> f12720z;

    public i(j0 j0Var, b bVar, f fVar) {
        super(j0Var, bVar, fVar.b().toPaintCap(), fVar.g().toPaintJoin(), fVar.i(), fVar.k(), fVar.m(), fVar.h(), fVar.c());
        this.f12712r = fVar.j();
        this.f12717w = fVar.f();
        this.f12713s = fVar.n();
        this.f12718x = (int) (j0Var.I().d() / 32.0f);
        a<s4.d, s4.d> a10 = fVar.e().a();
        this.f12719y = a10;
        a10.a(this);
        bVar.i(a10);
        a<PointF, PointF> a11 = fVar.l().a();
        this.f12720z = a11;
        a11.a(this);
        bVar.i(a11);
        a<PointF, PointF> a12 = fVar.d().a();
        this.A = a12;
        a12.a(this);
        bVar.i(a12);
    }

    private int[] j(int[] iArr) {
        q qVar = this.B;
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

    private int k() {
        int i10;
        int round = Math.round(this.f12720z.f() * ((float) this.f12718x));
        int round2 = Math.round(this.A.f() * ((float) this.f12718x));
        int round3 = Math.round(this.f12719y.f() * ((float) this.f12718x));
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

    private LinearGradient l() {
        long k10 = (long) k();
        LinearGradient h10 = this.f12714t.h(k10);
        if (h10 != null) {
            return h10;
        }
        PointF h11 = this.f12720z.h();
        PointF h12 = this.A.h();
        s4.d h13 = this.f12719y.h();
        LinearGradient linearGradient = new LinearGradient(h11.x, h11.y, h12.x, h12.y, j(h13.c()), h13.d(), Shader.TileMode.CLAMP);
        this.f12714t.m(k10, linearGradient);
        return linearGradient;
    }

    private RadialGradient m() {
        long k10 = (long) k();
        RadialGradient h10 = this.f12715u.h(k10);
        if (h10 != null) {
            return h10;
        }
        PointF h11 = this.f12720z.h();
        PointF h12 = this.A.h();
        s4.d h13 = this.f12719y.h();
        int[] j10 = j(h13.c());
        float[] d10 = h13.d();
        float f10 = h11.x;
        float f11 = h11.y;
        RadialGradient radialGradient = new RadialGradient(f10, f11, (float) Math.hypot((double) (h12.x - f10), (double) (h12.y - f11)), j10, d10, Shader.TileMode.CLAMP);
        this.f12715u.m(k10, radialGradient);
        return radialGradient;
    }

    public <T> void d(T t10, @Nullable c<T> cVar) {
        super.d(t10, cVar);
        if (t10 == o0.L) {
            q qVar = this.B;
            if (qVar != null) {
                this.f12644f.G(qVar);
            }
            if (cVar == null) {
                this.B = null;
                return;
            }
            q qVar2 = new q(cVar);
            this.B = qVar2;
            qVar2.a(this);
            this.f12644f.i(this.B);
        }
    }

    public void g(Canvas canvas, Matrix matrix, int i10) {
        Shader shader;
        if (!this.f12713s) {
            e(this.f12716v, matrix, false);
            if (this.f12717w == g.LINEAR) {
                shader = l();
            } else {
                shader = m();
            }
            shader.setLocalMatrix(matrix);
            this.f12647i.setShader(shader);
            super.g(canvas, matrix, i10);
        }
    }

    public String getName() {
        return this.f12712r;
    }
}
