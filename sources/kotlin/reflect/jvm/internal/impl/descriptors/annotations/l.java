package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import nm.c;
import org.jetbrains.annotations.NotNull;

public final class l implements g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final g f42659a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f42660b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Function1<c, Boolean> f42661c;

    public l(@NotNull g gVar, boolean z10, @NotNull Function1<? super c, Boolean> function1) {
        this.f42659a = gVar;
        this.f42660b = z10;
        this.f42661c = function1;
    }

    private final boolean b(c cVar) {
        c f10 = cVar.f();
        if (f10 == null || !this.f42661c.invoke(f10).booleanValue()) {
            return false;
        }
        return true;
    }

    public c a(@NotNull c cVar) {
        if (this.f42661c.invoke(cVar).booleanValue()) {
            return this.f42659a.a(cVar);
        }
        return null;
    }

    public boolean isEmpty() {
        boolean z10;
        g gVar = this.f42659a;
        if (!(gVar instanceof Collection) || !((Collection) gVar).isEmpty()) {
            Iterator it = gVar.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (b((c) it.next())) {
                        z10 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        z10 = false;
        if (!this.f42660b) {
            return z10;
        }
        if (!z10) {
            return true;
        }
        return false;
    }

    @NotNull
    public Iterator<c> iterator() {
        g gVar = this.f42659a;
        ArrayList arrayList = new ArrayList();
        for (Object next : gVar) {
            if (b((c) next)) {
                arrayList.add(next);
            }
        }
        return arrayList.iterator();
    }

    public boolean p(@NotNull c cVar) {
        if (this.f42661c.invoke(cVar).booleanValue()) {
            return this.f42659a.p(cVar);
        }
        return false;
    }

    public l(@NotNull g gVar, @NotNull Function1<? super c, Boolean> function1) {
        this(gVar, false, function1);
    }
}
