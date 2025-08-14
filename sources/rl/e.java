package rl;

import bn.i;
import bn.n;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.g;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.m;
import kotlin.reflect.jvm.internal.impl.types.b1;
import kotlin.reflect.jvm.internal.impl.types.error.j;
import kotlin.reflect.jvm.internal.impl.types.error.k;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.v1;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.d1;
import pl.f1;
import pl.o;

public abstract class e extends k implements f1 {

    /* renamed from: e  reason: collision with root package name */
    private final v1 f46189e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f46190f;

    /* renamed from: g  reason: collision with root package name */
    private final int f46191g;

    /* renamed from: h  reason: collision with root package name */
    private final i<kotlin.reflect.jvm.internal.impl.types.f1> f46192h;

    /* renamed from: i  reason: collision with root package name */
    private final i<o0> f46193i;

    /* renamed from: j  reason: collision with root package name */
    private final n f46194j;

    class a implements Function0<kotlin.reflect.jvm.internal.impl.types.f1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n f46195a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d1 f46196b;

        a(n nVar, d1 d1Var) {
            this.f46195a = nVar;
            this.f46196b = d1Var;
        }

        /* renamed from: a */
        public kotlin.reflect.jvm.internal.impl.types.f1 invoke() {
            return new c(e.this, this.f46195a, this.f46196b);
        }
    }

    class b implements Function0<o0> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f46198a;

        class a implements Function0<h> {
            a() {
            }

            /* renamed from: a */
            public h invoke() {
                return m.j("Scope for type parameter " + b.this.f46198a.c(), e.this.getUpperBounds());
            }
        }

        b(f fVar) {
            this.f46198a = fVar;
        }

        /* renamed from: a */
        public o0 invoke() {
            return h0.k(b1.f42936b.h(), e.this.i(), Collections.emptyList(), false, new g(new a()));
        }
    }

    private class c extends kotlin.reflect.jvm.internal.impl.types.g {

        /* renamed from: d  reason: collision with root package name */
        private final d1 f46201d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ e f46202e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(@NotNull e eVar, n nVar, d1 d1Var) {
            super(nVar);
            if (nVar == null) {
                u(0);
            }
            this.f46202e = eVar;
            this.f46201d = d1Var;
        }

        private static /* synthetic */ void u(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[((i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) ? 2 : 3)];
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                    break;
                case 6:
                    objArr[0] = SessionDescription.ATTR_TYPE;
                    break;
                case 7:
                    objArr[0] = "supertypes";
                    break;
                case 9:
                    objArr[0] = "classifier";
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i10 == 1) {
                objArr[1] = "computeSupertypes";
            } else if (i10 == 2) {
                objArr[1] = "getParameters";
            } else if (i10 == 3) {
                objArr[1] = "getDeclarationDescriptor";
            } else if (i10 == 4) {
                objArr[1] = "getBuiltIns";
            } else if (i10 == 5) {
                objArr[1] = "getSupertypeLoopChecker";
            } else if (i10 != 8) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
            } else {
                objArr[1] = "processSupertypesWithoutCycles";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    break;
                case 6:
                    objArr[2] = "reportSupertypeLoopError";
                    break;
                case 7:
                    objArr[2] = "processSupertypesWithoutCycles";
                    break;
                case 9:
                    objArr[2] = "isSameClassifier";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String format = String.format(str, objArr);
            throw ((i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) ? new IllegalStateException(format) : new IllegalArgumentException(format));
        }

        /* access modifiers changed from: protected */
        public boolean d(@NotNull pl.h hVar) {
            if (hVar == null) {
                u(9);
            }
            if (!(hVar instanceof f1) || !pm.c.f45569a.h(this.f46202e, (f1) hVar, true)) {
                return false;
            }
            return true;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public Collection<g0> g() {
            List<g0> J0 = this.f46202e.J0();
            if (J0 == null) {
                u(1);
            }
            return J0;
        }

        @NotNull
        public List<f1> getParameters() {
            List<f1> emptyList = Collections.emptyList();
            if (emptyList == null) {
                u(2);
            }
            return emptyList;
        }

        /* access modifiers changed from: protected */
        public g0 h() {
            return k.d(j.CYCLIC_UPPER_BOUNDS, new String[0]);
        }

        @NotNull
        public ml.h l() {
            ml.h j10 = tm.c.j(this.f46202e);
            if (j10 == null) {
                u(4);
            }
            return j10;
        }

        @NotNull
        public pl.h n() {
            e eVar = this.f46202e;
            if (eVar == null) {
                u(3);
            }
            return eVar;
        }

        public boolean o() {
            return true;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public d1 p() {
            d1 d1Var = this.f46201d;
            if (d1Var == null) {
                u(5);
            }
            return d1Var;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public List<g0> r(@NotNull List<g0> list) {
            if (list == null) {
                u(7);
            }
            List<g0> H0 = this.f46202e.H0(list);
            if (H0 == null) {
                u(8);
            }
            return H0;
        }

        /* access modifiers changed from: protected */
        public void t(@NotNull g0 g0Var) {
            if (g0Var == null) {
                u(6);
            }
            this.f46202e.I0(g0Var);
        }

        public String toString() {
            return this.f46202e.getName().toString();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    protected e(@NotNull n nVar, @NotNull pl.m mVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar, @NotNull f fVar, @NotNull v1 v1Var, boolean z10, int i10, @NotNull a1 a1Var, @NotNull d1 d1Var) {
        super(mVar, gVar, fVar, a1Var);
        if (nVar == null) {
            f0(0);
        }
        if (mVar == null) {
            f0(1);
        }
        if (gVar == null) {
            f0(2);
        }
        if (fVar == null) {
            f0(3);
        }
        if (v1Var == null) {
            f0(4);
        }
        if (a1Var == null) {
            f0(5);
        }
        if (d1Var == null) {
            f0(6);
        }
        this.f46189e = v1Var;
        this.f46190f = z10;
        this.f46191g = i10;
        this.f46192h = nVar.c(new a(nVar, d1Var));
        this.f46193i = nVar.c(new b(fVar));
        this.f46194j = nVar;
    }

    private static /* synthetic */ void f0(int i10) {
        String str;
        int i11;
        Throwable th2;
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 12:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i10) {
            case 7:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case 9:
                objArr[1] = "getTypeConstructor";
                break;
            case 10:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                break;
            case 12:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                th2 = new IllegalStateException(format);
                break;
            default:
                th2 = new IllegalArgumentException(format);
                break;
        }
        throw th2;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public List<g0> H0(@NotNull List<g0> list) {
        if (list == null) {
            f0(12);
        }
        if (list == null) {
            f0(13);
        }
        return list;
    }

    /* access modifiers changed from: protected */
    public abstract void I0(@NotNull g0 g0Var);

    @NotNull
    public n J() {
        n nVar = this.f46194j;
        if (nVar == null) {
            f0(14);
        }
        return nVar;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract List<g0> J0();

    public <R, D> R M(o<R, D> oVar, D d10) {
        return oVar.f(this, d10);
    }

    public boolean O() {
        return false;
    }

    public int getIndex() {
        return this.f46191g;
    }

    @NotNull
    public List<g0> getUpperBounds() {
        List<g0> q10 = ((c) i()).i();
        if (q10 == null) {
            f0(8);
        }
        return q10;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.f1 i() {
        kotlin.reflect.jvm.internal.impl.types.f1 f1Var = (kotlin.reflect.jvm.internal.impl.types.f1) this.f46192h.invoke();
        if (f1Var == null) {
            f0(9);
        }
        return f1Var;
    }

    @NotNull
    public v1 k() {
        v1 v1Var = this.f46189e;
        if (v1Var == null) {
            f0(7);
        }
        return v1Var;
    }

    @NotNull
    public o0 n() {
        o0 o0Var = (o0) this.f46193i.invoke();
        if (o0Var == null) {
            f0(10);
        }
        return o0Var;
    }

    public boolean v() {
        return this.f46190f;
    }

    @NotNull
    public f1 a() {
        f1 f1Var = (f1) super.a();
        if (f1Var == null) {
            f0(11);
        }
        return f1Var;
    }
}
