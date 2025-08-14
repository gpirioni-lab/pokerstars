package t4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;
import l4.j0;
import l4.k;
import n4.d;
import q4.e;
import s4.a;
import s4.p;
import v4.j;

public class g extends b {
    private final d D;
    private final c E;

    g(j0 j0Var, e eVar, c cVar, k kVar) {
        super(j0Var, eVar);
        this.E = cVar;
        d dVar = new d(j0Var, this, new p("__container", eVar.n(), false), kVar);
        this.D = dVar;
        dVar.b(Collections.emptyList(), Collections.emptyList());
    }

    /* access modifiers changed from: protected */
    public void H(e eVar, int i10, List<e> list, e eVar2) {
        this.D.c(eVar, i10, list, eVar2);
    }

    public void e(RectF rectF, Matrix matrix, boolean z10) {
        super.e(rectF, matrix, z10);
        this.D.e(rectF, this.f15035o, z10);
    }

    /* access modifiers changed from: package-private */
    public void t(@NonNull Canvas canvas, Matrix matrix, int i10) {
        this.D.g(canvas, matrix, i10);
    }

    @Nullable
    public a v() {
        a v10 = super.v();
        if (v10 != null) {
            return v10;
        }
        return this.E.v();
    }

    @Nullable
    public j x() {
        j x10 = super.x();
        if (x10 != null) {
            return x10;
        }
        return this.E.x();
    }
}
