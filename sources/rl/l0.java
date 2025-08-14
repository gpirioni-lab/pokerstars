package rl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.o1;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.j1;
import pl.k1;
import pl.o;
import pl.u;
import sk.m;

public class l0 extends m0 implements j1 {
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final a f46228l = new a((DefaultConstructorMarker) null);

    /* renamed from: f  reason: collision with root package name */
    private final int f46229f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f46230g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f46231h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f46232i;

    /* renamed from: j  reason: collision with root package name */
    private final g0 f46233j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final j1 f46234k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final l0 a(@NotNull pl.a aVar, j1 j1Var, int i10, @NotNull g gVar, @NotNull f fVar, @NotNull g0 g0Var, boolean z10, boolean z11, boolean z12, g0 g0Var2, @NotNull a1 a1Var, Function0<? extends List<? extends k1>> function0) {
            if (function0 == null) {
                return new l0(aVar, j1Var, i10, gVar, fVar, g0Var, z10, z11, z12, g0Var2, a1Var);
            }
            return new b(aVar, j1Var, i10, gVar, fVar, g0Var, z10, z11, z12, g0Var2, a1Var, function0);
        }
    }

    public static final class b extends l0 {
        @NotNull

        /* renamed from: m  reason: collision with root package name */
        private final m f46235m;

        static final class a extends t implements Function0<List<? extends k1>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ b f46236l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(b bVar) {
                super(0);
                this.f46236l = bVar;
            }

            @NotNull
            public final List<k1> invoke() {
                return this.f46236l.L0();
            }
        }

        public b(@NotNull pl.a aVar, j1 j1Var, int i10, @NotNull g gVar, @NotNull f fVar, @NotNull g0 g0Var, boolean z10, boolean z11, boolean z12, g0 g0Var2, @NotNull a1 a1Var, @NotNull Function0<? extends List<? extends k1>> function0) {
            super(aVar, j1Var, i10, gVar, fVar, g0Var, z10, z11, z12, g0Var2, a1Var);
            this.f46235m = o.a(function0);
        }

        @NotNull
        public final List<k1> L0() {
            return (List) this.f46235m.getValue();
        }

        @NotNull
        public j1 u(@NotNull pl.a aVar, @NotNull f fVar, int i10) {
            return new b(aVar, (j1) null, i10, getAnnotations(), fVar, getType(), y0(), q0(), o0(), t0(), a1.f45488a, new a(this));
        }
    }

    /* JADX WARNING: type inference failed for: r9v0, types: [pl.j1] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public l0(@org.jetbrains.annotations.NotNull pl.a r8, pl.j1 r9, int r10, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.g r11, @org.jetbrains.annotations.NotNull nm.f r12, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.types.g0 r13, boolean r14, boolean r15, boolean r16, kotlin.reflect.jvm.internal.impl.types.g0 r17, @org.jetbrains.annotations.NotNull pl.a1 r18) {
        /*
            r7 = this;
            r6 = r7
            r0 = r7
            r1 = r8
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r18
            r0.<init>(r1, r2, r3, r4, r5)
            r0 = r10
            r6.f46229f = r0
            r0 = r14
            r6.f46230g = r0
            r0 = r15
            r6.f46231h = r0
            r0 = r16
            r6.f46232i = r0
            r0 = r17
            r6.f46233j = r0
            if (r9 != 0) goto L_0x0020
            r0 = r6
            goto L_0x0021
        L_0x0020:
            r0 = r9
        L_0x0021:
            r6.f46234k = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rl.l0.<init>(pl.a, pl.j1, int, kotlin.reflect.jvm.internal.impl.descriptors.annotations.g, nm.f, kotlin.reflect.jvm.internal.impl.types.g0, boolean, boolean, boolean, kotlin.reflect.jvm.internal.impl.types.g0, pl.a1):void");
    }

    @NotNull
    public static final l0 I0(@NotNull pl.a aVar, j1 j1Var, int i10, @NotNull g gVar, @NotNull f fVar, @NotNull g0 g0Var, boolean z10, boolean z11, boolean z12, g0 g0Var2, @NotNull a1 a1Var, Function0<? extends List<? extends k1>> function0) {
        return f46228l.a(aVar, j1Var, i10, gVar, fVar, g0Var, z10, z11, z12, g0Var2, a1Var, function0);
    }

    public Void J0() {
        return null;
    }

    public boolean K() {
        return false;
    }

    @NotNull
    /* renamed from: K0 */
    public j1 c(@NotNull o1 o1Var) {
        if (o1Var.k()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    public <R, D> R M(@NotNull o<R, D> oVar, D d10) {
        return oVar.k(this, d10);
    }

    @NotNull
    public Collection<j1> e() {
        Collection<? extends pl.a> e10 = b().e();
        ArrayList arrayList = new ArrayList(s.u(e10, 10));
        for (pl.a h10 : e10) {
            arrayList.add(h10.h().get(getIndex()));
        }
        return arrayList;
    }

    public int getIndex() {
        return this.f46229f;
    }

    @NotNull
    public u getVisibility() {
        return pl.t.f45539f;
    }

    public /* bridge */ /* synthetic */ rm.g n0() {
        return (rm.g) J0();
    }

    public boolean o0() {
        return this.f46232i;
    }

    public boolean q0() {
        return this.f46231h;
    }

    public g0 t0() {
        return this.f46233j;
    }

    @NotNull
    public j1 u(@NotNull pl.a aVar, @NotNull f fVar, int i10) {
        return new l0(aVar, (j1) null, i10, getAnnotations(), fVar, getType(), y0(), q0(), o0(), t0(), a1.f45488a);
    }

    public boolean y0() {
        return this.f46230g && ((pl.b) b()).getKind().isReal();
    }

    @NotNull
    public pl.a b() {
        return (pl.a) super.b();
    }

    @NotNull
    public j1 a() {
        j1 j1Var = this.f46234k;
        return j1Var == this ? this : j1Var.a();
    }
}
