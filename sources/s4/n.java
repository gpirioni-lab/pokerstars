package s4;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import q4.a;
import x4.f;
import x4.k;

public class n {

    /* renamed from: a  reason: collision with root package name */
    private final List<a> f14849a;

    /* renamed from: b  reason: collision with root package name */
    private PointF f14850b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f14851c;

    public n(PointF pointF, boolean z10, List<a> list) {
        this.f14850b = pointF;
        this.f14851c = z10;
        this.f14849a = new ArrayList(list);
    }

    public List<a> a() {
        return this.f14849a;
    }

    public PointF b() {
        return this.f14850b;
    }

    public void c(n nVar, n nVar2, float f10) {
        boolean z10;
        if (this.f14850b == null) {
            this.f14850b = new PointF();
        }
        if (nVar.d() || nVar2.d()) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f14851c = z10;
        if (nVar.a().size() != nVar2.a().size()) {
            f.c("Curves must have the same number of control points. Shape 1: " + nVar.a().size() + "\tShape 2: " + nVar2.a().size());
        }
        int min = Math.min(nVar.a().size(), nVar2.a().size());
        if (this.f14849a.size() < min) {
            for (int size = this.f14849a.size(); size < min; size++) {
                this.f14849a.add(new a());
            }
        } else if (this.f14849a.size() > min) {
            for (int size2 = this.f14849a.size() - 1; size2 >= min; size2--) {
                List<a> list = this.f14849a;
                list.remove(list.size() - 1);
            }
        }
        PointF b10 = nVar.b();
        PointF b11 = nVar2.b();
        f(k.i(b10.x, b11.x, f10), k.i(b10.y, b11.y, f10));
        for (int size3 = this.f14849a.size() - 1; size3 >= 0; size3--) {
            a aVar = nVar.a().get(size3);
            a aVar2 = nVar2.a().get(size3);
            PointF a10 = aVar.a();
            PointF b12 = aVar.b();
            PointF c10 = aVar.c();
            PointF a11 = aVar2.a();
            PointF b13 = aVar2.b();
            PointF c11 = aVar2.c();
            this.f14849a.get(size3).d(k.i(a10.x, a11.x, f10), k.i(a10.y, a11.y, f10));
            this.f14849a.get(size3).e(k.i(b12.x, b13.x, f10), k.i(b12.y, b13.y, f10));
            this.f14849a.get(size3).f(k.i(c10.x, c11.x, f10), k.i(c10.y, c11.y, f10));
        }
    }

    public boolean d() {
        return this.f14851c;
    }

    public void e(boolean z10) {
        this.f14851c = z10;
    }

    public void f(float f10, float f11) {
        if (this.f14850b == null) {
            this.f14850b = new PointF();
        }
        this.f14850b.set(f10, f11);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f14849a.size() + "closed=" + this.f14851c + '}';
    }

    public n() {
        this.f14849a = new ArrayList();
    }
}
