package r4;

import android.graphics.PointF;
import java.util.List;
import o4.j;
import o4.k;
import y4.a;

public class e implements m<PointF, PointF> {

    /* renamed from: a  reason: collision with root package name */
    private final List<a<PointF>> f14252a;

    public e(List<a<PointF>> list) {
        this.f14252a = list;
    }

    public o4.a<PointF, PointF> a() {
        if (this.f14252a.get(0).i()) {
            return new k(this.f14252a);
        }
        return new j(this.f14252a);
    }

    public List<a<PointF>> b() {
        return this.f14252a;
    }

    public boolean d() {
        return this.f14252a.size() == 1 && this.f14252a.get(0).i();
    }
}
