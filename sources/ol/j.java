package ol;

import bn.n;
import gm.q;
import java.io.InputStream;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import org.jetbrains.annotations.NotNull;
import pl.h0;
import pl.k0;
import ql.c;
import ql.e;
import wl.c;
import ym.d;
import ym.l;
import ym.o;
import ym.r;
import ym.u;

public final class j extends ym.a {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f44355f = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(@NotNull n nVar, @NotNull q qVar, @NotNull h0 h0Var, @NotNull k0 k0Var, @NotNull ql.a aVar, @NotNull c cVar, @NotNull l lVar, @NotNull k kVar, @NotNull vm.a aVar2) {
        super(nVar, qVar, h0Var);
        h0 h0Var2 = h0Var;
        n nVar2 = nVar;
        ym.n nVar3 = r5;
        ym.n nVar4 = new ym.n(this);
        d dVar = r7;
        zm.a aVar3 = zm.a.f47130r;
        d dVar2 = new d(h0Var2, k0Var, aVar3);
        zm.a aVar4 = aVar3;
        ym.k kVar2 = r0;
        n nVar5 = nVar2;
        ym.k kVar3 = new ym.k(nVar5, h0Var, lVar, nVar3, dVar, this, u.a.f47037a, ym.q.f47029a, c.a.f46690a, r.a.f47030a, r.m(new nl.a(nVar2, h0Var2), new e(nVar, h0Var, (Function1) null, 4, (DefaultConstructorMarker) null)), k0Var, ym.j.f46985a.a(), aVar, cVar, aVar4.e(), kVar, aVar2, (e) null, (List) null, 786432, (DefaultConstructorMarker) null);
        i(kVar2);
    }

    /* access modifiers changed from: protected */
    public o d(@NotNull nm.c cVar) {
        InputStream b10 = f().b(cVar);
        if (b10 == null) {
            return null;
        }
        return zm.c.f47132o.a(cVar, h(), g(), b10, false);
    }
}
