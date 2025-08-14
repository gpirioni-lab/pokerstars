package r4;

import android.graphics.PointF;
import java.util.List;
import o4.a;
import o4.n;

public class i implements m<PointF, PointF> {

    /* renamed from: a  reason: collision with root package name */
    private final b f14253a;

    /* renamed from: b  reason: collision with root package name */
    private final b f14254b;

    public i(b bVar, b bVar2) {
        this.f14253a = bVar;
        this.f14254b = bVar2;
    }

    public a<PointF, PointF> a() {
        return new n(this.f14253a.a(), this.f14254b.a());
    }

    public List<y4.a<PointF>> b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    public boolean d() {
        return this.f14253a.d() && this.f14254b.d();
    }
}
