package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import kotlin.reflect.jvm.internal.impl.types.b1;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.f1;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.o0;
import org.jetbrains.annotations.NotNull;

public final class h extends o0 {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final f1 f43010b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.resolve.scopes.h f43011c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final j f43012d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final List<j1> f43013e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f43014f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final String[] f43015g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final String f43016h;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(f1 f1Var, kotlin.reflect.jvm.internal.impl.resolve.scopes.h hVar, j jVar, List list, boolean z10, String[] strArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f1Var, hVar, jVar, (i10 & 8) != 0 ? r.j() : list, (i10 & 16) != 0 ? false : z10, strArr);
    }

    @NotNull
    public List<j1> I0() {
        return this.f43013e;
    }

    @NotNull
    public b1 J0() {
        return b1.f42936b.h();
    }

    @NotNull
    public f1 K0() {
        return this.f43010b;
    }

    public boolean L0() {
        return this.f43014f;
    }

    @NotNull
    /* renamed from: R0 */
    public o0 O0(boolean z10) {
        f1 K0 = K0();
        kotlin.reflect.jvm.internal.impl.resolve.scopes.h m10 = m();
        j jVar = this.f43012d;
        List<j1> I0 = I0();
        String[] strArr = this.f43015g;
        return new h(K0, m10, jVar, I0, z10, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @NotNull
    /* renamed from: S0 */
    public o0 Q0(@NotNull b1 b1Var) {
        return this;
    }

    @NotNull
    public final String T0() {
        return this.f43016h;
    }

    @NotNull
    public final j U0() {
        return this.f43012d;
    }

    @NotNull
    /* renamed from: V0 */
    public h P0(@NotNull g gVar) {
        return this;
    }

    @NotNull
    public final h W0(@NotNull List<? extends j1> list) {
        f1 K0 = K0();
        kotlin.reflect.jvm.internal.impl.resolve.scopes.h m10 = m();
        j jVar = this.f43012d;
        boolean L0 = L0();
        String[] strArr = this.f43015g;
        return new h(K0, m10, jVar, list, L0, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.resolve.scopes.h m() {
        return this.f43011c;
    }

    public h(@NotNull f1 f1Var, @NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.h hVar, @NotNull j jVar, @NotNull List<? extends j1> list, boolean z10, @NotNull String... strArr) {
        this.f43010b = f1Var;
        this.f43011c = hVar;
        this.f43012d = jVar;
        this.f43013e = list;
        this.f43014f = z10;
        this.f43015g = strArr;
        s0 s0Var = s0.f39155a;
        String debugMessage = jVar.getDebugMessage();
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
        this.f43016h = String.format(debugMessage, Arrays.copyOf(copyOf, copyOf.length));
    }
}
