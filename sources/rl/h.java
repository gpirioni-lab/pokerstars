package rl;

import bn.n;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.f1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.l;
import kotlin.reflect.jvm.internal.impl.types.o0;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.d;
import pl.e;
import pl.e0;
import pl.f;
import pl.h1;
import pl.m;
import pl.t;
import pl.u;

public class h extends g {

    /* renamed from: i  reason: collision with root package name */
    private final e0 f46210i;

    /* renamed from: j  reason: collision with root package name */
    private final f f46211j;

    /* renamed from: k  reason: collision with root package name */
    private final f1 f46212k;

    /* renamed from: l  reason: collision with root package name */
    private kotlin.reflect.jvm.internal.impl.resolve.scopes.h f46213l;

    /* renamed from: m  reason: collision with root package name */
    private Set<d> f46214m;

    /* renamed from: n  reason: collision with root package name */
    private d f46215n;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(@NotNull m mVar, @NotNull nm.f fVar, @NotNull e0 e0Var, @NotNull f fVar2, @NotNull Collection<g0> collection, @NotNull a1 a1Var, boolean z10, @NotNull n nVar) {
        super(nVar, mVar, fVar, a1Var, z10);
        if (mVar == null) {
            D0(0);
        }
        if (fVar == null) {
            D0(1);
        }
        if (e0Var == null) {
            D0(2);
        }
        if (fVar2 == null) {
            D0(3);
        }
        if (collection == null) {
            D0(4);
        }
        if (a1Var == null) {
            D0(5);
        }
        if (nVar == null) {
            D0(6);
        }
        this.f46210i = e0Var;
        this.f46211j = fVar2;
        this.f46212k = new l(this, Collections.emptyList(), collection, nVar);
    }

    private static /* synthetic */ void D0(int i10) {
        String str;
        int i11;
        Throwable th2;
        switch (i10) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "supertypes";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 8:
                objArr[0] = "constructors";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 12:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 9:
                objArr[1] = "getAnnotations";
                break;
            case 10:
                objArr[1] = "getTypeConstructor";
                break;
            case 11:
                objArr[1] = "getConstructors";
                break;
            case 13:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 14:
                objArr[1] = "getStaticScope";
                break;
            case 15:
                objArr[1] = "getKind";
                break;
            case 16:
                objArr[1] = "getModality";
                break;
            case 17:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                break;
            case 12:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                th2 = new IllegalStateException(format);
                break;
            default:
                th2 = new IllegalArgumentException(format);
                break;
        }
        throw th2;
    }

    public d C() {
        return this.f46215n;
    }

    public boolean F0() {
        return false;
    }

    public final void I0(@NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.h hVar, @NotNull Set<d> set, d dVar) {
        if (hVar == null) {
            D0(7);
        }
        if (set == null) {
            D0(8);
        }
        this.f46213l = hVar;
        this.f46214m = set;
        this.f46215n = dVar;
    }

    public h1<o0> S() {
        return null;
    }

    public boolean V() {
        return false;
    }

    public boolean Y() {
        return false;
    }

    public boolean c0() {
        return false;
    }

    @NotNull
    public g getAnnotations() {
        g b10 = g.W.b();
        if (b10 == null) {
            D0(9);
        }
        return b10;
    }

    @NotNull
    public f getKind() {
        f fVar = this.f46211j;
        if (fVar == null) {
            D0(15);
        }
        return fVar;
    }

    @NotNull
    public u getVisibility() {
        u uVar = t.f45538e;
        if (uVar == null) {
            D0(17);
        }
        return uVar;
    }

    public boolean h0() {
        return false;
    }

    @NotNull
    public f1 i() {
        f1 f1Var = this.f46212k;
        if (f1Var == null) {
            D0(10);
        }
        return f1Var;
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.resolve.scopes.h i0(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        if (gVar == null) {
            D0(12);
        }
        kotlin.reflect.jvm.internal.impl.resolve.scopes.h hVar = this.f46213l;
        if (hVar == null) {
            D0(13);
        }
        return hVar;
    }

    public boolean isInline() {
        return false;
    }

    @NotNull
    public Collection<d> j() {
        Set<d> set = this.f46214m;
        if (set == null) {
            D0(11);
        }
        return set;
    }

    public boolean k0() {
        return false;
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.resolve.scopes.h l0() {
        h.b bVar = h.b.f42914b;
        if (bVar == null) {
            D0(14);
        }
        return bVar;
    }

    public e m0() {
        return null;
    }

    @NotNull
    public List<pl.f1> o() {
        List<pl.f1> emptyList = Collections.emptyList();
        if (emptyList == null) {
            D0(18);
        }
        return emptyList;
    }

    @NotNull
    public e0 q() {
        e0 e0Var = this.f46210i;
        if (e0Var == null) {
            D0(16);
        }
        return e0Var;
    }

    public String toString() {
        return "class " + getName();
    }

    @NotNull
    public Collection<e> x() {
        List emptyList = Collections.emptyList();
        if (emptyList == null) {
            D0(19);
        }
        return emptyList;
    }

    public boolean y() {
        return false;
    }
}
