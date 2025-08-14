package rl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import jn.a;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.c;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.d;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.i;
import nm.c;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.m;
import pl.q0;

public class h0 extends i {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final pl.h0 f46216b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final c f46217c;

    public h0(@NotNull pl.h0 h0Var, @NotNull c cVar) {
        this.f46216b = h0Var;
        this.f46217c = cVar;
    }

    @NotNull
    public Set<f> f() {
        return t0.e();
    }

    @NotNull
    public Collection<m> g(@NotNull d dVar, @NotNull Function1<? super f, Boolean> function1) {
        if (!dVar.a(d.f42873c.f())) {
            return r.j();
        }
        if (this.f46217c.d() && dVar.l().contains(c.b.f42872a)) {
            return r.j();
        }
        Collection<nm.c> p10 = this.f46216b.p(this.f46217c, function1);
        ArrayList arrayList = new ArrayList(p10.size());
        for (nm.c g10 : p10) {
            f g11 = g10.g();
            if (function1.invoke(g11).booleanValue()) {
                a.a(arrayList, h(g11));
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public final q0 h(@NotNull f fVar) {
        if (fVar.n()) {
            return null;
        }
        q0 A = this.f46216b.A(this.f46217c.c(fVar));
        if (A.isEmpty()) {
            return null;
        }
        return A;
    }

    @NotNull
    public String toString() {
        return "subpackages of " + this.f46217c + " from " + this.f46216b;
    }
}
