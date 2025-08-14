package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.checker.m;
import kotlin.reflect.jvm.internal.impl.types.error.g;
import kotlin.reflect.jvm.internal.impl.types.error.k;
import org.jetbrains.annotations.NotNull;

public abstract class e extends o0 {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f42979e = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final m f42980b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f42981c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final h f42982d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public e(@NotNull m mVar, boolean z10) {
        this.f42980b = mVar;
        this.f42981c = z10;
        this.f42982d = k.b(g.STUB_TYPE_SCOPE, mVar.toString());
    }

    @NotNull
    public List<j1> I0() {
        return r.j();
    }

    @NotNull
    public b1 J0() {
        return b1.f42936b.h();
    }

    public boolean L0() {
        return this.f42981c;
    }

    @NotNull
    /* renamed from: R0 */
    public o0 O0(boolean z10) {
        return z10 == L0() ? this : U0(z10);
    }

    @NotNull
    /* renamed from: S0 */
    public o0 Q0(@NotNull b1 b1Var) {
        return this;
    }

    @NotNull
    public final m T0() {
        return this.f42980b;
    }

    @NotNull
    public abstract e U0(boolean z10);

    @NotNull
    /* renamed from: V0 */
    public e P0(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        return this;
    }

    @NotNull
    public h m() {
        return this.f42982d;
    }
}
