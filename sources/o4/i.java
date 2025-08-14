package o4;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import l4.k;
import x4.l;
import y4.a;

public class i extends a<PointF> {
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private Path f13201q;

    /* renamed from: r  reason: collision with root package name */
    private final a<PointF> f13202r;

    public i(k kVar, a<PointF> aVar) {
        super(kVar, (PointF) aVar.f16220b, (PointF) aVar.f16221c, aVar.f16222d, aVar.f16223e, aVar.f16224f, aVar.f16225g, aVar.f16226h);
        this.f13202r = aVar;
        j();
    }

    public void j() {
        boolean z10;
        T t10;
        T t11;
        T t12 = this.f16221c;
        if (t12 == null || (t11 = this.f16220b) == null || !((PointF) t11).equals(((PointF) t12).x, ((PointF) t12).y)) {
            z10 = false;
        } else {
            z10 = true;
        }
        T t13 = this.f16220b;
        if (t13 != null && (t10 = this.f16221c) != null && !z10) {
            a<PointF> aVar = this.f13202r;
            this.f13201q = l.d((PointF) t13, (PointF) t10, aVar.f16233o, aVar.f16234p);
        }
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Path k() {
        return this.f13201q;
    }
}
