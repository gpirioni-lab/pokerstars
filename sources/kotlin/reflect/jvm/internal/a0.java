package kotlin.reflect.jvm.internal;

import il.c;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.b0;
import kotlin.jvm.internal.d0;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.d;
import kotlin.reflect.e;
import kotlin.reflect.g;
import kotlin.reflect.i;
import kotlin.reflect.j;
import kotlin.reflect.m;
import kotlin.reflect.n;
import kotlin.reflect.p;

public class a0 extends o0 {
    private static o m(f fVar) {
        kotlin.reflect.f owner = fVar.getOwner();
        if (owner instanceof o) {
            return (o) owner;
        }
        return h.f42622d;
    }

    public g a(o oVar) {
        return new p(m(oVar), oVar.getName(), oVar.getSignature(), oVar.getBoundReceiver());
    }

    public d b(Class cls) {
        return c.c(cls);
    }

    public kotlin.reflect.f c(Class cls, String str) {
        return c.d(cls);
    }

    public i d(v vVar) {
        return new KMutableProperty0Impl(m(vVar), vVar.getName(), vVar.getSignature(), vVar.getBoundReceiver());
    }

    public j e(x xVar) {
        return new KMutableProperty1Impl(m(xVar), xVar.getName(), xVar.getSignature(), xVar.getBoundReceiver());
    }

    public p f(p pVar, p pVar2) {
        return e0.a(pVar, pVar2);
    }

    public m g(b0 b0Var) {
        return new KProperty0Impl(m(b0Var), b0Var.getName(), b0Var.getSignature(), b0Var.getBoundReceiver());
    }

    public n h(d0 d0Var) {
        return new KProperty1Impl(m(d0Var), d0Var.getName(), d0Var.getSignature(), d0Var.getBoundReceiver());
    }

    public kotlin.reflect.o i(f0 f0Var) {
        return new KProperty2Impl(m(f0Var), f0Var.getName(), f0Var.getSignature());
    }

    public String j(kotlin.jvm.internal.n nVar) {
        p c10;
        g a10 = jl.d.a(nVar);
        if (a10 == null || (c10 = g0.c(a10)) == null) {
            return super.j(nVar);
        }
        return b0.f42597a.e(c10.A());
    }

    public String k(t tVar) {
        return j(tVar);
    }

    public p l(e eVar, List<KTypeProjection> list, boolean z10) {
        if (eVar instanceof h) {
            return c.a(((h) eVar).j(), list, z10);
        }
        return c.b(eVar, list, z10, Collections.emptyList());
    }
}
