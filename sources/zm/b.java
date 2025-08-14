package zm;

import bn.n;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.o;
import kotlin.reflect.f;
import kotlin.reflect.jvm.internal.impl.protobuf.g;
import ml.k;
import org.jetbrains.annotations.NotNull;
import pl.h0;
import pl.k0;
import pl.m0;
import ql.c;
import ql.e;
import wl.c;
import ym.d;
import ym.j;
import ym.l;
import ym.q;
import ym.r;
import ym.u;

public final class b implements ml.a {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final d f47131b = new d();

    /* synthetic */ class a extends o implements Function1<String, InputStream> {
        a(Object obj) {
            super(1, obj);
        }

        @NotNull
        public final String getName() {
            return "loadResource";
        }

        @NotNull
        public final f getOwner() {
            return n0.b(d.class);
        }

        @NotNull
        public final String getSignature() {
            return "loadResource(Ljava/lang/String;)Ljava/io/InputStream;";
        }

        /* renamed from: j */
        public final InputStream invoke(@NotNull String str) {
            return ((d) this.receiver).a(str);
        }
    }

    @NotNull
    public m0 a(@NotNull n nVar, @NotNull h0 h0Var, @NotNull Iterable<? extends ql.b> iterable, @NotNull c cVar, @NotNull ql.a aVar, boolean z10) {
        return b(nVar, h0Var, k.C, iterable, cVar, aVar, z10, new a(this.f47131b));
    }

    @NotNull
    public final m0 b(@NotNull n nVar, @NotNull h0 h0Var, @NotNull Set<nm.c> set, @NotNull Iterable<? extends ql.b> iterable, @NotNull c cVar, @NotNull ql.a aVar, boolean z10, @NotNull Function1<? super String, ? extends InputStream> function1) {
        n nVar2 = nVar;
        h0 h0Var2 = h0Var;
        ArrayList<c> arrayList = new ArrayList<>(s.u(set, 10));
        for (nm.c cVar2 : set) {
            String r10 = a.f47130r.r(cVar2);
            InputStream inputStream = (InputStream) function1.invoke(r10);
            if (inputStream != null) {
                arrayList.add(c.f47132o.a(cVar2, nVar, h0Var, inputStream, z10));
            } else {
                throw new IllegalStateException("Resource not found in classpath: " + r10);
            }
        }
        pl.n0 n0Var = r2;
        pl.n0 n0Var2 = new pl.n0(arrayList);
        k0 k0Var = r1;
        k0 k0Var2 = new k0(nVar2, h0Var2);
        l.a aVar2 = l.a.f47009a;
        ym.n nVar3 = r5;
        ym.n nVar4 = new ym.n(n0Var2);
        d dVar = r7;
        a aVar3 = a.f47130r;
        d dVar2 = new d(h0Var2, k0Var2, aVar3);
        u.a aVar4 = u.a.f47037a;
        q qVar = q.f47029a;
        c.a aVar5 = c.a.f46690a;
        a aVar6 = aVar3;
        r.a aVar7 = r.a.f47030a;
        ym.k kVar = r0;
        j a10 = j.f46985a.a();
        g e10 = aVar6.e();
        vm.b bVar = r1;
        vm.b bVar2 = new vm.b(nVar2, r.j());
        pl.n0 n0Var3 = n0Var2;
        ym.k kVar2 = new ym.k(nVar, h0Var, aVar2, nVar3, dVar, n0Var, aVar4, qVar, aVar5, aVar7, iterable, k0Var, a10, aVar, cVar, e10, (kotlin.reflect.jvm.internal.impl.types.checker.k) null, bVar, (e) null, (List) null, 851968, (DefaultConstructorMarker) null);
        for (c J0 : arrayList) {
            J0.J0(kVar);
        }
        return n0Var3;
    }
}
