package kotlin.jvm.internal;

import java.util.List;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.d;
import kotlin.reflect.e;
import kotlin.reflect.f;
import kotlin.reflect.g;
import kotlin.reflect.i;
import kotlin.reflect.j;
import kotlin.reflect.m;
import kotlin.reflect.n;
import kotlin.reflect.o;
import kotlin.reflect.p;

public class o0 {
    public g a(o oVar) {
        return oVar;
    }

    public d b(Class cls) {
        return new i(cls);
    }

    public f c(Class cls, String str) {
        return new a0(cls, str);
    }

    public i d(v vVar) {
        return vVar;
    }

    public j e(x xVar) {
        return xVar;
    }

    public p f(p pVar, p pVar2) {
        return new v0(pVar.c(), pVar.e(), pVar2, ((v0) pVar).q());
    }

    public m g(b0 b0Var) {
        return b0Var;
    }

    public n h(d0 d0Var) {
        return d0Var;
    }

    public o i(f0 f0Var) {
        return f0Var;
    }

    public String j(n nVar) {
        String obj = nVar.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }

    public String k(t tVar) {
        return j(tVar);
    }

    public p l(e eVar, List<KTypeProjection> list, boolean z10) {
        return new v0(eVar, list, z10);
    }
}
