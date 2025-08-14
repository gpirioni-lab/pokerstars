package s4;

import l4.j0;
import l4.k;
import n4.c;
import n4.r;
import r4.h;
import t4.b;

public class q implements c {

    /* renamed from: a  reason: collision with root package name */
    private final String f14861a;

    /* renamed from: b  reason: collision with root package name */
    private final int f14862b;

    /* renamed from: c  reason: collision with root package name */
    private final h f14863c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f14864d;

    public q(String str, int i10, h hVar, boolean z10) {
        this.f14861a = str;
        this.f14862b = i10;
        this.f14863c = hVar;
        this.f14864d = z10;
    }

    public c a(j0 j0Var, k kVar, b bVar) {
        return new r(j0Var, bVar, this);
    }

    public String b() {
        return this.f14861a;
    }

    public h c() {
        return this.f14863c;
    }

    public boolean d() {
        return this.f14864d;
    }

    public String toString() {
        return "ShapePath{name=" + this.f14861a + ", index=" + this.f14862b + '}';
    }
}
