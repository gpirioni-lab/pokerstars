package cm;

import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.q1;
import kotlin.reflect.jvm.internal.impl.types.y;
import org.jetbrains.annotations.NotNull;
import pl.f1;

public final class a extends y {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final q1 f41468d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final c f41469e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f41470f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f41471g;

    /* renamed from: h  reason: collision with root package name */
    private final Set<f1> f41472h;

    /* renamed from: i  reason: collision with root package name */
    private final o0 f41473i;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(q1 q1Var, c cVar, boolean z10, boolean z11, Set set, o0 o0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(q1Var, (i10 & 2) != 0 ? c.INFLEXIBLE : cVar, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? false : z11, (i10 & 16) != 0 ? null : set, (i10 & 32) != 0 ? null : o0Var);
    }

    public static /* synthetic */ a f(a aVar, q1 q1Var, c cVar, boolean z10, boolean z11, Set<f1> set, o0 o0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            q1Var = aVar.f41468d;
        }
        if ((i10 & 2) != 0) {
            cVar = aVar.f41469e;
        }
        c cVar2 = cVar;
        if ((i10 & 4) != 0) {
            z10 = aVar.f41470f;
        }
        boolean z12 = z10;
        if ((i10 & 8) != 0) {
            z11 = aVar.f41471g;
        }
        boolean z13 = z11;
        if ((i10 & 16) != 0) {
            set = aVar.f41472h;
        }
        Set<f1> set2 = set;
        if ((i10 & 32) != 0) {
            o0Var = aVar.f41473i;
        }
        return aVar.e(q1Var, cVar2, z12, z13, set2, o0Var);
    }

    public o0 a() {
        return this.f41473i;
    }

    @NotNull
    public q1 b() {
        return this.f41468d;
    }

    public Set<f1> c() {
        return this.f41472h;
    }

    @NotNull
    public final a e(@NotNull q1 q1Var, @NotNull c cVar, boolean z10, boolean z11, Set<? extends f1> set, o0 o0Var) {
        return new a(q1Var, cVar, z10, z11, set, o0Var);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(aVar.a(), a()) && aVar.b() == b() && aVar.f41469e == this.f41469e && aVar.f41470f == this.f41470f && aVar.f41471g == this.f41471g) {
            return true;
        }
        return false;
    }

    @NotNull
    public final c g() {
        return this.f41469e;
    }

    public final boolean h() {
        return this.f41471g;
    }

    public int hashCode() {
        int i10;
        o0 a10 = a();
        if (a10 != null) {
            i10 = a10.hashCode();
        } else {
            i10 = 0;
        }
        int hashCode = i10 + (i10 * 31) + b().hashCode();
        int hashCode2 = hashCode + (hashCode * 31) + this.f41469e.hashCode();
        int i11 = hashCode2 + (hashCode2 * 31) + (this.f41470f ? 1 : 0);
        return i11 + (i11 * 31) + (this.f41471g ? 1 : 0);
    }

    public final boolean i() {
        return this.f41470f;
    }

    @NotNull
    public final a j(boolean z10) {
        return f(this, (q1) null, (c) null, z10, false, (Set) null, (o0) null, 59, (Object) null);
    }

    @NotNull
    public a k(o0 o0Var) {
        return f(this, (q1) null, (c) null, false, false, (Set) null, o0Var, 31, (Object) null);
    }

    @NotNull
    public final a l(@NotNull c cVar) {
        return f(this, (q1) null, cVar, false, false, (Set) null, (o0) null, 61, (Object) null);
    }

    @NotNull
    /* renamed from: m */
    public a d(@NotNull f1 f1Var) {
        return f(this, (q1) null, (c) null, false, false, c() != null ? u0.m(c(), f1Var) : s0.d(f1Var), (o0) null, 47, (Object) null);
    }

    @NotNull
    public String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f41468d + ", flexibility=" + this.f41469e + ", isRaw=" + this.f41470f + ", isForAnnotationParameter=" + this.f41471g + ", visitedTypeParameters=" + this.f41472h + ", defaultType=" + this.f41473i + ')';
    }

    public a(@NotNull q1 q1Var, @NotNull c cVar, boolean z10, boolean z11, Set<? extends f1> set, o0 o0Var) {
        super(q1Var, set, o0Var);
        this.f41468d = q1Var;
        this.f41469e = cVar;
        this.f41470f = z10;
        this.f41471g = z11;
        this.f41472h = set;
        this.f41473i = o0Var;
    }
}
