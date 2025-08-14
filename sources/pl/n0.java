package pl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import nm.c;
import nm.f;
import org.jetbrains.annotations.NotNull;

public final class n0 implements p0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Collection<l0> f45525a;

    static final class a extends t implements Function1<l0, c> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f45526l = new a();

        a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final c invoke(@NotNull l0 l0Var) {
            return l0Var.f();
        }
    }

    static final class b extends t implements Function1<c, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ c f45527l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(c cVar) {
            super(1);
            this.f45527l = cVar;
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull c cVar) {
            return Boolean.valueOf(!cVar.d() && Intrinsics.a(cVar.e(), this.f45527l));
        }
    }

    public n0(@NotNull Collection<? extends l0> collection) {
        this.f45525a = collection;
    }

    public void a(@NotNull c cVar, @NotNull Collection<l0> collection) {
        for (T next : this.f45525a) {
            if (Intrinsics.a(((l0) next).f(), cVar)) {
                collection.add(next);
            }
        }
    }

    @NotNull
    public List<l0> b(@NotNull c cVar) {
        Collection<l0> collection = this.f45525a;
        ArrayList arrayList = new ArrayList();
        for (T next : collection) {
            if (Intrinsics.a(((l0) next).f(), cVar)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public boolean c(@NotNull c cVar) {
        Collection<l0> collection = this.f45525a;
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return true;
        }
        for (l0 f10 : collection) {
            if (Intrinsics.a(f10.f(), cVar)) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public Collection<c> p(@NotNull c cVar, @NotNull Function1<? super f, Boolean> function1) {
        return q.I(q.r(q.B(z.V(this.f45525a), a.f45526l), new b(cVar)));
    }
}
