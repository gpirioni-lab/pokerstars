package s4;

import android.graphics.PointF;
import l4.j0;
import n4.c;
import n4.o;
import r4.b;
import r4.m;

public class k implements c {

    /* renamed from: a  reason: collision with root package name */
    private final String f14837a;

    /* renamed from: b  reason: collision with root package name */
    private final m<PointF, PointF> f14838b;

    /* renamed from: c  reason: collision with root package name */
    private final m<PointF, PointF> f14839c;

    /* renamed from: d  reason: collision with root package name */
    private final b f14840d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f14841e;

    public k(String str, m<PointF, PointF> mVar, m<PointF, PointF> mVar2, b bVar, boolean z10) {
        this.f14837a = str;
        this.f14838b = mVar;
        this.f14839c = mVar2;
        this.f14840d = bVar;
        this.f14841e = z10;
    }

    public c a(j0 j0Var, l4.k kVar, t4.b bVar) {
        return new o(j0Var, bVar, this);
    }

    public b b() {
        return this.f14840d;
    }

    public String c() {
        return this.f14837a;
    }

    public m<PointF, PointF> d() {
        return this.f14838b;
    }

    public m<PointF, PointF> e() {
        return this.f14839c;
    }

    public boolean f() {
        return this.f14841e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.f14838b + ", size=" + this.f14839c + '}';
    }
}
