package an;

import im.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import km.a;
import km.g;
import km.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.d;
import nm.c;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.l0;
import pl.m;
import wl.b;
import ym.k;

public class i extends h {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final l0 f41151g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final String f41152h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final c f41153i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(@NotNull l0 l0Var, @NotNull l lVar, @NotNull km.c cVar, @NotNull a aVar, f fVar, @NotNull k kVar, @NotNull String str, @NotNull Function0<? extends Collection<f>> function0) {
        super(kVar.a(l0Var, cVar, new g(lVar.Q()), h.f42518b.a(lVar.R()), aVar, fVar), lVar.J(), lVar.M(), lVar.P(), function0);
        this.f41151g = l0Var;
        this.f41152h = str;
        this.f41153i = l0Var.f();
    }

    public pl.h e(@NotNull f fVar, @NotNull b bVar) {
        z(fVar, bVar);
        return super.e(fVar, bVar);
    }

    /* access modifiers changed from: protected */
    public void i(@NotNull Collection<m> collection, @NotNull Function1<? super f, Boolean> function1) {
    }

    /* access modifiers changed from: protected */
    @NotNull
    public nm.b m(@NotNull f fVar) {
        return new nm.b(this.f41153i, fVar);
    }

    /* access modifiers changed from: protected */
    public Set<f> s() {
        return t0.e();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Set<f> t() {
        return t0.e();
    }

    @NotNull
    public String toString() {
        return this.f41152h;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Set<f> u() {
        return t0.e();
    }

    /* access modifiers changed from: protected */
    public boolean w(@NotNull f fVar) {
        boolean z10;
        if (super.w(fVar)) {
            return true;
        }
        Iterable<ql.b> k10 = p().c().k();
        if (!(k10 instanceof Collection) || !((Collection) k10).isEmpty()) {
            Iterator<ql.b> it = k10.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().b(this.f41153i, fVar)) {
                        z10 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        z10 = false;
        if (z10) {
            return true;
        }
        return false;
    }

    @NotNull
    /* renamed from: y */
    public List<m> g(@NotNull d dVar, @NotNull Function1<? super f, Boolean> function1) {
        Collection<m> j10 = j(dVar, function1, wl.d.WHEN_GET_ALL_DESCRIPTORS);
        Iterable<ql.b> k10 = p().c().k();
        ArrayList arrayList = new ArrayList();
        for (ql.b c10 : k10) {
            boolean unused = w.z(arrayList, c10.c(this.f41153i));
        }
        return z.C0(j10, arrayList);
    }

    public void z(@NotNull f fVar, @NotNull b bVar) {
        vl.a.b(p().c().o(), bVar, this.f41151g, fVar);
    }
}
