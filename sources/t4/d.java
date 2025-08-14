package t4;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import l4.j0;
import l4.k0;
import l4.o0;
import m4.a;
import o4.q;
import x4.l;
import y4.c;

public class d extends b {
    private final Paint D = new a(3);
    private final Rect E = new Rect();
    private final Rect F = new Rect();
    @Nullable
    private final k0 G;
    @Nullable
    private o4.a<ColorFilter, ColorFilter> H;
    @Nullable
    private o4.a<Bitmap, Bitmap> I;

    d(j0 j0Var, e eVar) {
        super(j0Var, eVar);
        this.G = j0Var.O(eVar.m());
    }

    @Nullable
    private Bitmap O() {
        Bitmap h10;
        o4.a<Bitmap, Bitmap> aVar = this.I;
        if (aVar != null && (h10 = aVar.h()) != null) {
            return h10;
        }
        Bitmap G2 = this.f15036p.G(this.f15037q.m());
        if (G2 != null) {
            return G2;
        }
        k0 k0Var = this.G;
        if (k0Var != null) {
            return k0Var.a();
        }
        return null;
    }

    public <T> void d(T t10, @Nullable c<T> cVar) {
        super.d(t10, cVar);
        if (t10 == o0.K) {
            if (cVar == null) {
                this.H = null;
            } else {
                this.H = new q(cVar);
            }
        } else if (t10 != o0.N) {
        } else {
            if (cVar == null) {
                this.I = null;
            } else {
                this.I = new q(cVar);
            }
        }
    }

    public void e(RectF rectF, Matrix matrix, boolean z10) {
        super.e(rectF, matrix, z10);
        if (this.G != null) {
            float e10 = l.e();
            rectF.set(0.0f, 0.0f, ((float) this.G.e()) * e10, ((float) this.G.c()) * e10);
            this.f15035o.mapRect(rectF);
        }
    }

    public void t(@NonNull Canvas canvas, Matrix matrix, int i10) {
        Bitmap O = O();
        if (O != null && !O.isRecycled() && this.G != null) {
            float e10 = l.e();
            this.D.setAlpha(i10);
            o4.a<ColorFilter, ColorFilter> aVar = this.H;
            if (aVar != null) {
                this.D.setColorFilter(aVar.h());
            }
            canvas.save();
            canvas.concat(matrix);
            this.E.set(0, 0, O.getWidth(), O.getHeight());
            if (this.f15036p.P()) {
                this.F.set(0, 0, (int) (((float) this.G.e()) * e10), (int) (((float) this.G.c()) * e10));
            } else {
                this.F.set(0, 0, (int) (((float) O.getWidth()) * e10), (int) (((float) O.getHeight()) * e10));
            }
            canvas.drawBitmap(O, this.E, this.F, this.D);
            canvas.restore();
        }
    }
}
