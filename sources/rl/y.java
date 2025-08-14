package rl;

import bn.n;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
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
import pl.u;

public class y extends g {

    /* renamed from: i  reason: collision with root package name */
    private final f f46343i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f46344j;

    /* renamed from: k  reason: collision with root package name */
    private e0 f46345k;

    /* renamed from: l  reason: collision with root package name */
    private u f46346l;

    /* renamed from: m  reason: collision with root package name */
    private f1 f46347m;

    /* renamed from: n  reason: collision with root package name */
    private List<pl.f1> f46348n;

    /* renamed from: o  reason: collision with root package name */
    private final Collection<g0> f46349o;

    /* renamed from: p  reason: collision with root package name */
    private final n f46350p;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public y(@NotNull m mVar, @NotNull f fVar, boolean z10, boolean z11, @NotNull nm.f fVar2, @NotNull a1 a1Var, @NotNull n nVar) {
        super(nVar, mVar, fVar2, a1Var, z11);
        if (mVar == null) {
            D0(0);
        }
        if (fVar == null) {
            D0(1);
        }
        if (fVar2 == null) {
            D0(2);
        }
        if (a1Var == null) {
            D0(3);
        }
        if (nVar == null) {
            D0(4);
        }
        this.f46349o = new ArrayList();
        this.f46350p = nVar;
        this.f46343i = fVar;
        this.f46344j = z10;
    }

    private static /* synthetic */ void D0(int i10) {
        String str;
        int i11;
        Throwable th2;
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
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
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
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
                objArr[0] = "kind";
                break;
            case 2:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 9:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "supertype";
                break;
            case 14:
                objArr[0] = "typeParameters";
                break;
            case 16:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 5:
                objArr[1] = "getAnnotations";
                break;
            case 7:
                objArr[1] = "getModality";
                break;
            case 8:
                objArr[1] = "getKind";
                break;
            case 10:
                objArr[1] = "getVisibility";
                break;
            case 11:
                objArr[1] = "getTypeConstructor";
                break;
            case 13:
                objArr[1] = "getConstructors";
                break;
            case 15:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 17:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 18:
                objArr[1] = "getStaticScope";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
        }
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 9:
                objArr[2] = "setVisibility";
                break;
            case 12:
                objArr[2] = "addSupertype";
                break;
            case 14:
                objArr[2] = "setTypeParameterDescriptors";
                break;
            case 16:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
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
        return null;
    }

    public boolean F0() {
        return false;
    }

    public void I0() {
        this.f46347m = new l(this, this.f46348n, this.f46349o, this.f46350p);
        Iterator<d> it = j().iterator();
        while (it.hasNext()) {
            ((f) it.next()).e1(n());
        }
    }

    @NotNull
    /* renamed from: J0 */
    public Set<d> j() {
        Set<d> emptySet = Collections.emptySet();
        if (emptySet == null) {
            D0(13);
        }
        return emptySet;
    }

    public void K0(@NotNull e0 e0Var) {
        if (e0Var == null) {
            D0(6);
        }
        this.f46345k = e0Var;
    }

    public void L0(@NotNull List<pl.f1> list) {
        if (list == null) {
            D0(14);
        }
        if (this.f46348n == null) {
            this.f46348n = new ArrayList(list);
            return;
        }
        throw new IllegalStateException("Type parameters are already set for " + getName());
    }

    public void M0(@NotNull u uVar) {
        if (uVar == null) {
            D0(9);
        }
        this.f46346l = uVar;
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
            D0(5);
        }
        return b10;
    }

    @NotNull
    public f getKind() {
        f fVar = this.f46343i;
        if (fVar == null) {
            D0(8);
        }
        return fVar;
    }

    @NotNull
    public u getVisibility() {
        u uVar = this.f46346l;
        if (uVar == null) {
            D0(10);
        }
        return uVar;
    }

    public boolean h0() {
        return false;
    }

    @NotNull
    public f1 i() {
        f1 f1Var = this.f46347m;
        if (f1Var == null) {
            D0(11);
        }
        return f1Var;
    }

    @NotNull
    public h i0(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        if (gVar == null) {
            D0(16);
        }
        h.b bVar = h.b.f42914b;
        if (bVar == null) {
            D0(17);
        }
        return bVar;
    }

    public boolean isInline() {
        return false;
    }

    public boolean k0() {
        return false;
    }

    @NotNull
    public h l0() {
        h.b bVar = h.b.f42914b;
        if (bVar == null) {
            D0(18);
        }
        return bVar;
    }

    public e m0() {
        return null;
    }

    @NotNull
    public List<pl.f1> o() {
        List<pl.f1> list = this.f46348n;
        if (list == null) {
            D0(15);
        }
        return list;
    }

    @NotNull
    public e0 q() {
        e0 e0Var = this.f46345k;
        if (e0Var == null) {
            D0(7);
        }
        return e0Var;
    }

    public String toString() {
        return j.i0(this);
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
        return this.f46344j;
    }
}
