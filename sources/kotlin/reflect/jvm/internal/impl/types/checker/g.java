package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.Collection;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.f1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.i;
import nm.b;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.h0;
import pl.m;

public abstract class g extends i {

    public static final class a extends g {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f42954a = new a();

        private a() {
        }

        public e b(@NotNull b bVar) {
            return null;
        }

        @NotNull
        public <S extends h> S c(@NotNull e eVar, @NotNull Function0<? extends S> function0) {
            return (h) function0.invoke();
        }

        public boolean d(@NotNull h0 h0Var) {
            return false;
        }

        public boolean e(@NotNull f1 f1Var) {
            return false;
        }

        @NotNull
        public Collection<g0> g(@NotNull e eVar) {
            return eVar.i().i();
        }

        @NotNull
        /* renamed from: h */
        public g0 a(@NotNull dn.i iVar) {
            return (g0) iVar;
        }

        /* renamed from: i */
        public e f(@NotNull m mVar) {
            return null;
        }
    }

    public abstract e b(@NotNull b bVar);

    @NotNull
    public abstract <S extends h> S c(@NotNull e eVar, @NotNull Function0<? extends S> function0);

    public abstract boolean d(@NotNull h0 h0Var);

    public abstract boolean e(@NotNull f1 f1Var);

    public abstract pl.h f(@NotNull m mVar);

    @NotNull
    public abstract Collection<g0> g(@NotNull e eVar);

    @NotNull
    public abstract g0 h(@NotNull dn.i iVar);
}
