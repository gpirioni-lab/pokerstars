package s4;

import java.util.Arrays;
import java.util.List;
import l4.j0;
import l4.k;
import n4.c;
import n4.d;
import t4.b;

public class p implements c {

    /* renamed from: a  reason: collision with root package name */
    private final String f14858a;

    /* renamed from: b  reason: collision with root package name */
    private final List<c> f14859b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f14860c;

    public p(String str, List<c> list, boolean z10) {
        this.f14858a = str;
        this.f14859b = list;
        this.f14860c = z10;
    }

    public c a(j0 j0Var, k kVar, b bVar) {
        return new d(j0Var, bVar, this, kVar);
    }

    public List<c> b() {
        return this.f14859b;
    }

    public String c() {
        return this.f14858a;
    }

    public boolean d() {
        return this.f14860c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f14858a + "' Shapes: " + Arrays.toString(this.f14859b.toArray()) + '}';
    }
}
