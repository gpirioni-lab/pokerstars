package am;

import bn.h;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.c;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import ml.k;
import org.jetbrains.annotations.NotNull;

public final class d implements g {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final g f41027a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final em.d f41028b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final boolean f41029c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final h<em.a, c> f41030d;

    static final class a extends t implements Function1<em.a, c> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f41031l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(d dVar) {
            super(1);
            this.f41031l = dVar;
        }

        /* renamed from: a */
        public final c invoke(@NotNull em.a aVar) {
            return yl.c.f46915a.e(aVar, this.f41031l.f41027a, this.f41031l.f41029c);
        }
    }

    public d(@NotNull g gVar, @NotNull em.d dVar, boolean z10) {
        this.f41027a = gVar;
        this.f41028b = dVar;
        this.f41029c = z10;
        this.f41030d = gVar.a().u().g(new a(this));
    }

    public c a(@NotNull nm.c cVar) {
        c invoke;
        em.a a10 = this.f41028b.a(cVar);
        if (a10 == null || (invoke = this.f41030d.invoke(a10)) == null) {
            return yl.c.f46915a.a(cVar, this.f41028b, this.f41027a);
        }
        return invoke;
    }

    public boolean isEmpty() {
        return this.f41028b.getAnnotations().isEmpty() && !this.f41028b.C();
    }

    @NotNull
    public Iterator<c> iterator() {
        return q.t(q.E(q.B(z.V(this.f41028b.getAnnotations()), this.f41030d), yl.c.f46915a.a(k.a.f43973y, this.f41028b, this.f41027a))).iterator();
    }

    public boolean p(@NotNull nm.c cVar) {
        return g.b.b(this, cVar);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(g gVar, em.d dVar, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVar, dVar, (i10 & 4) != 0 ? false : z10);
    }
}
