package an;

import bn.i;
import bn.m;
import bn.n;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.c;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;

public class a implements g {

    /* renamed from: b  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f41049b = {n0.j(new e0(n0.b(a.class), "annotations", "getAnnotations()Ljava/util/List;"))};
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final i f41050a;

    public a(@NotNull n nVar, @NotNull Function0<? extends List<? extends c>> function0) {
        this.f41050a = nVar.c(function0);
    }

    private final List<c> b() {
        return (List) m.a(this.f41050a, this, f41049b[0]);
    }

    public c a(@NotNull nm.c cVar) {
        return g.b.a(this, cVar);
    }

    public boolean isEmpty() {
        return b().isEmpty();
    }

    @NotNull
    public Iterator<c> iterator() {
        return b().iterator();
    }

    public boolean p(@NotNull nm.c cVar) {
        return g.b.b(this, cVar);
    }
}
