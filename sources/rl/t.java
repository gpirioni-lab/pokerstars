package rl;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.m1;
import org.jetbrains.annotations.NotNull;
import pl.e;

public abstract class t implements e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f46326a = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final h a(@NotNull e eVar, @NotNull m1 m1Var, @NotNull g gVar) {
            h f02;
            t tVar = eVar instanceof t ? (t) eVar : null;
            return (tVar == null || (f02 = tVar.f0(m1Var, gVar)) == null) ? eVar.p0(m1Var) : f02;
        }

        @NotNull
        public final h b(@NotNull e eVar, @NotNull g gVar) {
            h i02;
            t tVar = eVar instanceof t ? (t) eVar : null;
            return (tVar == null || (i02 = tVar.i0(gVar)) == null) ? eVar.U() : i02;
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract h f0(@NotNull m1 m1Var, @NotNull g gVar);

    /* access modifiers changed from: protected */
    @NotNull
    public abstract h i0(@NotNull g gVar);
}
