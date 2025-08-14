package o4;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;
import y4.a;
import y4.c;

public class j extends g<PointF> {

    /* renamed from: i  reason: collision with root package name */
    private final PointF f13203i = new PointF();

    /* renamed from: j  reason: collision with root package name */
    private final float[] f13204j = new float[2];

    /* renamed from: k  reason: collision with root package name */
    private final PathMeasure f13205k = new PathMeasure();

    /* renamed from: l  reason: collision with root package name */
    private i f13206l;

    public j(List<? extends a<PointF>> list) {
        super(list);
    }

    /* renamed from: p */
    public PointF i(a<PointF> aVar, float f10) {
        i iVar = (i) aVar;
        Path k10 = iVar.k();
        if (k10 == null) {
            return (PointF) aVar.f16220b;
        }
        c<A> cVar = this.f13178e;
        if (cVar != null) {
            PointF pointF = (PointF) cVar.b(iVar.f16225g, iVar.f16226h.floatValue(), (PointF) iVar.f16220b, (PointF) iVar.f16221c, e(), f10, f());
            if (pointF != null) {
                return pointF;
            }
        }
        if (this.f13206l != iVar) {
            this.f13205k.setPath(k10, false);
            this.f13206l = iVar;
        }
        PathMeasure pathMeasure = this.f13205k;
        pathMeasure.getPosTan(f10 * pathMeasure.getLength(), this.f13204j, (float[]) null);
        PointF pointF2 = this.f13203i;
        float[] fArr = this.f13204j;
        pointF2.set(fArr[0], fArr[1]);
        return this.f13203i;
    }
}
