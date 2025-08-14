package s4;

import android.graphics.PointF;
import l4.j0;
import l4.k;
import n4.c;
import r4.f;
import r4.m;

public class b implements c {

    /* renamed from: a  reason: collision with root package name */
    private final String f14789a;

    /* renamed from: b  reason: collision with root package name */
    private final m<PointF, PointF> f14790b;

    /* renamed from: c  reason: collision with root package name */
    private final f f14791c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f14792d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f14793e;

    public b(String str, m<PointF, PointF> mVar, f fVar, boolean z10, boolean z11) {
        this.f14789a = str;
        this.f14790b = mVar;
        this.f14791c = fVar;
        this.f14792d = z10;
        this.f14793e = z11;
    }

    public c a(j0 j0Var, k kVar, t4.b bVar) {
        return new n4.f(j0Var, bVar, this);
    }

    public String b() {
        return this.f14789a;
    }

    public m<PointF, PointF> c() {
        return this.f14790b;
    }

    public f d() {
        return this.f14791c;
    }

    public boolean e() {
        return this.f14793e;
    }

    public boolean f() {
        return this.f14792d;
    }
}
