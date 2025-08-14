package pm;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.f1;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.b;
import pl.d0;
import pl.e;
import pl.h;
import pl.l0;
import pl.m;
import pm.k;

public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c f45569a = new c();

    static final class a extends t implements Function2<m, m, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f45570l = new a();

        a() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(m mVar, m mVar2) {
            return Boolean.FALSE;
        }
    }

    static final class b extends t implements Function2<m, m, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ pl.a f45571l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ pl.a f45572m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(pl.a aVar, pl.a aVar2) {
            super(2);
            this.f45571l = aVar;
            this.f45572m = aVar2;
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(m mVar, m mVar2) {
            return Boolean.valueOf(Intrinsics.a(mVar, this.f45571l) && Intrinsics.a(mVar2, this.f45572m));
        }
    }

    /* renamed from: pm.c$c  reason: collision with other inner class name */
    static final class C0843c extends t implements Function2<m, m, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final C0843c f45573l = new C0843c();

        C0843c() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(m mVar, m mVar2) {
            return Boolean.FALSE;
        }
    }

    private c() {
    }

    public static /* synthetic */ boolean c(c cVar, pl.a aVar, pl.a aVar2, boolean z10, boolean z11, boolean z12, g gVar, int i10, Object obj) {
        return cVar.b(aVar, aVar2, z10, (i10 & 8) != 0 ? true : z11, (i10 & 16) != 0 ? false : z12, gVar);
    }

    /* access modifiers changed from: private */
    public static final boolean d(boolean z10, pl.a aVar, pl.a aVar2, f1 f1Var, f1 f1Var2) {
        if (Intrinsics.a(f1Var, f1Var2)) {
            return true;
        }
        h n10 = f1Var.n();
        h n11 = f1Var2.n();
        if (!(n10 instanceof pl.f1) || !(n11 instanceof pl.f1)) {
            return false;
        }
        return f45569a.i((pl.f1) n10, (pl.f1) n11, z10, new b(aVar, aVar2));
    }

    private final boolean e(e eVar, e eVar2) {
        return Intrinsics.a(eVar.i(), eVar2.i());
    }

    public static /* synthetic */ boolean g(c cVar, m mVar, m mVar2, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z11 = true;
        }
        return cVar.f(mVar, mVar2, z10, z11);
    }

    public static /* synthetic */ boolean j(c cVar, pl.f1 f1Var, pl.f1 f1Var2, boolean z10, Function2 function2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            function2 = C0843c.f45573l;
        }
        return cVar.i(f1Var, f1Var2, z10, function2);
    }

    private final boolean k(m mVar, m mVar2, Function2<? super m, ? super m, Boolean> function2, boolean z10) {
        m b10 = mVar.b();
        m b11 = mVar2.b();
        if ((b10 instanceof pl.b) || (b11 instanceof pl.b)) {
            return function2.invoke(b10, b11).booleanValue();
        }
        return g(this, b10, b11, z10, false, 8, (Object) null);
    }

    private final a1 l(pl.a aVar) {
        while (aVar instanceof pl.b) {
            pl.b bVar = (pl.b) aVar;
            if (bVar.getKind() != b.a.FAKE_OVERRIDE) {
                break;
            }
            aVar = (pl.b) z.I0(bVar.e());
            if (aVar == null) {
                return null;
            }
        }
        return aVar.getSource();
    }

    public final boolean b(@NotNull pl.a aVar, @NotNull pl.a aVar2, boolean z10, boolean z11, boolean z12, @NotNull g gVar) {
        if (Intrinsics.a(aVar, aVar2)) {
            return true;
        }
        if (!Intrinsics.a(aVar.getName(), aVar2.getName())) {
            return false;
        }
        if (z11 && (aVar instanceof d0) && (aVar2 instanceof d0) && ((d0) aVar).k0() != ((d0) aVar2).k0()) {
            return false;
        }
        if ((Intrinsics.a(aVar.b(), aVar2.b()) && (!z10 || !Intrinsics.a(l(aVar), l(aVar2)))) || e.E(aVar) || e.E(aVar2) || !k(aVar, aVar2, a.f45570l, z10)) {
            return false;
        }
        k i10 = k.i(gVar, new b(z10, aVar, aVar2));
        k.i.a c10 = i10.E(aVar, aVar2, (e) null, !z12).c();
        k.i.a aVar3 = k.i.a.OVERRIDABLE;
        if (c10 == aVar3 && i10.E(aVar2, aVar, (e) null, !z12).c() == aVar3) {
            return true;
        }
        return false;
    }

    public final boolean f(m mVar, m mVar2, boolean z10, boolean z11) {
        if ((mVar instanceof e) && (mVar2 instanceof e)) {
            return e((e) mVar, (e) mVar2);
        }
        if ((mVar instanceof pl.f1) && (mVar2 instanceof pl.f1)) {
            return j(this, (pl.f1) mVar, (pl.f1) mVar2, z10, (Function2) null, 8, (Object) null);
        } else if ((mVar instanceof pl.a) && (mVar2 instanceof pl.a)) {
            return c(this, (pl.a) mVar, (pl.a) mVar2, z10, z11, false, g.a.f42954a, 16, (Object) null);
        } else if (!(mVar instanceof l0) || !(mVar2 instanceof l0)) {
            return Intrinsics.a(mVar, mVar2);
        } else {
            return Intrinsics.a(((l0) mVar).f(), ((l0) mVar2).f());
        }
    }

    public final boolean h(@NotNull pl.f1 f1Var, @NotNull pl.f1 f1Var2, boolean z10) {
        return j(this, f1Var, f1Var2, z10, (Function2) null, 8, (Object) null);
    }

    public final boolean i(@NotNull pl.f1 f1Var, @NotNull pl.f1 f1Var2, boolean z10, @NotNull Function2<? super m, ? super m, Boolean> function2) {
        if (Intrinsics.a(f1Var, f1Var2)) {
            return true;
        }
        if (!Intrinsics.a(f1Var.b(), f1Var2.b()) && k(f1Var, f1Var2, function2, z10) && f1Var.getIndex() == f1Var2.getIndex()) {
            return true;
        }
        return false;
    }
}
