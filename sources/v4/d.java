package v4;

import java.io.IOException;
import java.util.List;
import l4.k;
import r4.b;
import r4.f;
import r4.g;
import r4.h;
import r4.j;
import w4.c;
import x4.l;
import y4.a;

public class d {
    private static <T> List<a<T>> a(c cVar, float f10, k kVar, n0<T> n0Var) throws IOException {
        return u.a(cVar, kVar, f10, n0Var, false);
    }

    private static <T> List<a<T>> b(c cVar, k kVar, n0<T> n0Var) throws IOException {
        return u.a(cVar, kVar, 1.0f, n0Var, false);
    }

    static r4.a c(c cVar, k kVar) throws IOException {
        return new r4.a(b(cVar, kVar, g.f15836a));
    }

    static j d(c cVar, k kVar) throws IOException {
        return new j(a(cVar, l.e(), kVar, i.f15841a));
    }

    public static b e(c cVar, k kVar) throws IOException {
        return f(cVar, kVar, true);
    }

    public static b f(c cVar, k kVar, boolean z10) throws IOException {
        float f10;
        if (z10) {
            f10 = l.e();
        } else {
            f10 = 1.0f;
        }
        return new b(a(cVar, f10, kVar, l.f15858a));
    }

    static r4.c g(c cVar, k kVar, int i10) throws IOException {
        return new r4.c(b(cVar, kVar, new o(i10)));
    }

    static r4.d h(c cVar, k kVar) throws IOException {
        return new r4.d(b(cVar, kVar, r.f15871a));
    }

    static f i(c cVar, k kVar) throws IOException {
        return new f(u.a(cVar, kVar, l.e(), b0.f15826a, true));
    }

    static g j(c cVar, k kVar) throws IOException {
        return new g(b(cVar, kVar, g0.f15837a));
    }

    static h k(c cVar, k kVar) throws IOException {
        return new h(a(cVar, l.e(), kVar, h0.f15839a));
    }
}
