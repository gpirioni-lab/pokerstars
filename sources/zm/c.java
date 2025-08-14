package zm;

import an.f;
import bn.n;
import im.m;
import java.io.InputStream;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ml.b;
import org.jetbrains.annotations.NotNull;
import pl.h0;
import ym.p;

public final class c extends p implements b {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final a f47132o = new a((DefaultConstructorMarker) null);

    /* renamed from: n  reason: collision with root package name */
    private final boolean f47133n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c a(@NotNull nm.c cVar, @NotNull n nVar, @NotNull h0 h0Var, @NotNull InputStream inputStream, boolean z10) {
            Pair<m, jm.a> a10 = jm.c.a(inputStream);
            m a11 = a10.a();
            jm.a b10 = a10.b();
            if (a11 != null) {
                return new c(cVar, nVar, h0Var, a11, b10, z10, (DefaultConstructorMarker) null);
            }
            throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + jm.a.f42385h + ", actual " + b10 + ". Please update Kotlin");
        }
    }

    private c(nm.c cVar, n nVar, h0 h0Var, m mVar, jm.a aVar, boolean z10) {
        super(cVar, nVar, h0Var, mVar, aVar, (f) null);
        this.f47133n = z10;
    }

    public /* synthetic */ c(nm.c cVar, n nVar, h0 h0Var, m mVar, jm.a aVar, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, nVar, h0Var, mVar, aVar, z10);
    }

    @NotNull
    public String toString() {
        return "builtins package fragment for " + f() + " from " + tm.c.p(this);
    }
}
