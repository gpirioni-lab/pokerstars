package kotlin.jvm.internal;

import java.util.Arrays;
import java.util.Collections;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.d;
import kotlin.reflect.f;
import kotlin.reflect.g;
import kotlin.reflect.i;
import kotlin.reflect.j;
import kotlin.reflect.jvm.internal.a0;
import kotlin.reflect.m;
import kotlin.reflect.n;
import kotlin.reflect.o;
import kotlin.reflect.p;

public class n0 {

    /* renamed from: a  reason: collision with root package name */
    private static final o0 f39150a;

    /* renamed from: b  reason: collision with root package name */
    private static final d[] f39151b = new d[0];

    static {
        o0 o0Var = null;
        try {
            o0Var = a0.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (o0Var == null) {
            o0Var = new o0();
        }
        f39150a = o0Var;
    }

    public static g a(o oVar) {
        return f39150a.a(oVar);
    }

    public static d b(Class cls) {
        return f39150a.b(cls);
    }

    public static f c(Class cls) {
        return f39150a.c(cls, "");
    }

    public static f d(Class cls, String str) {
        return f39150a.c(cls, str);
    }

    public static i e(v vVar) {
        return f39150a.d(vVar);
    }

    public static j f(x xVar) {
        return f39150a.e(xVar);
    }

    public static p g(Class cls) {
        return f39150a.l(b(cls), Collections.emptyList(), true);
    }

    public static p h(p pVar, p pVar2) {
        return f39150a.f(pVar, pVar2);
    }

    public static m i(b0 b0Var) {
        return f39150a.g(b0Var);
    }

    public static n j(d0 d0Var) {
        return f39150a.h(d0Var);
    }

    public static o k(f0 f0Var) {
        return f39150a.i(f0Var);
    }

    public static String l(n nVar) {
        return f39150a.j(nVar);
    }

    public static String m(t tVar) {
        return f39150a.k(tVar);
    }

    public static p n(Class cls) {
        return f39150a.l(b(cls), Collections.emptyList(), false);
    }

    public static p o(Class cls, KTypeProjection kTypeProjection) {
        return f39150a.l(b(cls), Collections.singletonList(kTypeProjection), false);
    }

    public static p p(Class cls, KTypeProjection kTypeProjection, KTypeProjection kTypeProjection2) {
        return f39150a.l(b(cls), Arrays.asList(new KTypeProjection[]{kTypeProjection, kTypeProjection2}), false);
    }
}
